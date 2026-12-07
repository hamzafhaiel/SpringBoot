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
import tn.esprit.spring.dto.EquipementDTO;
import tn.esprit.spring.dto.EquipementRequest;
import tn.esprit.spring.mapper.AutoLocRequestMapper;
import tn.esprit.spring.mapper.AutoLocResponseMapper;
import tn.esprit.spring.service.IEquipementService;

import java.util.List;

@RestController
@RequestMapping("/equipements")
@Tag(name = "Équipements", description = "Gestion des équipements")
public class EquipementController {

    private final IEquipementService equipementService;
    private final AutoLocRequestMapper requestMapper;

    public EquipementController(IEquipementService equipementService, AutoLocRequestMapper requestMapper) {
        this.equipementService = equipementService;
        this.requestMapper = requestMapper;
    }

    @PostMapping
    @Operation(summary = "Créer un équipement")
    public ResponseEntity<EquipementDTO> creer(@Valid @RequestBody EquipementRequest equipement) {
        return ResponseEntity.status(HttpStatus.CREATED).body(AutoLocResponseMapper.toDto(equipementService.creer(requestMapper.toEntity(equipement))));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Chercher un équipement par identifiant")
    public EquipementDTO obtenirParId(@PathVariable long id) {
        return AutoLocResponseMapper.toDto(equipementService.obtenirParId(id));
    }

    @GetMapping("/listall")
    @Operation(summary = "Lister les équipements")
    public List<EquipementDTO> listerTous() {
        return equipementService.listerTous().stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un équipement")
    public ResponseEntity<EquipementDTO> modifier(@PathVariable long id, @Valid @RequestBody EquipementRequest equipement) {
        return ResponseEntity.ok(AutoLocResponseMapper.toDto(equipementService.modifier(id, requestMapper.toEntity(equipement))));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un équipement")
    public ResponseEntity<Void> supprimer(@PathVariable long id) {
        equipementService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
