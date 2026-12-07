package tn.esprit.spring.dto;

import tn.esprit.spring.domain.RoleEmploye;

public record EmployeDTO(
        Long idEmploye,
        String nom,
        String prenom,
        RoleEmploye role,
        AgenceDTO agence
) {
}
