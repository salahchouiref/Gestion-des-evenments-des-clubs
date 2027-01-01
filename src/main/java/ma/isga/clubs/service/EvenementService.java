package ma.isga.clubs.service;

import java.time.Instant;
import java.util.List;

import ma.isga.clubs.dto.CreerEvenementRequest;
import ma.isga.clubs.dto.EvenementResponse;
import ma.isga.clubs.entity.Evenement;
import ma.isga.clubs.repository.EvenementRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
public class EvenementService {

	private final EvenementRepository evenementRepository;

	public EvenementService(EvenementRepository evenementRepository) {
		this.evenementRepository = evenementRepository;
	}

	@Transactional(readOnly = true)
	public List<EvenementResponse> aVenir() {
		return evenementRepository.findByDateDebutAfterOrderByDateDebutAsc(Instant.now())
			.stream()
			.map(EvenementResponse::from)
			.toList();
	}

	@Transactional
	public EvenementResponse creer(CreerEvenementRequest request) {
		String description = StringUtils.hasText(request.description()) ? request.description().strip() : null;
		Evenement evenement = new Evenement(request.titre().strip(), request.dateDebut(), request.lieu().strip(),
				description);
		return EvenementResponse.from(evenementRepository.save(evenement));
	}

}
