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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.spring.domain.StatutVehicule;
import jakarta.validation.Valid;
import tn.esprit.spring.dto.VehiculeDTO;
import tn.esprit.spring.dto.VehiculeRequest;
import tn.esprit.spring.mapper.AutoLocRequestMapper;
import tn.esprit.spring.mapper.AutoLocResponseMapper;
import tn.esprit.spring.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/vehicules")
@Tag(name = "Véhicules", description = "Gestion de la flotte de véhicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;
    private final AutoLocRequestMapper requestMapper;

    public VehiculeController(IVehiculeService vehiculeService, AutoLocRequestMapper requestMapper) {
        this.vehiculeService = vehiculeService;
        this.requestMapper = requestMapper;
    }

    @PostMapping
    @Operation(summary = "Créer un véhicule")
    public ResponseEntity<VehiculeDTO> creer(@Valid @RequestBody VehiculeRequest vehicule) {
        return ResponseEntity.status(HttpStatus.CREATED).body(AutoLocResponseMapper.toDto(vehiculeService.creer(requestMapper.toEntity(vehicule))));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Chercher un véhicule par identifiant")
    public VehiculeDTO obtenirParId(@PathVariable long id) {
        return AutoLocResponseMapper.toDto(vehiculeService.obtenirParId(id));
    }

    @GetMapping("/listall")
    @Operation(summary = "Lister les véhicules")
    public List<VehiculeDTO> listerTous() {
        return vehiculeService.listerTous().stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un véhicule")
    public ResponseEntity<VehiculeDTO> modifier(@PathVariable long id, @Valid @RequestBody VehiculeRequest vehicule) {
        return ResponseEntity.ok(AutoLocResponseMapper.toDto(vehiculeService.modifier(id, requestMapper.toEntity(vehicule))));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un véhicule")
    public ResponseEntity<Void> supprimer(@PathVariable long id) {
        vehiculeService.supprimer(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/affecterEquipement/{idv}/{ideq}")
    @Operation(summary = "Affecter un équipement à un véhicule")
    public VehiculeDTO affecterEquipementVehicule(@PathVariable long idv, @PathVariable long ideq) {
        return AutoLocResponseMapper.toDto(vehiculeService.affecterEquipementVehicule(idv, ideq));
    }

    @GetMapping("/recherche/marque")
    @Operation(summary = "Rechercher les véhicules par marque")
    public List<VehiculeDTO> rechercherParMarque(@RequestParam String marque) {
        return vehiculeService.rechercherParMarque(marque).stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/marque/contient")
    @Operation(summary = "Rechercher les véhicules dont la marque contient un mot")
    public List<VehiculeDTO> rechercherParMarqueContenant(@RequestParam String mot) {
        return vehiculeService.rechercherParMarqueContenant(mot).stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/marque/commence-par")
    @Operation(summary = "Rechercher les véhicules dont la marque commence par une valeur")
    public List<VehiculeDTO> rechercherParMarqueCommencantPar(@RequestParam String valeur) {
        return vehiculeService.rechercherParMarqueCommencantPar(valeur).stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/marque/termine-par")
    @Operation(summary = "Rechercher les véhicules dont la marque se termine par une valeur")
    public List<VehiculeDTO> rechercherParMarqueSeTerminantPar(@RequestParam String valeur) {
        return vehiculeService.rechercherParMarqueSeTerminantPar(valeur).stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/marque/ignore-casse")
    @Operation(summary = "Rechercher une marque sans tenir compte de la casse")
    public List<VehiculeDTO> rechercherParMarqueSansCasse(@RequestParam String marque) {
        return vehiculeService.rechercherParMarqueSansCasse(marque).stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/modele")
    @Operation(summary = "Rechercher les véhicules par modèle")
    public List<VehiculeDTO> rechercherParModele(@RequestParam String modele) {
        return vehiculeService.rechercherParModele(modele).stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/immatriculation/existe")
    @Operation(summary = "Vérifier si une immatriculation existe")
    public boolean existeParImmatriculation(@RequestParam String immatriculation) {
        return vehiculeService.existeParImmatriculation(immatriculation);
    }

    @GetMapping("/recherche/marque/compter")
    @Operation(summary = "Compter les véhicules d'une marque")
    public long compterParMarque(@RequestParam String marque) {
        return vehiculeService.compterParMarque(marque);
    }

    @GetMapping("/recherche/tarif/superieur")
    @Operation(summary = "Rechercher les véhicules dont le tarif dépasse une valeur")
    public List<VehiculeDTO> rechercherParTarifSuperieur(@RequestParam BigDecimal valeur) {
        return vehiculeService.rechercherParTarifSuperieur(valeur).stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/tarif/inferieur")
    @Operation(summary = "Rechercher les véhicules dont le tarif est inférieur à une valeur")
    public List<VehiculeDTO> rechercherParTarifInferieur(@RequestParam BigDecimal valeur) {
        return vehiculeService.rechercherParTarifInferieur(valeur).stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/tarif/superieur-ou-egal")
    @Operation(summary = "Rechercher les véhicules dont le tarif est supérieur ou égal à une valeur")
    public List<VehiculeDTO> rechercherParTarifSuperieurOuEgal(@RequestParam BigDecimal valeur) {
        return vehiculeService.rechercherParTarifSuperieurOuEgal(valeur).stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/tarif/entre")
    @Operation(summary = "Rechercher les véhicules dont le tarif est compris entre deux valeurs")
    public List<VehiculeDTO> rechercherParTarifEntre(@RequestParam BigDecimal min, @RequestParam BigDecimal max) {
        return vehiculeService.rechercherParTarifEntre(min, max).stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/trier/tarif-croissant")
    @Operation(summary = "Trier les véhicules par tarif croissant")
    public List<VehiculeDTO> trierParTarifCroissant() {
        return vehiculeService.trierParTarifCroissant().stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/trier/tarif-decroissant")
    @Operation(summary = "Trier les véhicules par tarif décroissant")
    public List<VehiculeDTO> trierParTarifDecroissant() {
        return vehiculeService.trierParTarifDecroissant().stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/marque/trier-tarif-croissant")
    @Operation(summary = "Rechercher une marque et trier par tarif croissant")
    public List<VehiculeDTO> rechercherParMarqueEtTrier(@RequestParam String marque) {
        return vehiculeService.rechercherParMarqueEtTrierParTarifCroissant(marque).stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/marque/tarif-superieur")
    @Operation(summary = "Rechercher une marque avec un tarif supérieur à une valeur")
    public List<VehiculeDTO> rechercherParMarqueEtTarifSuperieur(@RequestParam String marque, @RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherParMarqueEtTarifSuperieur(marque, tarif).stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/marque-ou-modele")
    @Operation(summary = "Rechercher par marque ou modèle")
    public List<VehiculeDTO> rechercherParMarqueOuModele(@RequestParam String marque, @RequestParam String modele) {
        return vehiculeService.rechercherParMarqueOuModele(marque, modele).stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/marque/dans-liste")
    @Operation(summary = "Rechercher les véhicules dont la marque figure dans une liste")
    public List<VehiculeDTO> rechercherParMarques(@RequestParam List<String> marques) {
        return vehiculeService.rechercherParMarques(marques).stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/marque/hors-liste")
    @Operation(summary = "Rechercher les véhicules dont la marque ne figure pas dans une liste")
    public List<VehiculeDTO> rechercherHorsMarques(@RequestParam List<String> marques) {
        return vehiculeService.rechercherHorsMarques(marques).stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/statut")
    @Operation(summary = "Rechercher les véhicules par statut")
    public List<VehiculeDTO> rechercherParStatut(@RequestParam StatutVehicule statut) {
        return vehiculeService.rechercherParStatut(statut).stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/statut/disponibles/tarif-croissant")
    @Operation(summary = "Rechercher les véhicules disponibles et les trier par tarif croissant")
    public List<VehiculeDTO> rechercherDisponiblesParTarifCroissant() {
        return vehiculeService.rechercherDisponiblesParTarifCroissant().stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/agence/{idAgence}")
    @Operation(summary = "Rechercher les véhicules appartenant à une agence")
    public List<VehiculeDTO> rechercherParAgence(@PathVariable long idAgence) {
        return vehiculeService.rechercherParAgence(idAgence).stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/agence/ville")
    @Operation(summary = "Rechercher les véhicules d'une agence située dans une ville")
    public List<VehiculeDTO> rechercherParVilleAgence(@RequestParam String ville) {
        return vehiculeService.rechercherParVilleAgence(ville).stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/agence/nom-contient")
    @Operation(summary = "Rechercher les véhicules d'une agence dont le nom contient un mot")
    public List<VehiculeDTO> rechercherParNomAgenceContenant(@RequestParam String mot) {
        return vehiculeService.rechercherParNomAgenceContenant(mot).stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/agence/{idAgence}/marque")
    @Operation(summary = "Rechercher les véhicules d'une agence et d'une marque")
    public List<VehiculeDTO> rechercherParAgenceEtMarque(@PathVariable long idAgence, @RequestParam String marque) {
        return vehiculeService.rechercherParAgenceEtMarque(idAgence, marque).stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/sans-agence")
    @Operation(summary = "Rechercher les véhicules sans agence")
    public List<VehiculeDTO> rechercherSansAgence() {
        return vehiculeService.rechercherSansAgence().stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/avec-agence")
    @Operation(summary = "Rechercher les véhicules affectés à une agence")
    public List<VehiculeDTO> rechercherAvecAgence() {
        return vehiculeService.rechercherAvecAgence().stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @GetMapping("/recherche/agence/{idAgence}/compter")
    @Operation(summary = "Compter les véhicules d'une agence")
    public long compterParAgence(@PathVariable long idAgence) {
        return vehiculeService.compterParAgence(idAgence);
    }

    @GetMapping("/recherche/agence/{idAgence}/possede-vehicules")
    @Operation(summary = "Vérifier si une agence possède des véhicules")
    public boolean agencePossedeVehicules(@PathVariable long idAgence) {
        return vehiculeService.agencePossedeVehicules(idAgence);
    }
}
