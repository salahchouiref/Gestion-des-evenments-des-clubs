package ma.isga.clubs.service;

import java.time.Instant;
import java.util.List;

import ma.isga.clubs.dto.EvenementResponse;
import ma.isga.clubs.repository.EvenementRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EvenementService {

	private final EvenementRepository evenementRepository;

	public EvenementService(EvenementRepository evenementRepository) {
		this.evenementRepository = evenementRepository;
	}

	@Transactional(readOnly = true)
	public List<EvenementResponse> listerAVenir() {
		return evenementRepository.findByDateDebutAfterOrderByDateDebut(Instant.now())
			.stream()
			.map(EvenementResponse::from)
			.toList();
	}

}
