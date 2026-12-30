package ma.isga.clubs.controller;

import java.util.List;

import ma.isga.clubs.dto.EvenementResponse;
import ma.isga.clubs.service.EvenementService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/evenements")
public class EvenementController {

	private final EvenementService evenementService;

	public EvenementController(EvenementService evenementService) {
		this.evenementService = evenementService;
	}

	@GetMapping
	public List<EvenementResponse> listerAVenir() {
		return evenementService.listerAVenir();
	}

}
