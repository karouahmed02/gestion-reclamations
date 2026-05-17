package com.reclamations.backend.repositories;

import com.reclamations.backend.entities.SuiviReclamation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SuiviReclamationRepository extends JpaRepository<SuiviReclamation, Long> {
    List<SuiviReclamation> findByReclamationId(Long reclamationId);
    List<SuiviReclamation> findByEmployeId(Long employeId);
}
