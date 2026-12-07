package tn.esprit.spring.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tn.esprit.spring.domain.Employe;
import tn.esprit.spring.dto.EmployeCreationDTO;
import tn.esprit.spring.dto.EmployeDTO;
import tn.esprit.spring.dto.EmployeRequest;
import tn.esprit.spring.mapper.AutoLocRequestMapper;
import tn.esprit.spring.mapper.AutoLocResponseMapper;
import tn.esprit.spring.mapper.EmployeMapper;
import tn.esprit.spring.service.IEmployeService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/employes")
@Tag(name = "Employés", description = "Gestion des employés des agences")
public class EmployeController {

    private static final String EXEMPLE_ERREUR_VALIDATION = """
            {"nom":"Le nom est obligatoire.","role":"Le rôle est obligatoire."}
            """;

    private final IEmployeService employeService;
    private final AutoLocRequestMapper requestMapper;
    private final EmployeMapper employeMapper;

    public EmployeController(IEmployeService employeService, AutoLocRequestMapper requestMapper,
                             EmployeMapper employeMapper) {
        this.employeService = employeService;
        this.requestMapper = requestMapper;
        this.employeMapper = employeMapper;
    }

    @GetMapping("/test")
    @Operation(summary = "Tester le contrôleur", description = "Vérifie que le service web Employe répond.")
    public String testerController() {
        return "Le contrôleur Employe fonctionne.";
    }

    @PostMapping
    @Operation(summary = "Créer un employé avec le mapping manuel")
    @ApiResponse(responseCode = "201", description = "Employé créé")
    @ApiResponse(responseCode = "400", description = "Données invalides",
            content = @Content(mediaType = "application/json", schema = @Schema(type = "object"),
                    examples = @ExampleObject(value = EXEMPLE_ERREUR_VALIDATION)))
    public ResponseEntity<EmployeCreationDTO> creer(@Valid @RequestBody EmployeRequest demande) {
        Employe employe = employeService.creer(requestMapper.toEntity(demande));
        EmployeCreationDTO reponse = new EmployeCreationDTO(
                employe.getNom(), employe.getPrenom(), employe.getRole(), demande.agence());
        return repondreCreation(employe, reponse);
    }

    @PostMapping("/mapstruct")
    @Operation(summary = "Créer un employé avec MapStruct")
    @ApiResponse(responseCode = "201", description = "Employé créé")
    @ApiResponse(responseCode = "400", description = "Données invalides",
            content = @Content(mediaType = "application/json", schema = @Schema(type = "object"),
                    examples = @ExampleObject(value = EXEMPLE_ERREUR_VALIDATION)))
    public ResponseEntity<EmployeCreationDTO> creerAvecMapStruct(@Valid @RequestBody EmployeRequest demande) {
        Employe employe = employeService.creer(employeMapper.toEntity(demande));
        return repondreCreation(employe, employeMapper.toCreationDto(employe));
    }

    private ResponseEntity<EmployeCreationDTO> repondreCreation(Employe employe, EmployeCreationDTO reponse) {
        URI location = ServletUriComponentsBuilder.fromCurrentContextPath()
                .pathSegment("employes", employe.getIdEmploye().toString())
                .build().toUri();
        return ResponseEntity.created(location).body(reponse);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Chercher un employé par identifiant")
    public EmployeDTO obtenirParId(@PathVariable long id) {
        return AutoLocResponseMapper.toDto(employeService.obtenirParId(id));
    }

    @GetMapping("/listall")
    @Operation(summary = "Lister les employés")
    public List<EmployeDTO> listerTous() {
        return employeService.listerTous().stream().map(AutoLocResponseMapper::toDto).toList();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un employé")
    @ApiResponse(responseCode = "200", description = "Employé modifié")
    @ApiResponse(responseCode = "400", description = "Données invalides",
            content = @Content(mediaType = "application/json", schema = @Schema(type = "object"),
                    examples = @ExampleObject(value = EXEMPLE_ERREUR_VALIDATION)))
    public ResponseEntity<EmployeDTO> modifier(@PathVariable long id, @Valid @RequestBody EmployeRequest employe) {
        return ResponseEntity.ok(AutoLocResponseMapper.toDto(employeService.modifier(id, requestMapper.toEntity(employe))));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un employé")
    public ResponseEntity<Void> supprimer(@PathVariable long id) {
        employeService.supprimer(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/affecterAgence/{idAgence}/{idEmploye}")
    @Operation(summary = "Affecter un employé à une agence")
    public EmployeDTO affecterAgenceEmploye(@PathVariable long idAgence, @PathVariable long idEmploye) {
        return AutoLocResponseMapper.toDto(employeService.affecterAgenceEmploye(idAgence, idEmploye));
    }
}
