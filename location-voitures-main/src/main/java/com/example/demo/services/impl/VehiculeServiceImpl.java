package com.example.demo.services.impl;

import com.example.demo.domaine.Agence;
import com.example.demo.domaine.Equipement;
import com.example.demo.domaine.Vehicule;
import com.example.demo.repositories.AgenceRepository;
import com.example.demo.repositories.EquipementRepository;
import com.example.demo.repositories.VehiculeRepository;
import com.example.demo.services.IVehiculeService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class VehiculeServiceImpl implements IVehiculeService {

    private final VehiculeRepository vehiculeRepository;
    private final AgenceRepository agenceRepository;
    private final EquipementRepository equipementRepository;

    @Override
    @Transactional(readOnly = true)
    public Vehicule getById(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("vehicule not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> findAll() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule add(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule update(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteById(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public Vehicule assignToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getById(idVehicule);
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("agence not found"));
        // affectation
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule removeFromAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getById(idVehicule);
        // on vérifie que le véhicule appartient bien à cette agence
        if (vehicule.getAgence() == null || !vehicule.getAgence().getIdAgence().equals(idAgence)) {
            throw new EntityNotFoundException("ce vehicule n'appartient pas a cette agence");
        }
        // désaffectation
        vehicule.setAgence(null);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule assignToEquipements(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getById(idVehicule);
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("equipement not found"));
        // la collection doit être initialisée dans l'entité Vehicule
        vehicule.getEquipements().add(equipement);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule removeFromEquipements(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getById(idVehicule);
        // on retire l'équipement et on vérifie qu'il était bien affecté à ce véhicule
        boolean retire = vehicule.getEquipements()
                .removeIf(e -> e.getIdEquipement().equals(idEquipement));
        if (!retire) {
            throw new EntityNotFoundException("ce vehicule n'a pas cet equipement");
        }
        return vehiculeRepository.save(vehicule);
    }
}