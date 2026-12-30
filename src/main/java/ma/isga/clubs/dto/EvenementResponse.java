package ma.isga.clubs.dto;

import java.time.Instant;

import ma.isga.clubs.entity.Evenement;

public record EvenementResponse(Long id, String titre, String description, String lieu, Instant dateDebut,
		String club) {

	public static EvenementResponse from(Evenement evenement) {
		return new EvenementResponse(evenement.getId(), evenement.getTitre(), evenement.getDescription(),
				evenement.getLieu(), evenement.getDateDebut(), evenement.getClub().getNom());
	}

}
