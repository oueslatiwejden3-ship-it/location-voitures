package com.example.demo.services.impl;

import com.example.demo.domaine.Equipement;
import com.example.demo.repositories.EquipementRepository;
import com.example.demo.services.IEquipementService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EquipementServiceImpl implements IEquipementService {
    private final EquipementRepository equipementRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Equipement> findAll() {
        return equipementRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Equipement findById(long id) {
        return equipementRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Equipement introuvable : " + id));
    }

    @Override
    public Equipement add(Equipement equipement) {
        equipement.setIdEquipement(null);
        return equipementRepository.save(equipement);
    }

    @Override
    public Equipement update(Equipement equipement) {
        Equipement existant = findById(equipement.getIdEquipement());
        existant.setLibelle(equipement.getLibelle());
        return existant;
    }

    @Override
    public void delete(long id) {
        Equipement equipement = findById(id);
        // Vehicule est le cote proprietaire de la table vehicule_equipement
        equipement.getVehicules().forEach(v -> v.getEquipements().remove(equipement));
        equipementRepository.delete(equipement);
    }
}
