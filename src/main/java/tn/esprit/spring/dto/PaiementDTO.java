package tn.esprit.spring.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import tn.esprit.spring.domain.ModePaiement;

public record PaiementDTO(
        Long idPaiement,
        BigDecimal montant,
        LocalDate datePaiement,
        ModePaiement modePaiement
) {
}
