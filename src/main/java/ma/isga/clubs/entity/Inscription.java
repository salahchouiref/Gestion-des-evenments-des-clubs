package ma.isga.clubs.entity;

import java.time.Instant;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Inscription {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	private Evenement evenement;

	private String email;

	private Instant rappelEnvoyeLe;

	protected Inscription() {
	}

	public Inscription(Evenement evenement, String email) {
		this.evenement = evenement;
		this.email = email;
	}

	public Evenement getEvenement() {
		return evenement;
	}

	public String getEmail() {
		return email;
	}

	public Instant getRappelEnvoyeLe() {
		return rappelEnvoyeLe;
	}

	public void marquerRappelEnvoye(Instant instant) {
		this.rappelEnvoyeLe = instant;
	}

}
