package tn.esprit.spring.service.tarification;

public interface StrategieTarification {

    double calculer(double tarifJournalier, int jours);
}
