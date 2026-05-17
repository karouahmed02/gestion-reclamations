package com.reclamations.backend.services;

import com.reclamations.backend.entities.SuiviReclamation;
import com.reclamations.backend.repositories.SuiviReclamationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SuiviReclamationService {

    private final SuiviReclamationRepository suiviRepository;

    public List<SuiviReclamation> getAll() {
        return suiviRepository.findAll();
    }

    public SuiviReclamation getById(Long id) {
        return suiviRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Suivi non trouvé avec l'id: " + id));
    }

    public SuiviReclamation create(SuiviReclamation suivi) {
        return suiviRepository.save(suivi);
    }

    public SuiviReclamation update(Long id, SuiviReclamation suivi) {
        SuiviReclamation existing = getById(id);
        existing.setMessage(suivi.getMessage());
        existing.setAction(suivi.getAction());
        return suiviRepository.save(existing);
    }

    public void delete(Long id) {
        getById(id);
        suiviRepository.deleteById(id);
    }

    public List<SuiviReclamation> getByReclamation(Long reclamationId) {
        return suiviRepository.findByReclamationId(reclamationId);
    }
}
