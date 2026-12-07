package tn.esprit.spring.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import tn.esprit.spring.domain.RoleEmploye;
import tn.esprit.spring.dto.ReferencesDTO.AgenceRef;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record EmployeCreationDTO(
        String nom,
        String prenom,
        RoleEmploye role,
        AgenceRef agence
) {
}
