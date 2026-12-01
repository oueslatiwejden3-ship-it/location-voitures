package com.example.demo.services.impl;

import com.example.demo.domaine.Contrat;
import com.example.demo.domaine.Paiement;
import com.example.demo.repositories.PaiementRepository;
import com.example.demo.services.IPaiementService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PaiementServiceImpl implements IPaiementService {
    private final PaiementRepository paiementRepository;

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
        paiement.setIdPaiement(null);
        if (paiement.getDatePaiement() == null) {
            paiement.setDatePaiement(LocalDate.now());
        }
        // Le paiement est le parent : on rattache les contrats recus (cascade ALL)
        List<Contrat> contrats = paiement.getContrats() == null ? List.of() : new ArrayList<>(paiement.getContrats());
        paiement.setContrats(new ArrayList<>());
        contrats.forEach(contrat -> {
            contrat.setIdContrat(null);
            paiement.addContrat(contrat);
        });
        return paiementRepository.save(paiement);
    }

    @Override
    public Paiement update(Paiement paiement) {
        // Les contrats ne sont pas touches ici : orphanRemoval les supprimerait si la liste arrivait vide
        Paiement existant = findById(paiement.getIdPaiement());
        existant.setMontant(paiement.getMontant());
        existant.setDatePaiement(paiement.getDatePaiement());
        existant.setModePaiement(paiement.getModePaiement());
        return existant;
    }

    @Override
    public void delete(long id) {
        Paiement paiement = findById(id);
        // Cascade ALL : les contrats partent avec le paiement. On detache d'abord leurs reservations.
        paiement.getContrats().forEach(contrat -> {
            if (contrat.getReservation() != null) {
                contrat.getReservation().setContrat(null);
            }
        });
        paiementRepository.delete(paiement);
    }
}