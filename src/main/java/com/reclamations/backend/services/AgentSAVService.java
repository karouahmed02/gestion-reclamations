package com.reclamations.backend.services;

import com.reclamations.backend.entities.AgentSAV;
import com.reclamations.backend.repositories.AgentSAVRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AgentSAVService {

    private final AgentSAVRepository agentRepository;

    public List<AgentSAV> getAll() {
        return agentRepository.findAll();
    }

    public AgentSAV getById(Long id) {
        return agentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agent non trouvé avec l'id: " + id));
    }

    public AgentSAV create(AgentSAV agent) {
        return agentRepository.save(agent);
    }

    public AgentSAV update(Long id, AgentSAV agent) {
        AgentSAV existing = getById(id);
        existing.setNom(agent.getNom());
        existing.setCompetence(agent.getCompetence());
        return agentRepository.save(existing);
    }

    public void delete(Long id) {
        getById(id);
        agentRepository.deleteById(id);
    }

    public List<AgentSAV> getByCompetence(String competence) {
        return agentRepository.findByCompetence(competence);
    }
}
