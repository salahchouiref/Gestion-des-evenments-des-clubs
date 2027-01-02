package ma.isga.clubs.service;

import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import ma.isga.clubs.entity.Evenement;
import ma.isga.clubs.entity.Inscription;
import ma.isga.clubs.repository.InscriptionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class RappelService {

	private static final Logger LOG = LoggerFactory.getLogger(RappelService.class);

	private final InscriptionRepository inscriptionRepository;

	private final JavaMailSender mailSender;

	private final DateTimeFormatter format;

	public RappelService(InscriptionRepository inscriptionRepository, JavaMailSender mailSender,
			@Value("${app.fuseau:Africa/Casablanca}") ZoneId fuseau) {
		this.inscriptionRepository = inscriptionRepository;
		this.mailSender = mailSender;
		this.format = DateTimeFormatter.ofPattern("EEEE d MMMM yyyy 'à' HH:mm", Locale.FRENCH).withZone(fuseau);
	}

	@Scheduled(fixedDelayString = "${app.rappel.intervalle:PT1M}")
	public void envoyerRappels() {
		envoyerRappels(Instant.now());
	}

	void envoyerRappels(Instant maintenant) {
		for (Inscription inscription : inscriptionRepository.aRappeler(maintenant,
				maintenant.plus(Duration.ofHours(24)))) {
			try {
				mailSender.send(message(inscription));
				inscription.marquerRappelEnvoye(maintenant);
				inscriptionRepository.save(inscription);
			}
			catch (MailException ex) {
				// Non marqué : un nouvel essai aura lieu au prochain passage.
				LOG.warn("Rappel non envoyé, nouvel essai plus tard", ex);
			}
		}
	}

	private SimpleMailMessage message(Inscription inscription) {
		Evenement evenement = inscription.getEvenement();
		SimpleMailMessage message = new SimpleMailMessage();
		message.setFrom("rappels@clubs.local");
		message.setTo(inscription.getEmail());
		message.setSubject("Rappel : " + evenement.getTitre());
		message.setText("""
				Bonjour,

				Petit rappel : vous êtes inscrit à un événement qui approche.

				Événement : %s
				Date : %s
				Lieu : %s

				À bientôt,
				Les clubs de l'école
				""".formatted(evenement.getTitre(), format.format(evenement.getDateDebut()), evenement.getLieu()));
		return message;
	}

}
