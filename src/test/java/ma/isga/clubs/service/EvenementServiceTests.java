package ma.isga.clubs.service;

import java.time.Instant;
import java.util.List;

import ma.isga.clubs.dto.CreerEvenementRequest;
import ma.isga.clubs.dto.EvenementResponse;
import ma.isga.clubs.entity.Evenement;
import ma.isga.clubs.repository.EvenementRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EvenementServiceTests {

	private static final Instant DATE = Instant.parse("2030-03-15T18:00:00Z");

	@Mock
	private EvenementRepository evenementRepository;

	@InjectMocks
	private EvenementService evenementService;

	@Test
	void enregistreLEvenementSansEspacesSuperflus() {
		when(evenementRepository.save(any(Evenement.class))).thenAnswer(appel -> appel.getArgument(0));

		EvenementResponse cree = evenementService
			.creer(new CreerEvenementRequest(" Hackathon ", DATE, " Amphi A ", " 24 h de code "));

		assertThat(cree).isEqualTo(new EvenementResponse(null, "Hackathon", DATE, "Amphi A", "24 h de code"));
	}

	@Test
	void uneDescriptionVideNEstPasEnregistree() {
		when(evenementRepository.save(any(Evenement.class))).thenAnswer(appel -> appel.getArgument(0));

		assertThat(evenementService.creer(new CreerEvenementRequest("Hackathon", DATE, "Amphi A", "  ")).description())
			.isNull();
	}

	@Test
	void renvoieLesEvenementsAVenirDansLOrdreDuDepot() {
		when(evenementRepository.findByDateDebutAfterOrderByDateDebutAsc(any(Instant.class))).thenReturn(List
			.of(new Evenement("Bientôt", DATE, "Amphi A", null), new Evenement("Plus tard", DATE.plusSeconds(60), "Amphi B", null)));

		assertThat(evenementService.aVenir()).extracting(EvenementResponse::titre)
			.containsExactly("Bientôt", "Plus tard");
	}

}
