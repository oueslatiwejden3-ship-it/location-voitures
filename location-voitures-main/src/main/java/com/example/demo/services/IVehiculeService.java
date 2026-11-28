package com.example.demo.services;

import com.example.demo.entities.Vehicule;
import com.example.demo.entities.CategorieVehicule;
import java.util.List;

public interface IVehiculeService {

    Vehicule add(Vehicule vehicule);

    Vehicule findById(Long id);

    List<Vehicule> findAll();

    Vehicule update(Vehicule vehicule);

    void deleteById(Long id);

    Vehicule assignToAgence(Long idVehicule, Long idAgence);

    Vehicule unassignFromAgence(Long idVehicule);

    Vehicule assignToEquipement(Long idVehicule, Long idEquipement);

    Vehicule unassignFromEquipement(Long idVehicule, Long idEquipement);

    Vehicule addAndAssignToAgence(Vehicule vehicule, Long idAgence);

    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    List<Vehicule> findByCategorieAndTarif(CategorieVehicule categorie, double min, double max);
}
