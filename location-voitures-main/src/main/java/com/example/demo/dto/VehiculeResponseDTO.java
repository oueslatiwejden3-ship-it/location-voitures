package com.example.demo.dto;

import com.example.demo.entities.CategorieVehicule;
import com.example.demo.entities.StatutVehicule;

import java.util.List;

public record VehiculeResponseDTO(
        Long id,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        double tarifJournalier,
        StatutVehicule statut,
        String nomAgence,
        List<String> libellesEquipements
) {
}
