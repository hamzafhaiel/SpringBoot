package tn.esprit.spring.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.spring.domain.Reservation;
import tn.esprit.spring.domain.StatutReservation;
import tn.esprit.spring.domain.StatutVehicule;
import tn.esprit.spring.domain.Vehicule;
import tn.esprit.spring.repository.ReservationRepository;
import tn.esprit.spring.repository.VehiculeRepository;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

@Service
public class ReservationService implements IReservationService {

    private final ReservationRepository reservationRepository;
    private final VehiculeRepository vehiculeRepository;

    public ReservationService(ReservationRepository reservationRepository, VehiculeRepository vehiculeRepository) {
        this.reservationRepository = reservationRepository;
        this.vehiculeRepository = vehiculeRepository;
    }

    @Override
    public Reservation creer(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation ajouterReservationContrat(Reservation r) {
        return reservationRepository.save(r);
    }

    @Override
    @Transactional
    public int terminerReservationsExpirees() {
        LocalDate aujourdHui = LocalDate.now(ZoneId.of("Africa/Tunis"));
        List<Reservation> expirees = reservationRepository.findByStatutAndDateFinBefore(
                StatutReservation.CONFIRMEE,
                aujourdHui


        );

        expirees.forEach(reservation -> reservation.setStatut(StatutReservation.TERMINEE));
        reservationRepository.saveAll(expirees);

        List<StatutReservation> statutsActifs = List.of(
                StatutReservation.EN_ATTENTE,
                StatutReservation.CONFIRMEE
        );

        for (Reservation reservation : expirees) {
            Vehicule vehicule = reservation.getVehicule();
            if (vehicule != null
                    && vehicule.getStatut() == StatutVehicule.LOUE
                    && !reservationRepository.existsByVehicule_IdVehiculeAndStatutInAndDateFinGreaterThanEqual(
                            vehicule.getIdVehicule(), statutsActifs, aujourdHui)) {
                vehicule.setStatut(StatutVehicule.DISPONIBLE);
                vehiculeRepository.save(vehicule);
            }
        }

        return expirees.size();
    }

    @Override
    public Reservation obtenirParId(long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Reservation introuvable avec l'identifiant " + id));
    }

    @Override
    public List<Reservation> listerTous() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation modifier(long id, Reservation reservation) {
        Reservation existante = obtenirParId(id);
        existante.setDateDebut(reservation.getDateDebut());
        existante.setDateFin(reservation.getDateFin());
        existante.setStatut(reservation.getStatut());
        return reservationRepository.save(existante);
    }

    @Override
    public void supprimer(long id) {
        obtenirParId(id);
        reservationRepository.deleteById(id);
    }
}
