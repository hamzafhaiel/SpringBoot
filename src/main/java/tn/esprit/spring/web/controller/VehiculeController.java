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
import tn.esprit.spring.domain.Vehicule;
import tn.esprit.spring.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/vehicules")
@Tag(name = "Véhicules", description = "Gestion de la flotte de véhicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    public VehiculeController(IVehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    @PostMapping
    @Operation(summary = "Créer un véhicule")
    public ResponseEntity<Vehicule> creer(@RequestBody Vehicule vehicule) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.creer(vehicule));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Chercher un véhicule par identifiant")
    public Vehicule obtenirParId(@PathVariable long id) {
        return vehiculeService.obtenirParId(id);
    }

    @GetMapping("/listall")
    @Operation(summary = "Lister les véhicules")
    public List<Vehicule> listerTous() {
        return vehiculeService.listerTous();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un véhicule")
    public ResponseEntity<Vehicule> modifier(@PathVariable long id, @RequestBody Vehicule vehicule) {
        return ResponseEntity.ok(vehiculeService.modifier(id, vehicule));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un véhicule")
    public ResponseEntity<Void> supprimer(@PathVariable long id) {
        vehiculeService.supprimer(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/affecterEquipement/{idv}/{ideq}")
    @Operation(summary = "Affecter un équipement à un véhicule")
    public Vehicule affecterEquipementVehicule(@PathVariable long idv, @PathVariable long ideq) {
        return vehiculeService.affecterEquipementVehicule(idv, ideq);
    }

    @GetMapping("/recherche/marque")
    @Operation(summary = "Rechercher les véhicules par marque")
    public List<Vehicule> rechercherParMarque(@RequestParam String marque) { return vehiculeService.rechercherParMarque(marque); }

    @GetMapping("/recherche/marque/contient")
    @Operation(summary = "Rechercher les véhicules dont la marque contient un mot")
    public List<Vehicule> rechercherParMarqueContenant(@RequestParam String mot) { return vehiculeService.rechercherParMarqueContenant(mot); }

    @GetMapping("/recherche/marque/commence-par")
    @Operation(summary = "Rechercher les véhicules dont la marque commence par une valeur")
    public List<Vehicule> rechercherParMarqueCommencantPar(@RequestParam String valeur) { return vehiculeService.rechercherParMarqueCommencantPar(valeur); }

    @GetMapping("/recherche/marque/termine-par")
    @Operation(summary = "Rechercher les véhicules dont la marque se termine par une valeur")
    public List<Vehicule> rechercherParMarqueSeTerminantPar(@RequestParam String valeur) { return vehiculeService.rechercherParMarqueSeTerminantPar(valeur); }

    @GetMapping("/recherche/marque/ignore-casse")
    @Operation(summary = "Rechercher une marque sans tenir compte de la casse")
    public List<Vehicule> rechercherParMarqueSansCasse(@RequestParam String marque) { return vehiculeService.rechercherParMarqueSansCasse(marque); }

    @GetMapping("/recherche/modele")
    @Operation(summary = "Rechercher les véhicules par modèle")
    public List<Vehicule> rechercherParModele(@RequestParam String modele) { return vehiculeService.rechercherParModele(modele); }

    @GetMapping("/recherche/immatriculation/existe")
    @Operation(summary = "Vérifier si une immatriculation existe")
    public boolean existeParImmatriculation(@RequestParam String immatriculation) { return vehiculeService.existeParImmatriculation(immatriculation); }

    @GetMapping("/recherche/marque/compter")
    @Operation(summary = "Compter les véhicules d'une marque")
    public long compterParMarque(@RequestParam String marque) { return vehiculeService.compterParMarque(marque); }

    @GetMapping("/recherche/tarif/superieur")
    @Operation(summary = "Rechercher les véhicules dont le tarif dépasse une valeur")
    public List<Vehicule> rechercherParTarifSuperieur(@RequestParam BigDecimal valeur) { return vehiculeService.rechercherParTarifSuperieur(valeur); }

    @GetMapping("/recherche/tarif/inferieur")
    @Operation(summary = "Rechercher les véhicules dont le tarif est inférieur à une valeur")
    public List<Vehicule> rechercherParTarifInferieur(@RequestParam BigDecimal valeur) { return vehiculeService.rechercherParTarifInferieur(valeur); }

    @GetMapping("/recherche/tarif/superieur-ou-egal")
    @Operation(summary = "Rechercher les véhicules dont le tarif est supérieur ou égal à une valeur")
    public List<Vehicule> rechercherParTarifSuperieurOuEgal(@RequestParam BigDecimal valeur) { return vehiculeService.rechercherParTarifSuperieurOuEgal(valeur); }

    @GetMapping("/recherche/tarif/entre")
    @Operation(summary = "Rechercher les véhicules dont le tarif est compris entre deux valeurs")
    public List<Vehicule> rechercherParTarifEntre(@RequestParam BigDecimal min, @RequestParam BigDecimal max) { return vehiculeService.rechercherParTarifEntre(min, max); }

    @GetMapping("/recherche/trier/tarif-croissant")
    @Operation(summary = "Trier les véhicules par tarif croissant")
    public List<Vehicule> trierParTarifCroissant() { return vehiculeService.trierParTarifCroissant(); }

    @GetMapping("/recherche/trier/tarif-decroissant")
    @Operation(summary = "Trier les véhicules par tarif décroissant")
    public List<Vehicule> trierParTarifDecroissant() { return vehiculeService.trierParTarifDecroissant(); }

    @GetMapping("/recherche/marque/trier-tarif-croissant")
    @Operation(summary = "Rechercher une marque et trier par tarif croissant")
    public List<Vehicule> rechercherParMarqueEtTrier(@RequestParam String marque) { return vehiculeService.rechercherParMarqueEtTrierParTarifCroissant(marque); }

    @GetMapping("/recherche/marque/tarif-superieur")
    @Operation(summary = "Rechercher une marque avec un tarif supérieur à une valeur")
    public List<Vehicule> rechercherParMarqueEtTarifSuperieur(@RequestParam String marque, @RequestParam BigDecimal tarif) { return vehiculeService.rechercherParMarqueEtTarifSuperieur(marque, tarif); }

    @GetMapping("/recherche/marque-ou-modele")
    @Operation(summary = "Rechercher par marque ou modèle")
    public List<Vehicule> rechercherParMarqueOuModele(@RequestParam String marque, @RequestParam String modele) { return vehiculeService.rechercherParMarqueOuModele(marque, modele); }

    @GetMapping("/recherche/marque/dans-liste")
    @Operation(summary = "Rechercher les véhicules dont la marque figure dans une liste")
    public List<Vehicule> rechercherParMarques(@RequestParam List<String> marques) { return vehiculeService.rechercherParMarques(marques); }

    @GetMapping("/recherche/marque/hors-liste")
    @Operation(summary = "Rechercher les véhicules dont la marque ne figure pas dans une liste")
    public List<Vehicule> rechercherHorsMarques(@RequestParam List<String> marques) { return vehiculeService.rechercherHorsMarques(marques); }

    @GetMapping("/recherche/statut")
    @Operation(summary = "Rechercher les véhicules par statut")
    public List<Vehicule> rechercherParStatut(@RequestParam StatutVehicule statut) { return vehiculeService.rechercherParStatut(statut); }

    @GetMapping("/recherche/statut/disponibles/tarif-croissant")
    @Operation(summary = "Rechercher les véhicules disponibles et les trier par tarif croissant")
    public List<Vehicule> rechercherDisponiblesParTarifCroissant() { return vehiculeService.rechercherDisponiblesParTarifCroissant(); }

    @GetMapping("/recherche/agence/{idAgence}")
    @Operation(summary = "Rechercher les véhicules appartenant à une agence")
    public List<Vehicule> rechercherParAgence(@PathVariable long idAgence) { return vehiculeService.rechercherParAgence(idAgence); }

    @GetMapping("/recherche/agence/ville")
    @Operation(summary = "Rechercher les véhicules d'une agence située dans une ville")
    public List<Vehicule> rechercherParVilleAgence(@RequestParam String ville) { return vehiculeService.rechercherParVilleAgence(ville); }

    @GetMapping("/recherche/agence/nom-contient")
    @Operation(summary = "Rechercher les véhicules d'une agence dont le nom contient un mot")
    public List<Vehicule> rechercherParNomAgenceContenant(@RequestParam String mot) { return vehiculeService.rechercherParNomAgenceContenant(mot); }

    @GetMapping("/recherche/agence/{idAgence}/marque")
    @Operation(summary = "Rechercher les véhicules d'une agence et d'une marque")
    public List<Vehicule> rechercherParAgenceEtMarque(@PathVariable long idAgence, @RequestParam String marque) { return vehiculeService.rechercherParAgenceEtMarque(idAgence, marque); }

    @GetMapping("/recherche/sans-agence")
    @Operation(summary = "Rechercher les véhicules sans agence")
    public List<Vehicule> rechercherSansAgence() { return vehiculeService.rechercherSansAgence(); }

    @GetMapping("/recherche/avec-agence")
    @Operation(summary = "Rechercher les véhicules affectés à une agence")
    public List<Vehicule> rechercherAvecAgence() { return vehiculeService.rechercherAvecAgence(); }

    @GetMapping("/recherche/agence/{idAgence}/compter")
    @Operation(summary = "Compter les véhicules d'une agence")
    public long compterParAgence(@PathVariable long idAgence) { return vehiculeService.compterParAgence(idAgence); }

    @GetMapping("/recherche/agence/{idAgence}/possede-vehicules")
    @Operation(summary = "Vérifier si une agence possède des véhicules")
    public boolean agencePossedeVehicules(@PathVariable long idAgence) { return vehiculeService.agencePossedeVehicules(idAgence); }
}
