package com.reclamations.backend.controllers;

import com.reclamations.backend.entities.Reclamation;
import com.reclamations.backend.entities.StatutReclamation;
import com.reclamations.backend.services.ReclamationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reclamations")
@RequiredArgsConstructor
@Tag(name = "Réclamations", description = "Gestion des réclamations clients")
@CrossOrigin(origins = "*")
public class ReclamationController {

    private final ReclamationService reclamationService;

    @GetMapping
    @Operation(summary = "Récupérer toutes les réclamations")
    public ResponseEntity<List<Reclamation>> getAll() {
        return ResponseEntity.ok(reclamationService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une réclamation par ID")
    public ResponseEntity<Reclamation> getById(@PathVariable Long id) {
        return ResponseEntity.ok(reclamationService.getById(id));
    }

    @GetMapping("/statut/{statut}")
    @Operation(summary = "Filtrer les réclamations par statut")
    public ResponseEntity<List<Reclamation>> getByStatut(@PathVariable StatutReclamation statut) {
        return ResponseEntity.ok(reclamationService.getByStatut(statut));
    }

    @GetMapping("/client/{clientId}")
    @Operation(summary = "Récupérer les réclamations d'un client")
    public ResponseEntity<List<Reclamation>> getByClient(@PathVariable Long clientId) {
        return ResponseEntity.ok(reclamationService.getByClient(clientId));
    }

    @PostMapping
    @Operation(summary = "Créer une nouvelle réclamation")
    public ResponseEntity<Reclamation> create(@Valid @RequestBody Reclamation reclamation) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reclamationService.create(reclamation));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier une réclamation")
    public ResponseEntity<Reclamation> update(@PathVariable Long id, @Valid @RequestBody Reclamation reclamation) {
        return ResponseEntity.ok(reclamationService.update(id, reclamation));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une réclamation")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        reclamationService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/affecter/{agentId}")
    @Operation(summary = "Affecter un agent à une réclamation")
    public ResponseEntity<Reclamation> affecterAgent(@PathVariable Long id, @PathVariable Long agentId) {
        return ResponseEntity.ok(reclamationService.affecterAgent(id, agentId));
    }

    @PutMapping("/{id}/statut/{statut}")
    @Operation(summary = "Changer le statut d'une réclamation")
    public ResponseEntity<Reclamation> changerStatut(@PathVariable Long id, @PathVariable StatutReclamation statut) {
        return ResponseEntity.ok(reclamationService.changerStatut(id, statut));
    }

    @GetMapping("/rapport")
    @Operation(summary = "Rapport de satisfaction client")
    public ResponseEntity<Map<String, Object>> getRapport() {
        return ResponseEntity.ok(reclamationService.getRapportSatisfaction());
    }
}
