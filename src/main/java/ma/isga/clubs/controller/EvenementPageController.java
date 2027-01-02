package ma.isga.clubs.controller;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import ma.isga.clubs.service.EvenementService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/evenements")
public class EvenementPageController {

	public record Ligne(String titre, String date, String lieu, String description) {
	}

	private final EvenementService evenementService;

	private final DateTimeFormatter format;

	public EvenementPageController(EvenementService evenementService,
			@Value("${app.fuseau:Africa/Casablanca}") ZoneId fuseau) {
		this.evenementService = evenementService;
		this.format = DateTimeFormatter.ofPattern("EEEE d MMMM yyyy 'à' HH:mm", Locale.FRENCH).withZone(fuseau);
	}

	@GetMapping
	public String aVenir(Model model) {
		model.addAttribute("evenements", evenementService.aVenir()
			.stream()
			.map(e -> new Ligne(e.titre(), format.format(e.dateDebut()), e.lieu(), e.description()))
			.toList());
		return "evenements/liste";
	}

	@GetMapping("/nouveau")
	public String nouveau() {
		return "evenements/nouveau";
	}

}
