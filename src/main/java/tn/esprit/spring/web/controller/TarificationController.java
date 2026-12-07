package tn.esprit.spring.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.spring.domain.Vehicule;
import tn.esprit.spring.service.IConsultationVehicule;
import tn.esprit.spring.service.TarificationService;

import java.math.BigDecimal;

@RestController
@RequestMapping("/vehicules/{id}/tarif")
@Tag(name = "Véhicules")
public class TarificationController {

    private final IConsultationVehicule consultationVehicule;
    private final TarificationService tarificationService;

    public TarificationController(IConsultationVehicule consultationVehicule,
                                   TarificationService tarificationService) {
        this.consultationVehicule = consultationVehicule;
        this.tarificationService = tarificationService;
    }

    @GetMapping
    @Operation(summary = "Calculer le prix d'une location")
    public BigDecimal calculer(
            @PathVariable("id") long id,
            @Parameter(description = "Politique tarifaire", example = "ENTREPRISE")
            @RequestParam("type") String type,
            @RequestParam("jours") int jours) {
        Vehicule vehicule = consultationVehicule.obtenirParId(id);
        return tarificationService.calculer(type, vehicule.getTarifJournalier(), jours);
    }
}
