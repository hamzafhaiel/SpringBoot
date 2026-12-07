package tn.esprit.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.domain.Reservation;
import tn.esprit.spring.domain.StatutReservation;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByStatutAndDateFinBefore(StatutReservation statut, LocalDate dateFin);

    boolean existsByVehicule_IdVehiculeAndStatutInAndDateFinGreaterThanEqual(
            Long idVehicule,
            List<StatutReservation> statuts,
            LocalDate dateFin
    );
}
