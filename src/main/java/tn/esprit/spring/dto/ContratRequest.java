package tn.esprit.spring.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import tn.esprit.spring.dto.ReferencesDTO.PaiementRef;

public record ContratRequest(
        LocalDate dateSignature,
        @PositiveOrZero(message = "Le montant total doit être positif ou nul.")
        BigDecimal montantTotal,
        boolean valide,
        List<@NotNull @Valid PaiementRef> paiements
) {
}
