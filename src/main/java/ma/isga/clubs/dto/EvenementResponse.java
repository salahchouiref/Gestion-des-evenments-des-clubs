package ma.isga.clubs.dto;

import java.time.Instant;

import ma.isga.clubs.entity.Evenement;

public record EvenementResponse(Long id, String titre, Instant dateDebut, String lieu, String description) {

	public static EvenementResponse from(Evenement evenement) {
		return new EvenementResponse(evenement.getId(), evenement.getTitre(), evenement.getDateDebut(),
				evenement.getLieu(), evenement.getDescription());
	}

}
