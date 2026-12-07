package tn.esprit.spring.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public final class ReferencesDTO {

    private ReferencesDTO() {
    }

    public record AgenceRef(
            @NotNull(message = "L’identifiant est obligatoire.")
            @Positive(message = "L’identifiant doit être positif.")
            Long idAgence
    ) {
    }

    public record VehiculeRef(
            @NotNull(message = "L’identifiant est obligatoire.")
            @Positive(message = "L’identifiant doit être positif.")
            Long idVehicule
    ) {
    }

    public record EquipementRef(
            @NotNull(message = "L’identifiant est obligatoire.")
            @Positive(message = "L’identifiant doit être positif.")
            Long idEquipement
    ) {
    }

    public record PaiementRef(
            @NotNull(message = "L’identifiant est obligatoire.")
            @Positive(message = "L’identifiant doit être positif.")
            Long idPaiement
    ) {
    }
}
