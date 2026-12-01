package com.example.demo.services;

import com.example.demo.domaine.Vehicule;

import java.util.List;

public interface IVehiculeService {

    Vehicule getById(Long id);

    List<Vehicule> findAll();

    Vehicule add(Vehicule vehicule);

    Vehicule update(Vehicule vehicule);

    void deleteById(Long id);

    Vehicule assignToAgence(Long idVehicule, Long idAgence);

    Vehicule removeFromAgence(Long idVehicule, Long idAgence);

    Vehicule assignToEquipements(Long idVehicule, Long idEquipement);

    Vehicule removeFromEquipements(Long idVehicule, Long idEquipement);
}
