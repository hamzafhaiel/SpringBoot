package tn.esprit.spring.dto;

import java.time.LocalDate;
import tn.esprit.spring.domain.StatutReservation;

public record ReservationDTO(
        Long idReservation,
        LocalDate dateDebut,
        LocalDate dateFin,
        StatutReservation statut,
        ContratDTO contrat,
        VehiculeDTO vehicule
) {
}
