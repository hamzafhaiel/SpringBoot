package tn.esprit.spring.dto;

import tn.esprit.spring.domain.CategorieVehicule;
import tn.esprit.spring.domain.StatutReservation;

import java.time.LocalDate;

public record ClientReservationVehiculeDTO(
        Long idClient,
        String nom,
        String prenom,
        String email,
        String telephone,
        LocalDate dateInscription,
        Long idReservation,
        StatutReservation statut,
        LocalDate dateDebut,
        LocalDate dateFin,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie
) {
}
