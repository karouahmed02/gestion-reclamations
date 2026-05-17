package com.reclamations.backend.repositories;

import com.reclamations.backend.entities.Reclamation;
import com.reclamations.backend.entities.StatutReclamation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReclamationRepository extends JpaRepository<Reclamation, Long> {
    List<Reclamation> findByStatut(StatutReclamation statut);
    List<Reclamation> findByClientId(Long clientId);
    List<Reclamation> findByAgentId(Long agentId);

    @Query("SELECT AVG(r.note) FROM Reclamation r WHERE r.note IS NOT NULL")
    Double findAverageNote();

    @Query("SELECT COUNT(r) FROM Reclamation r WHERE r.statut = 'RESOLUE'")
    Long countResolved();
}
