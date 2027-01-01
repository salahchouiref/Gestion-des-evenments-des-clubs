package ma.isga.clubs.controller;

import ma.isga.clubs.service.EvenementService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EvenementPageController.class)
class EvenementPageControllerTests {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private EvenementService evenementService;

	@Test
	void afficheLaListeVide() throws Exception {
		mockMvc.perform(get("/evenements"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("Aucun événement à venir")));
	}

	@Test
	void afficheLeFormulaireDansLaMiseEnPageCommune() throws Exception {
		mockMvc.perform(get("/evenements/nouveau"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("<title>Créer un événement</title>")))
			.andExpect(content().string(containsString("<nav")))
			.andExpect(content().string(containsString("id=\"formulaire\"")))
			.andExpect(content().string(containsString("/js/creer-evenement.js")));
	}

}
