package ma.isga.clubs.service;

import java.time.Instant;
import java.time.ZoneId;
import java.util.List;

import ma.isga.clubs.entity.Evenement;
import ma.isga.clubs.entity.Inscription;
import ma.isga.clubs.repository.InscriptionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.MailSendException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RappelServiceTests {

	private static final Instant MAINTENANT = Instant.parse("2030-03-14T18:00:00Z");

	@Mock
	private InscriptionRepository repository;

	@Mock
	private JavaMailSender mailSender;

	private final Inscription inscription = new Inscription(
			new Evenement("Hackathon", Instant.parse("2030-03-15T18:00:00Z"), "Amphi A", null), "etudiant@ecole.ma");

	@BeforeEach
	void preparer() {
		when(repository.aRappeler(MAINTENANT, Instant.parse("2030-03-15T18:00:00Z")))
			.thenReturn(List.of(inscription));
	}

	@Test
	void envoieLeRappelEtLeMarque() {
		new RappelService(repository, mailSender, ZoneId.of("UTC")).envoyerRappels(MAINTENANT);

		verify(mailSender).send(any(SimpleMailMessage.class));
		verify(repository).save(inscription);
		assertThat(inscription.getRappelEnvoyeLe()).isEqualTo(MAINTENANT);
	}

	@Test
	void leMessageContientLEssentiel() {
		new RappelService(repository, mailSender, ZoneId.of("UTC")).envoyerRappels(MAINTENANT);

		ArgumentCaptor<SimpleMailMessage> envoi = ArgumentCaptor.forClass(SimpleMailMessage.class);
		verify(mailSender).send(envoi.capture());
		assertThat(envoi.getValue().getTo()).containsExactly("etudiant@ecole.ma");
		assertThat(envoi.getValue().getSubject()).isEqualTo("Rappel : Hackathon");
		assertThat(envoi.getValue().getText()).contains("Hackathon", "18:00", "Amphi A");
	}

	@Test
	void unEchecDEnvoiNEstPasMarque() {
		doThrow(new MailSendException("panne")).when(mailSender).send(any(SimpleMailMessage.class));

		new RappelService(repository, mailSender, ZoneId.of("UTC")).envoyerRappels(MAINTENANT);

		assertThat(inscription.getRappelEnvoyeLe()).isNull();
	}

}
