package ma.isga.clubs.controller;

import java.time.Duration;
import java.time.Instant;

import ma.isga.clubs.TestcontainersConfiguration;
import ma.isga.clubs.entity.Club;
import ma.isga.clubs.entity.Evenement;
import ma.isga.clubs.repository.ClubRepository;
import ma.isga.clubs.repository.EvenementRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class EvenementControllerTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ClubRepository clubRepository;

	@Autowired
	private EvenementRepository evenementRepository;

	@Test
	void listeSeulementLesEvenementsAVenirDuPlusProcheAuPlusLointain() throws Exception {
		Club club = clubRepository.save(new Club("Club Robotique"));
		Instant maintenant = Instant.now();
		evenementRepository.save(new Evenement(club, "Passé", null, "Salle A", maintenant.minus(Duration.ofDays(1))));
		evenementRepository.save(new Evenement(club, "Lointain", null, "Salle B", maintenant.plus(Duration.ofDays(9))));
		evenementRepository.save(new Evenement(club, "Proche", null, "Salle C", maintenant.plus(Duration.ofDays(2))));

		mockMvc.perform(get("/api/evenements"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.length()").value(2))
			.andExpect(jsonPath("$[0].titre").value("Proche"))
			.andExpect(jsonPath("$[0].club").value("Club Robotique"))
			.andExpect(jsonPath("$[1].titre").value("Lointain"));
	}

}
