package com.example.demo.services.impl;

import com.example.demo.domaine.Agence;
import com.example.demo.domaine.Equipement;
import com.example.demo.domaine.StatutVehicule;
import com.example.demo.domaine.Vehicule;
import com.example.demo.repositories.AgenceRepository;
import com.example.demo.repositories.EquipementRepository;
import com.example.demo.repositories.VehiculeRepository;
import com.example.demo.services.IVehiculeService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional
public class VehiculeServiceImpl implements IVehiculeService {
    private final VehiculeRepository vehiculeRepository;
    private final AgenceRepository agenceRepository;
    private final EquipementRepository equipementRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> findAll() {
        return vehiculeRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Vehicule findById(long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable : " + id));
    }

    @Override
    public Vehicule add(Vehicule vehicule) {
        vehicule.setIdVehicule(null);
        if (vehicule.getStatut() == null) {
            vehicule.setStatut(StatutVehicule.DISPONIBLE);
        }
        vehicule.setAgence(resoudreAgence(vehicule.getAgence()));
        vehicule.setEquipements(resoudreEquipements(vehicule.getEquipements()));
        // CascadeType.PERSIST : les maintenances envoyees avec le vehicule sont enregistrees aussi
        if (vehicule.getMaintenances() == null) {
            vehicule.setMaintenances(new ArrayList<>());
        }
        vehicule.getMaintenances().forEach(m -> m.setVehicule(vehicule));
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule update(Vehicule vehicule) {
        Vehicule existant = findById(vehicule.getIdVehicule());
        existant.setImmatriculation(vehicule.getImmatriculation());
        existant.setMarque(vehicule.getMarque());
        existant.setModele(vehicule.getModele());
        existant.setCategorie(vehicule.getCategorie());
        existant.setTarifJournalier(vehicule.getTarifJournalier());
        existant.setStatut(vehicule.getStatut());
        existant.setAgence(resoudreAgence(vehicule.getAgence()));
        existant.setEquipements(resoudreEquipements(vehicule.getEquipements()));
        return existant;
    }

    @Override
    public void delete(long id) {
        Vehicule vehicule = findById(id);
        // Reservations et maintenances gardent leur historique sans le vehicule
        vehicule.getReservations().forEach(r -> r.setVehicule(null));
        vehicule.getMaintenances().forEach(m -> m.setVehicule(null));
        vehiculeRepository.delete(vehicule);
    }

    private Agence resoudreAgence(Agence agence) {
        if (agence == null || agence.getIdAgence() == null) {
            return null;
        }
        return agenceRepository.findById(agence.getIdAgence())
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable : " + agence.getIdAgence()));
    }

    private Set<Equipement> resoudreEquipements(Set<Equipement> equipements) {
        Set<Equipement> resolus = new HashSet<>();
        if (equipements == null) {
            return resolus;
        }
        for (Equipement e : equipements) {
            resolus.add(equipementRepository.findById(e.getIdEquipement())
                    .orElseThrow(() -> new EntityNotFoundException("Equipement introuvable : " + e.getIdEquipement())));
        }
        return resolus;
    }
}
