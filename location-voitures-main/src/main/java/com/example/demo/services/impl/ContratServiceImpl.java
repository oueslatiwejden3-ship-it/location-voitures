package com.example.demo.services.impl;

import com.example.demo.domaine.Contrat;
import com.example.demo.domaine.Paiement;
import com.example.demo.repositories.ContratRepository;
import com.example.demo.repositories.PaiementRepository;
import com.example.demo.services.IContratService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ContratServiceImpl implements IContratService {
    private final ContratRepository contratRepository;
    private final PaiementRepository paiementRepository;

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
        // Un contrat est l'enfant : il n'existe que rattache a un paiement (idPaiement)
        Long idPaiement = contrat.getIdPaiement();
        if (idPaiement == null) {
            throw new IllegalArgumentException("Un contrat doit etre rattache a un paiement (idPaiement)");
        }
        Paiement paiement = paiementRepository.findById(idPaiement)
                .orElseThrow(() -> new EntityNotFoundException("Paiement introuvable : " + idPaiement));
        contrat.setIdContrat(null);
        paiement.addContrat(contrat);
        return contratRepository.save(contrat);
    }

    @Override
    public Contrat update(Contrat contrat) {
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
        if (contrat.getPaiement() != null) {
            // orphanRemoval : retirer le contrat de son paiement le supprime en base
            contrat.getPaiement().removeContrat(contrat);
        } else {
            contratRepository.delete(contrat);
        }
    }
}
