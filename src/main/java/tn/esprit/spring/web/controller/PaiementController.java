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
import tn.esprit.spring.dto.PaiementDTO;
import tn.esprit.spring.dto.PaiementRequest;
import tn.esprit.spring.mapper.AutoLocRequestMapper;
import tn.esprit.spring.mapper.AutoLocResponseMapper;
import tn.esprit.spring.service.IPaiementService;

import java.util.List;

@RestController
@RequestMapping("/paiements")
@Tag(name = "Paiements", description = "Gestion des paiements")
public class PaiementController {

    private final IPaiementService paiementService;
    private final AutoLocRequestMapper requestMapper;

    public PaiementController(IPaiementService paiementService, AutoLocRequestMapper requestMapper) {
        this.paiementService = paiementService;
        this.requestMapper = requestMapper;
    }

    @PostMapping
    @Operation(summary = "Créer un paiement")
    public ResponseEntity<PaiementDTO> creer(@Valid @RequestBody PaiementRequest paiement) {
        return ResponseEntity.status(HttpStatus.CREATED).body(AutoLocResponseMapper.toDto(paiementService.creer(requestMapper.toEntity(paiement))));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Chercher un paiement par identifiant")
    public PaiementDTO obtenirParId(@PathVariable long id) {
        return AutoLocResponseMapper.toDto(paiementService.obtenirParId(id));
    }

    @GetMapping("/listall")
    @Operation(summary = "Lister les paiements")
    public List<PaiementDTO> listerTous() {
        return paiementService.listerTous().stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un paiement")
    public ResponseEntity<PaiementDTO> modifier(@PathVariable long id, @Valid @RequestBody PaiementRequest paiement) {
        return ResponseEntity.ok(AutoLocResponseMapper.toDto(paiementService.modifier(id, requestMapper.toEntity(paiement))));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un paiement")
    public ResponseEntity<Void> supprimer(@PathVariable long id) {
        paiementService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
