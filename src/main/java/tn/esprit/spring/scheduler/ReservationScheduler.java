package tn.esprit.spring.scheduler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import tn.esprit.spring.service.IReservationService;

@Component
public class ReservationScheduler {

    private static final Logger logger = LoggerFactory.getLogger(ReservationScheduler.class);

    private final IReservationService reservationService;

    public ReservationScheduler(IReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @Scheduled(cron = "0 0 0 * * *", zone = "Africa/Tunis")
    public void verifierReservationsExpirees() {
        int nombreTermine = reservationService.terminerReservationsExpirees();
        if (nombreTermine > 0) {
            logger.info("{} réservation(s) confirmée(s) expirée(s) passée(s) au statut TERMINEE.", nombreTermine);
        }
    }
}
