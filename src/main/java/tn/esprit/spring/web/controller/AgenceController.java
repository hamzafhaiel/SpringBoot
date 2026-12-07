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
import tn.esprit.spring.dto.AgenceDTO;
import tn.esprit.spring.dto.AgenceRequest;
import tn.esprit.spring.mapper.AutoLocRequestMapper;
import tn.esprit.spring.mapper.AutoLocResponseMapper;
import tn.esprit.spring.service.IAgenceService;

import java.util.List;

@RestController
@RequestMapping("/agences")
@Tag(name = "Agences", description = "Gestion des agences de location")
public class AgenceController {

    private final IAgenceService agenceService;
    private final AutoLocRequestMapper requestMapper;

    public AgenceController(IAgenceService agenceService, AutoLocRequestMapper requestMapper) {
        this.agenceService = agenceService;
        this.requestMapper = requestMapper;
    }

    @PostMapping
    @Operation(summary = "Créer une agence")
    public ResponseEntity<AgenceDTO> creer(@Valid @RequestBody AgenceRequest agence) {
        return ResponseEntity.status(HttpStatus.CREATED).body(AutoLocResponseMapper.toDto(agenceService.creer(requestMapper.toEntity(agence))));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Chercher une agence par identifiant")
    public AgenceDTO obtenirParId(@PathVariable long id) {
        return AutoLocResponseMapper.toDto(agenceService.obtenirParId(id));
    }

    @GetMapping("/listall")
    @Operation(summary = "Lister les agences")
    public List<AgenceDTO> listerTous() {
        return agenceService.listerTous().stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier une agence")
    public ResponseEntity<AgenceDTO> modifier(@PathVariable long id, @Valid @RequestBody AgenceRequest agence) {
        return ResponseEntity.ok(AutoLocResponseMapper.toDto(agenceService.modifier(id, requestMapper.toEntity(agence))));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une agence")
    public ResponseEntity<Void> supprimer(@PathVariable long id) {
        agenceService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
