package com.reclamations.backend.controllers;

import com.reclamations.backend.entities.SuiviReclamation;
import com.reclamations.backend.services.SuiviReclamationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/suivis")
@RequiredArgsConstructor
@Tag(name = "Suivi Réclamations", description = "Historique et suivi des réclamations")
@CrossOrigin(origins = "*")
public class SuiviReclamationController {

    private final SuiviReclamationService suiviService;

    @GetMapping
    @Operation(summary = "Récupérer tous les suivis")
    public ResponseEntity<List<SuiviReclamation>> getAll() {
        return ResponseEntity.ok(suiviService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un suivi par ID")
    public ResponseEntity<SuiviReclamation> getById(@PathVariable Long id) {
        return ResponseEntity.ok(suiviService.getById(id));
    }

    @GetMapping("/reclamation/{reclamationId}")
    @Operation(summary = "Récupérer les suivis d'une réclamation")
    public ResponseEntity<List<SuiviReclamation>> getByReclamation(@PathVariable Long reclamationId) {
        return ResponseEntity.ok(suiviService.getByReclamation(reclamationId));
    }

    @PostMapping
    @Operation(summary = "Ajouter un suivi")
    public ResponseEntity<SuiviReclamation> create(@Valid @RequestBody SuiviReclamation suivi) {
        return ResponseEntity.status(HttpStatus.CREATED).body(suiviService.create(suivi));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un suivi")
    public ResponseEntity<SuiviReclamation> update(@PathVariable Long id, @Valid @RequestBody SuiviReclamation suivi) {
        return ResponseEntity.ok(suiviService.update(id, suivi));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un suivi")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        suiviService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
