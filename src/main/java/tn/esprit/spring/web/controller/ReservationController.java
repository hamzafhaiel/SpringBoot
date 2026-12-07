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
import org.springframework.web.bind.annotation.ResponseStatus;
import jakarta.validation.Valid;
import tn.esprit.spring.dto.ReservationDTO;
import tn.esprit.spring.dto.ReservationRequest;
import tn.esprit.spring.mapper.AutoLocRequestMapper;
import tn.esprit.spring.mapper.AutoLocResponseMapper;
import tn.esprit.spring.service.IReservationService;

import java.util.List;

@RestController
@RequestMapping("/reservations")
@Tag(name = "Réservations", description = "Gestion des réservations de véhicules")
public class ReservationController {

    private final IReservationService reservationService;
    private final AutoLocRequestMapper requestMapper;

    public ReservationController(IReservationService reservationService, AutoLocRequestMapper requestMapper) {
        this.reservationService = reservationService;
        this.requestMapper = requestMapper;
    }

    @PostMapping
    @Operation(summary = "Créer une réservation")
    public ResponseEntity<ReservationDTO> creer(@Valid @RequestBody ReservationRequest reservation) {
        return ResponseEntity.status(HttpStatus.CREATED).body(AutoLocResponseMapper.toDto(reservationService.creer(requestMapper.toEntity(reservation))));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Chercher une réservation par identifiant")
    public ReservationDTO obtenirParId(@PathVariable long id) {
        return AutoLocResponseMapper.toDto(reservationService.obtenirParId(id));
    }

    @PostMapping({"/ajouterreservationcontrat", "/ajouterReservationContrat"})
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer une réservation avec son contrat")
    public ReservationDTO ajouterReservationContrat(@Valid @RequestBody ReservationRequest r) {
        return AutoLocResponseMapper.toDto(reservationService.ajouterReservationContrat(requestMapper.toEntity(r)));
    }

    @GetMapping("/listall")
    @Operation(summary = "Lister les réservations")
    public List<ReservationDTO> listerTous() {
        return reservationService.listerTous().stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier une réservation")
    public ResponseEntity<ReservationDTO> modifier(@PathVariable long id, @Valid @RequestBody ReservationRequest reservation) {
        return ResponseEntity.ok(AutoLocResponseMapper.toDto(reservationService.modifier(id, requestMapper.toEntity(reservation))));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une réservation")
    public ResponseEntity<Void> supprimer(@PathVariable long id) {
        reservationService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
