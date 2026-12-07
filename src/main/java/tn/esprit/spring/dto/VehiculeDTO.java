package tn.esprit.spring.dto;

import java.math.BigDecimal;
import java.util.List;
import tn.esprit.spring.domain.CategorieVehicule;
import tn.esprit.spring.domain.StatutVehicule;

public record VehiculeDTO(
        Long idVehicule,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        AgenceDTO agence,
        List<EquipementDTO> equipements
) {
}
