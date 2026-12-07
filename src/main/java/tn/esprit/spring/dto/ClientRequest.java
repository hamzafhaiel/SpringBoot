package tn.esprit.spring.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.List;

public record ClientRequest(
        @NotBlank(message = "Le nom est obligatoire.")
        String nom,
        @NotBlank(message = "Le prénom est obligatoire.")
        String prenom,
        @Email(message = "L’adresse e-mail est invalide.")
        String email,
        String telephone,
        String numPermis,
        LocalDate dateInscription,
        List<@NotNull @Valid ReservationRequest> reservations
) {
}
