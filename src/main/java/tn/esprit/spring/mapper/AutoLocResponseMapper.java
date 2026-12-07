package tn.esprit.spring.mapper;

import tn.esprit.spring.domain.Agence;
import tn.esprit.spring.domain.Client;
import tn.esprit.spring.domain.Contrat;
import tn.esprit.spring.domain.Employe;
import tn.esprit.spring.domain.Equipement;
import tn.esprit.spring.domain.Maintenance;
import tn.esprit.spring.domain.Paiement;
import tn.esprit.spring.domain.Reservation;
import tn.esprit.spring.domain.Vehicule;
import tn.esprit.spring.dto.AgenceDTO;
import tn.esprit.spring.dto.ClientDTO;
import tn.esprit.spring.dto.ContratDTO;
import tn.esprit.spring.dto.EmployeDTO;
import tn.esprit.spring.dto.EquipementDTO;
import tn.esprit.spring.dto.MaintenanceDTO;
import tn.esprit.spring.dto.PaiementDTO;
import tn.esprit.spring.dto.ReservationDTO;
import tn.esprit.spring.dto.VehiculeDTO;

public final class AutoLocResponseMapper {

    private AutoLocResponseMapper() {
    }

    public static AgenceDTO toDto(Agence agence) {
        return new AgenceDTO(
                agence.getIdAgence(),
                agence.getNom(),
                agence.getVille(),
                agence.getAdresse(),
                agence.getTelephone()
        );
    }

    public static ClientDTO toDto(Client client) {
        return new ClientDTO(
                client.getIdClient(),
                client.getNom(),
                client.getPrenom(),
                client.getEmail(),
                client.getTelephone(),
                client.getDateInscription(),
                client.getReservations().stream().map(AutoLocResponseMapper::toDto).toList()
        );
    }

    public static ContratDTO toDto(Contrat contrat) {
        return new ContratDTO(
                contrat.getIdContrat(),
                contrat.getDateSignature(),
                contrat.getMontantTotal(),
                contrat.isValide(),
                contrat.getPaiements().stream().map(AutoLocResponseMapper::toDto).toList()
        );
    }

    public static EmployeDTO toDto(Employe employe) {
        return new EmployeDTO(
                employe.getIdEmploye(),
                employe.getNom(),
                employe.getPrenom(),
                employe.getRole(),
                employe.getAgence() == null ? null : toDto(employe.getAgence())
        );
    }

    public static EquipementDTO toDto(Equipement equipement) {
        return new EquipementDTO(
                equipement.getIdEquipement(),
                equipement.getLibelle()
        );
    }

    public static MaintenanceDTO toDto(Maintenance maintenance) {
        return new MaintenanceDTO(
                maintenance.getIdMaintenance(),
                maintenance.getDateDebut(),
                maintenance.getDateFin(),
                maintenance.getDescription(),
                maintenance.getVehicule() == null ? null : toDto(maintenance.getVehicule())
        );
    }

    public static PaiementDTO toDto(Paiement paiement) {
        return new PaiementDTO(
                paiement.getIdPaiement(),
                paiement.getMontant(),
                paiement.getDatePaiement(),
                paiement.getModePaiement()
        );
    }

    public static ReservationDTO toDto(Reservation reservation) {
        return new ReservationDTO(
                reservation.getIdReservation(),
                reservation.getDateDebut(),
                reservation.getDateFin(),
                reservation.getStatut(),
                reservation.getContrat() == null ? null : toDto(reservation.getContrat()),
                reservation.getVehicule() == null ? null : toDto(reservation.getVehicule())
        );
    }

    public static VehiculeDTO toDto(Vehicule vehicule) {
        return new VehiculeDTO(
                vehicule.getIdVehicule(),
                vehicule.getImmatriculation(),
                vehicule.getMarque(),
                vehicule.getModele(),
                vehicule.getCategorie(),
                vehicule.getTarifJournalier(),
                vehicule.getStatut(),
                vehicule.getAgence() == null ? null : toDto(vehicule.getAgence()),
                vehicule.getEquipements().stream().map(AutoLocResponseMapper::toDto).toList()
        );
    }
}
