package tn.esprit.spring.mapper;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Component;
import tn.esprit.spring.domain.Agence;
import tn.esprit.spring.domain.Client;
import tn.esprit.spring.domain.Contrat;
import tn.esprit.spring.domain.Employe;
import tn.esprit.spring.domain.Equipement;
import tn.esprit.spring.domain.Maintenance;
import tn.esprit.spring.domain.Paiement;
import tn.esprit.spring.domain.Reservation;
import tn.esprit.spring.domain.Vehicule;
import tn.esprit.spring.dto.AgenceRequest;
import tn.esprit.spring.dto.ClientRequest;
import tn.esprit.spring.dto.ContratRequest;
import tn.esprit.spring.dto.EmployeRequest;
import tn.esprit.spring.dto.EquipementRequest;
import tn.esprit.spring.dto.MaintenanceRequest;
import tn.esprit.spring.dto.PaiementRequest;
import tn.esprit.spring.dto.ReservationRequest;
import tn.esprit.spring.dto.ReferencesDTO.AgenceRef;
import tn.esprit.spring.dto.VehiculeRequest;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.stream.Collectors;

@Component
public class AutoLocRequestMapper {

    private final EntityManager entityManager;

    public AutoLocRequestMapper(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public Agence toEntity(AgenceRequest request) {
        Agence entity = new Agence();
        entity.setNom(request.nom());
        entity.setVille(request.ville());
        entity.setAdresse(request.adresse());
        entity.setTelephone(request.telephone());
        return entity;
    }

    public Client toEntity(ClientRequest request) {
        Client entity = new Client();
        entity.setNom(request.nom());
        entity.setPrenom(request.prenom());
        entity.setEmail(request.email());
        entity.setTelephone(request.telephone());
        entity.setNumPermis(request.numPermis());
        entity.setDateInscription(request.dateInscription());
        if (request.reservations() != null) {
            entity.setReservations(request.reservations().stream().map(this::toEntity)
                    .collect(Collectors.toCollection(ArrayList::new)));
        }
        return entity;
    }

    public Contrat toEntity(ContratRequest request) {
        Contrat entity = new Contrat();
        entity.setDateSignature(request.dateSignature());
        entity.setMontantTotal(request.montantTotal());
        entity.setValide(request.valide());
        if (request.paiements() != null) {
            entity.setPaiements(request.paiements().stream()
                    .map(reference -> exiger(Paiement.class, reference.idPaiement()))
                    .collect(Collectors.toCollection(ArrayList::new)));
        }
        return entity;
    }

    public Employe toEntity(EmployeRequest request) {
        Employe entity = new Employe();
        entity.setNom(request.nom());
        entity.setPrenom(request.prenom());
        entity.setRole(request.role());
        entity.setAgence(resoudreAgence(request.agence()));
        return entity;
    }

    public Agence resoudreAgence(AgenceRef reference) {
        return reference == null ? null : exiger(Agence.class, reference.idAgence());
    }

    public Equipement toEntity(EquipementRequest request) {
        Equipement entity = new Equipement();
        entity.setLibelle(request.libelle());
        return entity;
    }

    public Maintenance toEntity(MaintenanceRequest request) {
        Maintenance entity = new Maintenance();
        entity.setDateDebut(request.dateDebut());
        entity.setDateFin(request.dateFin());
        entity.setDescription(request.description());
        if (request.vehicule() != null) {
            entity.setVehicule(exiger(Vehicule.class, request.vehicule().idVehicule()));
        }
        return entity;
    }

    public Paiement toEntity(PaiementRequest request) {
        Paiement entity = new Paiement();
        entity.setMontant(request.montant());
        entity.setDatePaiement(request.datePaiement());
        entity.setModePaiement(request.modePaiement());
        return entity;
    }

    public Reservation toEntity(ReservationRequest request) {
        Reservation entity = new Reservation();
        entity.setDateDebut(request.dateDebut());
        entity.setDateFin(request.dateFin());
        entity.setStatut(request.statut());
        if (request.contrat() != null) {
            entity.setContrat(toEntity(request.contrat()));
        }
        if (request.vehicule() != null) {
            entity.setVehicule(exiger(Vehicule.class, request.vehicule().idVehicule()));
        }
        return entity;
    }

    public Vehicule toEntity(VehiculeRequest request) {
        Vehicule entity = new Vehicule();
        entity.setImmatriculation(request.immatriculation());
        entity.setMarque(request.marque());
        entity.setModele(request.modele());
        entity.setCategorie(request.categorie());
        entity.setTarifJournalier(request.tarifJournalier());
        entity.setStatut(request.statut());
        if (request.agence() != null) {
            entity.setAgence(exiger(Agence.class, request.agence().idAgence()));
        }
        if (request.equipements() != null) {
            entity.setEquipements(request.equipements().stream()
                    .map(reference -> exiger(Equipement.class, reference.idEquipement()))
                    .collect(Collectors.toCollection(LinkedHashSet::new)));
        }
        return entity;
    }

    private <T> T exiger(Class<T> type, Long id) {
        T entity = entityManager.find(type, id);
        if (entity == null) {
            throw new EntityNotFoundException(type.getSimpleName() + " introuvable avec l'identifiant " + id);
        }
        return entity;
    }
}
