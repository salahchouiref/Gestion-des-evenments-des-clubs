package ma.isga.clubs.repository;

import java.time.Instant;
import java.util.List;

import ma.isga.clubs.entity.Inscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface InscriptionRepository extends JpaRepository<Inscription, Long> {

	@Query("""
			select i from Inscription i join fetch i.evenement e
			where i.rappelEnvoyeLe is null and e.dateDebut > :maintenant and e.dateDebut <= :limite
			""")
	List<Inscription> aRappeler(@Param("maintenant") Instant maintenant, @Param("limite") Instant limite);

}
