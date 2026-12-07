package tn.esprit.spring.service;

import org.springframework.stereotype.Component;
import tn.esprit.spring.domain.Vehicule;

@Component
public class VehiculeValidator {

    public void valider(Vehicule vehicule) {
        if (vehicule.getTarifJournalier() == null || vehicule.getTarifJournalier().signum() <= 0) {
            throw new IllegalArgumentException("Le tarif journalier doit être positif.");
        }
    }
}
