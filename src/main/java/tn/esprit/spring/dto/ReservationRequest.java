package tn.esprit.spring.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import tn.esprit.spring.domain.StatutReservation;
import tn.esprit.spring.dto.ReferencesDTO.VehiculeRef;

public record ReservationRequest(
        @NotNull(message = "La date de début est obligatoire.")
        LocalDate dateDebut,
        @NotNull(message = "La date de fin est obligatoire.")
        LocalDate dateFin,
        @NotNull(message = "Le statut est obligatoire.")
        StatutReservation statut,
        @Valid
        ContratRequest contrat,
        @Valid
        VehiculeRef vehicule
) {
}
