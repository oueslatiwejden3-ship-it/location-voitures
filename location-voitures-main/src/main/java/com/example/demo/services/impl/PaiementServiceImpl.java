package com.example.demo.services.impl;

import com.example.demo.domaine.Contrat;
import com.example.demo.domaine.Paiement;
import com.example.demo.repositories.ContratRepository;
import com.example.demo.repositories.PaiementRepository;
import com.example.demo.services.IPaiementService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PaiementServiceImpl implements IPaiementService {
    private final PaiementRepository paiementRepository;
    private final ContratRepository contratRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Paiement> findAll() {
        return paiementRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Paiement findById(long id) {
        return paiementRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Paiement introuvable : " + id));
    }

    @Override
    public Paiement add(Paiement paiement) {
        // Un paiement n'existe que rattache a un contrat : il passe par Contrat.addPaiement
        Long idContrat = paiement.getIdContrat();
        if (idContrat == null) {
            throw new IllegalArgumentException("Un paiement doit etre rattache a un contrat (idContrat)");
        }
        Contrat contrat = contratRepository.findById(idContrat)
                .orElseThrow(() -> new EntityNotFoundException("Contrat introuvable : " + idContrat));
        paiement.setIdPaiement(null);
        if (paiement.getDatePaiement() == null) {
            paiement.setDatePaiement(LocalDate.now());
        }
        contrat.addPaiement(paiement);
        return paiementRepository.save(paiement);
    }

    @Override
    public Paiement update(Paiement paiement) {
        Paiement existant = findById(paiement.getIdPaiement());
        existant.setMontant(paiement.getMontant());
        existant.setDatePaiement(paiement.getDatePaiement());
        existant.setModePaiement(paiement.getModePaiement());
        return existant;
    }

    @Override
    public void delete(long id) {
        Paiement paiement = findById(id);
        // orphanRemoval : retirer le paiement de son contrat le supprime en base
        paiement.getContrat().removePaiement(paiement);
    }
}
