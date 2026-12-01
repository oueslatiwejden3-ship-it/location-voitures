package com.example.demo.services.impl;

import com.example.demo.domaine.Agence;
import com.example.demo.repositories.AgenceRepository;
import com.example.demo.services.IAgenceService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AgenceServiceImpl implements IAgenceService {
    private final AgenceRepository agenceRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Agence> findAll() {
        return agenceRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Agence findById(long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable : " + id));
    }

    @Override
    public Agence add(Agence agence) {
        agence.setIdAgence(null);
        return agenceRepository.save(agence);
    }

    @Override
    public Agence update(Agence agence) {
        Agence existante = findById(agence.getIdAgence());
        existante.setNom(agence.getNom());
        existante.setVille(agence.getVille());
        existante.setAdresse(agence.getAdresse());
        existante.setTelephone(agence.getTelephone());
        return existante;
    }

    @Override
    public void delete(long id) {
        Agence agence = findById(id);
        // Vehicules et employes survivent a leur agence (pas de cascade)
        agence.getVehicules().forEach(v -> v.setAgence(null));
        agence.getEmployes().forEach(e -> e.setAgence(null));
        agenceRepository.delete(agence);
    }
}
