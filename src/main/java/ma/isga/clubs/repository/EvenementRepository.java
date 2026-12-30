package ma.isga.clubs.repository;

import java.time.Instant;
import java.util.List;

import ma.isga.clubs.entity.Evenement;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EvenementRepository extends JpaRepository<Evenement, Long> {

	@EntityGraph(attributePaths = "club")
	List<Evenement> findByDateDebutAfterOrderByDateDebut(Instant date);

}
