package com.example.demo.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AgenceDTO {
    private Long idAgence;
    private String nom;
    private String ville;
    private String adresse;
    private String telephone;
}
