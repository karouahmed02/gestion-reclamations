package com.reclamations.backend.repositories;

import com.reclamations.backend.entities.AgentSAV;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AgentSAVRepository extends JpaRepository<AgentSAV, Long> {
    List<AgentSAV> findByCompetence(String competence);
}
