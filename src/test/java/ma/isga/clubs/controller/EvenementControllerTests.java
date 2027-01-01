package ma.isga.clubs.controller;

import java.time.Instant;

import ma.isga.clubs.TestcontainersConfiguration;
import ma.isga.clubs.entity.Evenement;
import ma.isga.clubs.repository.EvenementRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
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
	private EvenementRepository evenementRepository;

	@Test
	void creeUnEvenementEnBase() throws Exception {
		creer("""
				{"titre": "Hackathon", "dateDebut": "2099-03-15T18:00:00Z", "lieu": "Amphi A", "description": "24 h de code"}
				""").andExpect(status().isCreated())
			.andExpect(jsonPath("$.id").isNumber())
			.andExpect(jsonPath("$.titre").value("Hackathon"))
			.andExpect(jsonPath("$.dateDebut").value("2099-03-15T18:00:00Z"));

		assertThat(evenementRepository.findAll()).singleElement()
			.extracting(Evenement::getTitre, Evenement::getLieu, Evenement::getDescription)
			.containsExactly("Hackathon", "Amphi A", "24 h de code");
	}

	@Test
	void refuseLesChampsObligatoiresVides() throws Exception {
		creer("""
				{"titre": " ", "dateDebut": null, "lieu": ""}
				""").andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.erreurs.titre").value("Le titre est obligatoire"))
			.andExpect(jsonPath("$.erreurs.dateDebut").value("La date est obligatoire"))
			.andExpect(jsonPath("$.erreurs.lieu").value("Le lieu est obligatoire"))
			.andExpect(jsonPath("$.erreurs.description").doesNotExist());

		assertThat(evenementRepository.count()).isZero();
	}

	@Test
	void refuseUneDatePassee() throws Exception {
		creer("""
				{"titre": "Hackathon", "dateDebut": "2020-03-15T18:00:00Z", "lieu": "Amphi A"}
				""").andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.erreurs.dateDebut").value("La date doit être dans le futur"));
	}

	@Test
	void refuseUnTitreTropLong() throws Exception {
		creer("""
				{"titre": "%s", "dateDebut": "2099-03-15T18:00:00Z", "lieu": "Amphi A"}
				""".formatted("a".repeat(151))).andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.erreurs.titre").value("Le titre ne doit pas dépasser 150 caractères"));
	}

	@Test
	void listeSeulementLesEvenementsAVenirDansLOrdre() throws Exception {
		evenementRepository.save(new Evenement("Plus tard", Instant.parse("2099-05-01T10:00:00Z"), "Amphi A", null));
		evenementRepository.save(new Evenement("Passé", Instant.parse("2020-01-01T10:00:00Z"), "Amphi A", null));
		evenementRepository.save(new Evenement("Bientôt", Instant.parse("2099-01-01T10:00:00Z"), "Amphi B", null));

		mockMvc.perform(get("/api/evenements"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.length()").value(2))
			.andExpect(jsonPath("$[0].titre").value("Bientôt"))
			.andExpect(jsonPath("$[1].titre").value("Plus tard"));
	}

	private ResultActions creer(String json) throws Exception {
		return mockMvc.perform(post("/api/evenements").contentType(MediaType.APPLICATION_JSON).content(json));
	}

}
