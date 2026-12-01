package com.example.demo.services;

import com.example.demo.domaine.Equipement;

import java.util.List;

public interface IEquipementService {
    List<Equipement> findAll();
    Equipement findById(long id);
    Equipement add(Equipement equipement);
    Equipement update(Equipement equipement);
    void delete(long id);
}
