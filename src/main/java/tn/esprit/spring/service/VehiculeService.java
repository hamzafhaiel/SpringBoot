package tn.esprit.spring.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import tn.esprit.spring.domain.Equipement;
import tn.esprit.spring.domain.StatutVehicule;
import tn.esprit.spring.domain.Vehicule;
import tn.esprit.spring.repository.EquipementRepository;
import tn.esprit.spring.repository.VehiculeRepository;

import java.util.List;
import java.math.BigDecimal;

@Service
public class VehiculeService implements IVehiculeService {

    private final VehiculeRepository vehiculeRepository;
    private final EquipementRepository equipementRepository;
    private final VehiculeValidator vehiculeValidator;

    public VehiculeService(VehiculeRepository vehiculeRepository, EquipementRepository equipementRepository,
                           VehiculeValidator vehiculeValidator) {
        this.vehiculeRepository = vehiculeRepository;
        this.equipementRepository = equipementRepository;
        this.vehiculeValidator = vehiculeValidator;
    }

    @Override
    public Vehicule creer(Vehicule vehicule) {
        vehiculeValidator.valider(vehicule);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule obtenirParId(long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable avec l'identifiant " + id));
    }

    @Override
    public List<Vehicule> listerTous() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule modifier(long id, Vehicule vehicule) {
        Vehicule existant = obtenirParId(id);
        existant.setImmatriculation(vehicule.getImmatriculation());
        existant.setMarque(vehicule.getMarque());
        existant.setModele(vehicule.getModele());
        existant.setCategorie(vehicule.getCategorie());
        existant.setTarifJournalier(vehicule.getTarifJournalier());
        existant.setStatut(vehicule.getStatut());
        return vehiculeRepository.save(existant);
    }

    @Override
    public void supprimer(long id) {
        obtenirParId(id);
        vehiculeRepository.deleteById(id);
    }

    @Override
    public Vehicule affecterEquipementVehicule(long idv, long ideq) {
        Vehicule vehicule = obtenirParId(idv);
        Equipement equipement = equipementRepository.findById(ideq)
                .orElseThrow(() -> new EntityNotFoundException("Équipement introuvable avec l'identifiant " + ideq));
        vehicule.getEquipements().add(equipement);
        return vehiculeRepository.save(vehicule);
    }

    @Override public List<Vehicule> rechercherParMarque(String marque) { return vehiculeRepository.findByMarque(marque); }
    @Override public List<Vehicule> rechercherParMarqueContenant(String mot) { return vehiculeRepository.findByMarqueContaining(mot); }
    @Override public List<Vehicule> rechercherParMarqueCommencantPar(String debut) { return vehiculeRepository.findByMarqueStartingWith(debut); }
    @Override public List<Vehicule> rechercherParMarqueSeTerminantPar(String fin) { return vehiculeRepository.findByMarqueEndingWith(fin); }
    @Override public List<Vehicule> rechercherParMarqueSansCasse(String marque) { return vehiculeRepository.findByMarqueIgnoreCase(marque); }
    @Override public List<Vehicule> rechercherParModele(String modele) { return vehiculeRepository.findByModele(modele); }
    @Override public boolean existeParImmatriculation(String immatriculation) { return vehiculeRepository.existsByImmatriculation(immatriculation); }
    @Override public long compterParMarque(String marque) { return vehiculeRepository.countByMarque(marque); }
    @Override public List<Vehicule> rechercherParTarifSuperieur(BigDecimal tarif) { return vehiculeRepository.findByTarifJournalierGreaterThan(tarif); }
    @Override public List<Vehicule> rechercherParTarifInferieur(BigDecimal tarif) { return vehiculeRepository.findByTarifJournalierLessThan(tarif); }
    @Override public List<Vehicule> rechercherParTarifSuperieurOuEgal(BigDecimal tarif) { return vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif); }
    @Override public List<Vehicule> rechercherParTarifEntre(BigDecimal tarifMin, BigDecimal tarifMax) { return vehiculeRepository.findByTarifJournalierBetween(tarifMin, tarifMax); }
    @Override public List<Vehicule> trierParTarifCroissant() { return vehiculeRepository.findAllByOrderByTarifJournalierAsc(); }
    @Override public List<Vehicule> trierParTarifDecroissant() { return vehiculeRepository.findAllByOrderByTarifJournalierDesc(); }
    @Override public List<Vehicule> rechercherParMarqueEtTrierParTarifCroissant(String marque) { return vehiculeRepository.findByMarqueOrderByTarifJournalierAsc(marque); }
    @Override public List<Vehicule> rechercherParMarqueEtTarifSuperieur(String marque, BigDecimal tarif) { return vehiculeRepository.findByMarqueAndTarifJournalierGreaterThan(marque, tarif); }
    @Override public List<Vehicule> rechercherParMarqueOuModele(String marque, String modele) { return vehiculeRepository.findByMarqueOrModele(marque, modele); }
    @Override public List<Vehicule> rechercherParMarques(List<String> marques) { return vehiculeRepository.findByMarqueIn(marques); }
    @Override public List<Vehicule> rechercherHorsMarques(List<String> marques) { return vehiculeRepository.findByMarqueNotIn(marques); }
    @Override public List<Vehicule> rechercherParStatut(StatutVehicule statut) { return vehiculeRepository.findByStatut(statut); }
    @Override public List<Vehicule> rechercherDisponiblesParTarifCroissant() { return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE); }
    @Override public List<Vehicule> rechercherParAgence(long idAgence) { return vehiculeRepository.findByAgence_IdAgence(idAgence); }
    @Override public List<Vehicule> rechercherParVilleAgence(String ville) { return vehiculeRepository.findByAgence_Ville(ville); }
    @Override public List<Vehicule> rechercherParNomAgenceContenant(String mot) { return vehiculeRepository.findByAgence_NomContaining(mot); }
    @Override public List<Vehicule> rechercherParAgenceEtMarque(long idAgence, String marque) { return vehiculeRepository.findByAgence_IdAgenceAndMarque(idAgence, marque); }
    @Override public List<Vehicule> rechercherSansAgence() { return vehiculeRepository.findByAgenceIsNull(); }
    @Override public List<Vehicule> rechercherAvecAgence() { return vehiculeRepository.findByAgenceIsNotNull(); }
    @Override public long compterParAgence(long idAgence) { return vehiculeRepository.countByAgence_IdAgence(idAgence); }
    @Override public boolean agencePossedeVehicules(long idAgence) { return vehiculeRepository.existsByAgence_IdAgence(idAgence); }
}
