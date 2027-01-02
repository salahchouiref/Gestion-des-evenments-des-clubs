package ma.isga.clubs.controller;

import java.util.List;

import jakarta.validation.Valid;
import ma.isga.clubs.dto.CreerEvenementRequest;
import ma.isga.clubs.dto.EvenementResponse;
import ma.isga.clubs.service.EvenementService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/evenements")
public class EvenementController {

	private final EvenementService evenementService;

	public EvenementController(EvenementService evenementService) {
		this.evenementService = evenementService;
	}

	@GetMapping
	public List<EvenementResponse> aVenir() {
		return evenementService.aVenir();
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public EvenementResponse creer(@Valid @RequestBody CreerEvenementRequest request) {
		return evenementService.creer(request);
	}

}
