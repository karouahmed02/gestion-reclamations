package com.reclamations.backend.controllers;

import com.reclamations.backend.entities.AgentSAV;
import com.reclamations.backend.services.AgentSAVService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/agents")
@RequiredArgsConstructor
@Tag(name = "Agents SAV", description = "Gestion des agents SAV")
@CrossOrigin(origins = "*")
public class AgentSAVController {

    private final AgentSAVService agentService;

    @GetMapping
    @Operation(summary = "Récupérer tous les agents")
    public ResponseEntity<List<AgentSAV>> getAll() {
        return ResponseEntity.ok(agentService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un agent par ID")
    public ResponseEntity<AgentSAV> getById(@PathVariable Long id) {
        return ResponseEntity.ok(agentService.getById(id));
    }

    @GetMapping("/competence/{competence}")
    @Operation(summary = "Récupérer les agents par compétence")
    public ResponseEntity<List<AgentSAV>> getByCompetence(@PathVariable String competence) {
        return ResponseEntity.ok(agentService.getByCompetence(competence));
    }

    @PostMapping
    @Operation(summary = "Créer un nouvel agent")
    public ResponseEntity<AgentSAV> create(@Valid @RequestBody AgentSAV agent) {
        return ResponseEntity.status(HttpStatus.CREATED).body(agentService.create(agent));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un agent")
    public ResponseEntity<AgentSAV> update(@PathVariable Long id, @Valid @RequestBody AgentSAV agent) {
        return ResponseEntity.ok(agentService.update(id, agent));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un agent")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        agentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
