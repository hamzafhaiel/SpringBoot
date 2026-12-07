package tn.esprit.spring.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.ResponseStatus;
import jakarta.validation.Valid;
import tn.esprit.spring.domain.CategorieVehicule;
import tn.esprit.spring.dto.ClientDTO;
import tn.esprit.spring.dto.ClientRequest;
import tn.esprit.spring.dto.ClientReservationsDTO;
import tn.esprit.spring.mapper.AutoLocRequestMapper;
import tn.esprit.spring.mapper.AutoLocResponseMapper;
import tn.esprit.spring.service.IClientService;

import java.util.List;

@RestController
@RequestMapping("/clients")
@Tag(name = "Clients", description = "Gestion des clients")
public class ClientController {

    private final IClientService clientService;
    private final AutoLocRequestMapper requestMapper;

    public ClientController(IClientService clientService, AutoLocRequestMapper requestMapper) {
        this.clientService = clientService;
        this.requestMapper = requestMapper;
    }

    @PostMapping
    @Operation(summary = "Créer un client")
    public ResponseEntity<ClientDTO> creer(@Valid @RequestBody ClientRequest client) {
        return ResponseEntity.status(HttpStatus.CREATED).body(AutoLocResponseMapper.toDto(clientService.creer(requestMapper.toEntity(client))));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Chercher un client par identifiant")
    public ClientDTO obtenirParId(@PathVariable long id) {
        return AutoLocResponseMapper.toDto(clientService.obtenirParId(id));
    }

    @PostMapping({"/ajouterreservationclient", "/ajouterReservationClient"})
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un client avec ses réservations")
    public ClientDTO ajouterReservationClient(@Valid @RequestBody ClientRequest c) {
        return AutoLocResponseMapper.toDto(clientService.ajouterReservationClient(requestMapper.toEntity(c)));
    }

    @GetMapping("/listall")
    @Operation(summary = "Lister les clients")
    public List<ClientDTO> listerTous() {
        return clientService.listerTous().stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/reservations-vehicules")
    @Operation(summary = "Rechercher les clients et leurs réservations par catégorie de véhicule")
    public List<ClientReservationsDTO> rechercherReservationsAvecVehicule(
            @RequestParam("nom") String nom,
            @RequestParam("prenom") String prenom,
            @Parameter(description = "Catégorie du véhicule", example = "CITADINE")
            @RequestParam("cv") CategorieVehicule categorie) {
        return clientService.rechercherReservationsAvecVehicule(nom, prenom, categorie);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un client")
    public ResponseEntity<ClientDTO> modifier(@PathVariable long id, @Valid @RequestBody ClientRequest client) {
        return ResponseEntity.ok(AutoLocResponseMapper.toDto(clientService.modifier(id, requestMapper.toEntity(client))));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un client")
    public ResponseEntity<Void> supprimer(@PathVariable long id) {
        clientService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
