package com.example.demo.dto;

import com.example.demo.entities.CategorieVehicule;
import com.example.demo.entities.StatutVehicule;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehiculeDTO {
    private Long idVehicule;
    private @NotBlank String immatriculation;
    private String marque;
    private String modele;
    private CategorieVehicule categorie;
    private double tarifJournalier;
    private StatutVehicule statut;
    private Long idAgence;
    private String nomAgence;
}
