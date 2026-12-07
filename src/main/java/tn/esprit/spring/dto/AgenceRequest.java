package tn.esprit.spring.dto;

import jakarta.validation.constraints.NotBlank;

public record AgenceRequest(
        @NotBlank(message = "Le nom est obligatoire.")
        String nom,
        String ville,
        String adresse,
        String telephone
) {
}
