package com.reclamations.backend.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "suivi_reclamations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SuiviReclamation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le message est obligatoire")
    @Column(length = 1000)
    private String message;

    @ManyToOne
    @JoinColumn(name = "reclamation_id")
    @NotNull(message = "La réclamation est obligatoire")
    private Reclamation reclamation;

    @ManyToOne
    @JoinColumn(name = "employe_id")
    private AgentSAV employe;

    @NotBlank(message = "L'action est obligatoire")
    private String action;

    private LocalDateTime date = LocalDateTime.now();
}
