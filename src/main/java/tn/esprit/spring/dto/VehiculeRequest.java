package tn.esprit.spring.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.util.List;
import tn.esprit.spring.domain.CategorieVehicule;
import tn.esprit.spring.domain.StatutVehicule;
import tn.esprit.spring.dto.ReferencesDTO.AgenceRef;
import tn.esprit.spring.dto.ReferencesDTO.EquipementRef;

public record VehiculeRequest(
        @NotBlank(message = "L'immatriculation est obligatoire.")
        @Size(max = 20, message = "L'immatriculation ne doit pas dépasser 20 caractères.")
        String immatriculation,
        @NotBlank(message = "La marque est obligatoire.")
        @Size(max = 50, message = "La marque ne doit pas dépasser 50 caractères.")
        String marque,
        @NotBlank(message = "Le modèle est obligatoire.")
        @Size(max = 50, message = "Le modèle ne doit pas dépasser 50 caractères.")
        String modele,
        @NotNull(message = "La catégorie est obligatoire.")
        CategorieVehicule categorie,
        @NotNull(message = "Le tarif journalier est obligatoire.")
        @Positive(message = "Le tarif journalier doit être positif.")
        @Digits(integer = 8, fraction = 2, message = "Le tarif accepte au maximum 8 chiffres entiers et 2 décimales.")
        BigDecimal tarifJournalier,
        @NotNull(message = "Le statut est obligatoire.")
        StatutVehicule statut,
        @Valid
        AgenceRef agence,
        List<@NotNull @Valid EquipementRef> equipements
) {
}
