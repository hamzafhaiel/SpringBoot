package tn.esprit.spring.dto;

import java.time.LocalDate;
import java.util.List;

public record ClientDTO(
        Long idClient,
        String nom,
        String prenom,
        String email,
        String telephone,
        LocalDate dateInscription,
        List<ReservationDTO> reservations
) {
}
