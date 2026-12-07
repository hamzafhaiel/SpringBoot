package tn.esprit.spring.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import tn.esprit.spring.domain.RoleEmploye;
import tn.esprit.spring.dto.ReferencesDTO.AgenceRef;

public record EmployeRequest(
        @NotBlank(message = "Le nom est obligatoire.")
        String nom,
        @NotBlank(message = "Le prénom est obligatoire.")
        String prenom,
        @NotNull(message = "Le rôle est obligatoire.")
        RoleEmploye role,
        @Valid
        AgenceRef agence
) {
}
