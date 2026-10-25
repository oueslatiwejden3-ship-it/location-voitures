package com.example.demo.services.impl;

import com.example.demo.domaine.Contrat;
import com.example.demo.domaine.Paiement;
import com.example.demo.repositories.ContratRepository;
import com.example.demo.services.IContratService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ContratServiceImpl implements IContratService {
    private final ContratRepository contratRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Contrat> findAll() {
        return contratRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Contrat findById(long id) {
        return contratRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Contrat introuvable : " + id));
    }

    @Override
    public Contrat add(Contrat contrat) {
        contrat.setIdContrat(null);
        // Composition : on rattache chaque paiement recu a son contrat (cascade ALL)
        List<Paiement> paiements = contrat.getPaiements() == null ? List.of() : contrat.getPaiements();
        contrat.setPaiements(new ArrayList<>());
        paiements.forEach(contrat::addPaiement);
        return contratRepository.save(contrat);
    }

    @Override
    public Contrat update(Contrat contrat) {
        // Les paiements ne sont pas touches ici : orphanRemoval les supprimerait si la liste arrivait vide
        Contrat existant = findById(contrat.getIdContrat());
        existant.setDateSignature(contrat.getDateSignature());
        existant.setMontantTotal(contrat.getMontantTotal());
        existant.setValide(contrat.isValide());
        return existant;
    }

    @Override
    public void delete(long id) {
        Contrat contrat = findById(id);
        if (contrat.getReservation() != null) {
            contrat.getReservation().setContrat(null);
        }
        contratRepository.delete(contrat);
    }
}
