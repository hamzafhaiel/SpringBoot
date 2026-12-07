package tn.esprit.spring.dto;

public record AgenceDTO(
        Long idAgence,
        String nom,
        String ville,
        String adresse,
        String telephone
) {
}
