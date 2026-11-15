package tn.esprit.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.domain.StatutVehicule;
import tn.esprit.spring.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // 1. Véhicules d'une marque
    List<Vehicule> findByMarque(String marque);

    // 2–5. Recherche textuelle sur la marque
    List<Vehicule> findByMarqueContaining(String mot);
    List<Vehicule> findByMarqueStartingWith(String debut);
    List<Vehicule> findByMarqueEndingWith(String fin);
    List<Vehicule> findByMarqueIgnoreCase(String marque);

    // 6–8. Recherche, existence et comptage
    List<Vehicule> findByModele(String modele);
    boolean existsByImmatriculation(String immatriculation);
    long countByMarque(String marque);

    // 9–12. Comparaisons de tarifs
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);
    List<Vehicule> findByTarifJournalierBetween(BigDecimal tarifMin, BigDecimal tarifMax);

    // 13–16. Tri et filtres combinés
    List<Vehicule> findAllByOrderByTarifJournalierAsc();
    List<Vehicule> findAllByOrderByTarifJournalierDesc();
    List<Vehicule> findByMarqueOrderByTarifJournalierAsc(String marque);
    List<Vehicule> findByMarqueAndTarifJournalierGreaterThan(String marque, BigDecimal tarif);

    // 17–21. Opérateurs logiques, listes et statut
    List<Vehicule> findByMarqueOrModele(String marque, String modele);
    List<Vehicule> findByMarqueIn(List<String> marques);
    List<Vehicule> findByMarqueNotIn(List<String> marques);
    List<Vehicule> findByStatut(StatutVehicule statut);
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    // 22–29. Navigation dans l'association Agence–Vehicule
    List<Vehicule> findByAgence_IdAgence(Long idAgence);
    List<Vehicule> findByAgence_Ville(String ville);
    List<Vehicule> findByAgence_NomContaining(String mot);
    List<Vehicule> findByAgence_IdAgenceAndMarque(Long idAgence, String marque);
    List<Vehicule> findByAgenceIsNull();
    List<Vehicule> findByAgenceIsNotNull();
    long countByAgence_IdAgence(Long idAgence);
    boolean existsByAgence_IdAgence(Long idAgence);
}
