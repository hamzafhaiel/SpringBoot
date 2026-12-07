package tn.esprit.spring.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record ContratDTO(
        Long idContrat,
        LocalDate dateSignature,
        BigDecimal montantTotal,
        boolean valide,
        List<PaiementDTO> paiements
) {
}
