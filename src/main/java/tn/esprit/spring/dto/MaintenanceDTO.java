package tn.esprit.spring.dto;

import java.time.LocalDate;

public record MaintenanceDTO(
        Long idMaintenance,
        LocalDate dateDebut,
        LocalDate dateFin,
        String description,
        VehiculeDTO vehicule
) {
}
