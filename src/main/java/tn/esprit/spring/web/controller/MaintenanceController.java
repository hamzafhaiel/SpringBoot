package tn.esprit.spring.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import tn.esprit.spring.dto.MaintenanceDTO;
import tn.esprit.spring.dto.MaintenanceRequest;
import tn.esprit.spring.mapper.AutoLocRequestMapper;
import tn.esprit.spring.mapper.AutoLocResponseMapper;
import tn.esprit.spring.service.IMaintenanceService;

import java.util.List;

@RestController
@RequestMapping("/maintenances")
@Tag(name = "Maintenances", description = "Gestion des opérations de maintenance")
public class MaintenanceController {

    private final IMaintenanceService maintenanceService;
    private final AutoLocRequestMapper requestMapper;

    public MaintenanceController(IMaintenanceService maintenanceService, AutoLocRequestMapper requestMapper) {
        this.maintenanceService = maintenanceService;
        this.requestMapper = requestMapper;
    }

    @PostMapping
    @Operation(summary = "Créer une maintenance")
    public ResponseEntity<MaintenanceDTO> creer(@Valid @RequestBody MaintenanceRequest maintenance) {
        return ResponseEntity.status(HttpStatus.CREATED).body(AutoLocResponseMapper.toDto(maintenanceService.creer(requestMapper.toEntity(maintenance))));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Chercher une maintenance par identifiant")
    public MaintenanceDTO obtenirParId(@PathVariable long id) {
        return AutoLocResponseMapper.toDto(maintenanceService.obtenirParId(id));
    }

    @GetMapping("/listall")
    @Operation(summary = "Lister les maintenances")
    public List<MaintenanceDTO> listerTous() {
        return maintenanceService.listerTous().stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier une maintenance")
    public ResponseEntity<MaintenanceDTO> modifier(@PathVariable long id, @Valid @RequestBody MaintenanceRequest maintenance) {
        return ResponseEntity.ok(AutoLocResponseMapper.toDto(maintenanceService.modifier(id, requestMapper.toEntity(maintenance))));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une maintenance")
    public ResponseEntity<Void> supprimer(@PathVariable long id) {
        maintenanceService.supprimer(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/affecterMaintenanceVehicule/{idm}/{idV}")
    @Operation(summary = "Affecter une maintenance à un véhicule")
    public MaintenanceDTO affecterMaintenanceVehicule(@PathVariable long idm, @PathVariable long idV) {
        return AutoLocResponseMapper.toDto(maintenanceService.affecterMaintenanceVehicule(idm, idV));
    }
}
