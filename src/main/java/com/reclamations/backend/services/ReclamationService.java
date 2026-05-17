package com.reclamations.backend.services;

import com.reclamations.backend.entities.*;
import com.reclamations.backend.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
@RequiredArgsConstructor
public class ReclamationService {

    private final ReclamationRepository reclamationRepository;
    private final AgentSAVRepository agentRepository;
    private final ClientRepository clientRepository;

    public List<Reclamation> getAll() {
        return reclamationRepository.findAll();
    }

    public Reclamation getById(Long id) {
        return reclamationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Réclamation non trouvée avec l'id: " + id));
    }

    public Reclamation create(Reclamation reclamation) {
        reclamation.setStatut(StatutReclamation.OUVERTE);
        return reclamationRepository.save(reclamation);
    }

    public Reclamation update(Long id, Reclamation reclamation) {
        Reclamation existing = getById(id);
        existing.setProduit(reclamation.getProduit());
        existing.setDescription(reclamation.getDescription());
        existing.setStatut(reclamation.getStatut());
        existing.setNote(reclamation.getNote());
        return reclamationRepository.save(existing);
    }

    public void delete(Long id) {
        getById(id);
        reclamationRepository.deleteById(id);
    }

    public List<Reclamation> getByStatut(StatutReclamation statut) {
        return reclamationRepository.findByStatut(statut);
    }

    public List<Reclamation> getByClient(Long clientId) {
        return reclamationRepository.findByClientId(clientId);
    }

    public Reclamation affecterAgent(Long reclamationId, Long agentId) {
        Reclamation reclamation = getById(reclamationId);
        AgentSAV agent = agentRepository.findById(agentId)
                .orElseThrow(() -> new RuntimeException("Agent non trouvé avec l'id: " + agentId));
        reclamation.setAgent(agent);
        reclamation.setStatut(StatutReclamation.EN_COURS);
        return reclamationRepository.save(reclamation);
    }

    public Reclamation changerStatut(Long id, StatutReclamation statut) {
        Reclamation reclamation = getById(id);
        reclamation.setStatut(statut);
        return reclamationRepository.save(reclamation);
    }

    public Map<String, Object> getRapportSatisfaction() {
        Map<String, Object> rapport = new HashMap<>();

        long total = reclamationRepository.count();
        long resolues = reclamationRepository.countResolved();
        Double moyenneNote = reclamationRepository.findAverageNote();

        // Comptage par statut
        Map<String, Long> parStatut = new HashMap<>();
        for (StatutReclamation statut : StatutReclamation.values()) {
            parStatut.put(statut.name(), (long) reclamationRepository.findByStatut(statut).size());
        }

        rapport.put("totalReclamations", total);
        rapport.put("reclamationsResolues", resolues);
        rapport.put("tauxResolution", total > 0 ? (resolues * 100.0 / total) : 0);
        rapport.put("moyenneNote", moyenneNote != null ? Math.round(moyenneNote * 10.0) / 10.0 : 0);
        rapport.put("parStatut", parStatut);

        return rapport;
    }
}
