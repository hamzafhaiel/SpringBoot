package tn.esprit.spring.service;

import org.springframework.stereotype.Service;
import tn.esprit.spring.service.tarification.StrategieTarification;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.Map;

@Service
public class TarificationService {

    private final Map<String, StrategieTarification> strategies;

    public TarificationService(Map<String, StrategieTarification> strategies) {
        this.strategies = strategies;
    }

    public BigDecimal calculer(String type, BigDecimal tarifJournalier, int jours) {
        if (jours <= 0) {
            throw new IllegalArgumentException("Le nombre de jours doit être positif.");
        }

        StrategieTarification strategie = strategies.get(type.trim().toUpperCase(Locale.ROOT));
        if (strategie == null) {
            throw new IllegalArgumentException("Type de tarif inconnu : " + type);
        }

        return BigDecimal.valueOf(strategie.calculer(tarifJournalier.doubleValue(), jours))
                .setScale(2, RoundingMode.HALF_UP);
    }
}
