package tn.esprit.spring.service;

import tn.esprit.spring.domain.Vehicule;
import tn.esprit.spring.domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    Vehicule creer(Vehicule vehicule);
    Vehicule obtenirParId(long id);
    List<Vehicule> listerTous();
    Vehicule modifier(long id, Vehicule vehicule);
    void supprimer(long id);
    Vehicule affecterEquipementVehicule(long idv, long ideq);

    List<Vehicule> rechercherParMarque(String marque);
    List<Vehicule> rechercherParMarqueContenant(String mot);
    List<Vehicule> rechercherParMarqueCommencantPar(String debut);
    List<Vehicule> rechercherParMarqueSeTerminantPar(String fin);
    List<Vehicule> rechercherParMarqueSansCasse(String marque);
    List<Vehicule> rechercherParModele(String modele);
    boolean existeParImmatriculation(String immatriculation);
    long compterParMarque(String marque);
    List<Vehicule> rechercherParTarifSuperieur(BigDecimal tarif);
    List<Vehicule> rechercherParTarifInferieur(BigDecimal tarif);
    List<Vehicule> rechercherParTarifSuperieurOuEgal(BigDecimal tarif);
    List<Vehicule> rechercherParTarifEntre(BigDecimal tarifMin, BigDecimal tarifMax);
    List<Vehicule> trierParTarifCroissant();
    List<Vehicule> trierParTarifDecroissant();
    List<Vehicule> rechercherParMarqueEtTrierParTarifCroissant(String marque);
    List<Vehicule> rechercherParMarqueEtTarifSuperieur(String marque, BigDecimal tarif);
    List<Vehicule> rechercherParMarqueOuModele(String marque, String modele);
    List<Vehicule> rechercherParMarques(List<String> marques);
    List<Vehicule> rechercherHorsMarques(List<String> marques);
    List<Vehicule> rechercherParStatut(StatutVehicule statut);
    List<Vehicule> rechercherDisponiblesParTarifCroissant();
    List<Vehicule> rechercherParAgence(long idAgence);
    List<Vehicule> rechercherParVilleAgence(String ville);
    List<Vehicule> rechercherParNomAgenceContenant(String mot);
    List<Vehicule> rechercherParAgenceEtMarque(long idAgence, String marque);
    List<Vehicule> rechercherSansAgence();
    List<Vehicule> rechercherAvecAgence();
    long compterParAgence(long idAgence);
    boolean agencePossedeVehicules(long idAgence);
}
