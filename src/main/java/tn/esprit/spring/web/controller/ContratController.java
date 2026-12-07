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
import tn.esprit.spring.dto.ContratDTO;
import tn.esprit.spring.dto.ContratRequest;
import tn.esprit.spring.mapper.AutoLocRequestMapper;
import tn.esprit.spring.mapper.AutoLocResponseMapper;
import tn.esprit.spring.service.IContratService;

import java.util.List;

@RestController
@RequestMapping("/contrats")
@Tag(name = "Contrats", description = "Gestion des contrats de location")
public class ContratController {

    private final IContratService contratService;
    private final AutoLocRequestMapper requestMapper;

    public ContratController(IContratService contratService, AutoLocRequestMapper requestMapper) {
        this.contratService = contratService;
        this.requestMapper = requestMapper;
    }

    @PostMapping
    @Operation(summary = "Créer un contrat")
    public ResponseEntity<ContratDTO> creer(@Valid @RequestBody ContratRequest contrat) {
        return ResponseEntity.status(HttpStatus.CREATED).body(AutoLocResponseMapper.toDto(contratService.creer(requestMapper.toEntity(contrat))));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Chercher un contrat par identifiant")
    public ContratDTO obtenirParId(@PathVariable long id) {
        return AutoLocResponseMapper.toDto(contratService.obtenirParId(id));
    }

    @GetMapping("/listall")
    @Operation(summary = "Lister les contrats")
    public List<ContratDTO> listerTous() {
        return contratService.listerTous().stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un contrat")
    public ResponseEntity<ContratDTO> modifier(@PathVariable long id, @Valid @RequestBody ContratRequest contrat) {
        return ResponseEntity.ok(AutoLocResponseMapper.toDto(contratService.modifier(id, requestMapper.toEntity(contrat))));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un contrat")
    public ResponseEntity<Void> supprimer(@PathVariable long id) {
        contratService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
