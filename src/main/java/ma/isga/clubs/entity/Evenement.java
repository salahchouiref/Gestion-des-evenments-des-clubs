package ma.isga.clubs.entity;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Evenement {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 150)
	private String titre;

	@Column(nullable = false)
	private Instant dateDebut;

	@Column(nullable = false, length = 150)
	private String lieu;

	@Column(length = 2000)
	private String description;

	protected Evenement() {
	}

	public Evenement(String titre, Instant dateDebut, String lieu, String description) {
		this.titre = titre;
		this.dateDebut = dateDebut;
		this.lieu = lieu;
		this.description = description;
	}

	public Long getId() {
		return id;
	}

	public String getTitre() {
		return titre;
	}

	public Instant getDateDebut() {
		return dateDebut;
	}

	public String getLieu() {
		return lieu;
	}

	public String getDescription() {
		return description;
	}

}
