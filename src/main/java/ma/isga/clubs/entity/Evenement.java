package ma.isga.clubs.entity;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Evenement {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "club_id", nullable = false)
	private Club club;

	@Column(nullable = false, length = 150)
	private String titre;

	@Column(columnDefinition = "text")
	private String description;

	@Column(nullable = false, length = 150)
	private String lieu;

	@Column(name = "date_debut", nullable = false)
	private Instant dateDebut;

	protected Evenement() {
	}

	public Evenement(Club club, String titre, String description, String lieu, Instant dateDebut) {
		this.club = club;
		this.titre = titre;
		this.description = description;
		this.lieu = lieu;
		this.dateDebut = dateDebut;
	}

	public Long getId() {
		return id;
	}

	public Club getClub() {
		return club;
	}

	public String getTitre() {
		return titre;
	}

	public String getDescription() {
		return description;
	}

	public String getLieu() {
		return lieu;
	}

	public Instant getDateDebut() {
		return dateDebut;
	}

}
