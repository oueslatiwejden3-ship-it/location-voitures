package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VehiculeDTO {

    private Long id;
    private String immatriculation;
    private String marque;
    private String modele;
    private int kilometrage;
}