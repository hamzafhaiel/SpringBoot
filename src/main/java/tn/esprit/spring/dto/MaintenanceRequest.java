package tn.esprit.spring.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import tn.esprit.spring.dto.ReferencesDTO.VehiculeRef;

public record MaintenanceRequest(
        @NotNull(message = "La date de début est obligatoire.")
        LocalDate dateDebut,
        @NotNull(message = "La date de fin est obligatoire.")
        LocalDate dateFin,
        @NotBlank(message = "La description est obligatoire.")
        String description,
        @Valid
        VehiculeRef vehicule
) {
}
