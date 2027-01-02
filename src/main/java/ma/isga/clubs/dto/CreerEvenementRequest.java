package ma.isga.clubs.dto;

import java.time.Instant;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreerEvenementRequest(
		@NotBlank(message = "Le titre est obligatoire") @Size(max = 150,
				message = "Le titre ne doit pas dépasser 150 caractères") String titre,
		@NotNull(message = "La date est obligatoire") @Future(
				message = "La date doit être dans le futur") Instant dateDebut,
		@NotBlank(message = "Le lieu est obligatoire") @Size(max = 150,
				message = "Le lieu ne doit pas dépasser 150 caractères") String lieu,
		@Size(max = 2000, message = "La description ne doit pas dépasser 2000 caractères") String description) {

}
