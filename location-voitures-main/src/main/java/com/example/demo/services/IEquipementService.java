package com.example.demo.services;

import com.example.demo.entities.Equipement;

import java.util.List;

public interface IEquipementService {

    Equipement add(Equipement equipement);

    Equipement findById(Long id);

    List<Equipement> findAll();

    Equipement update(Equipement equipement);

    void deleteById(Long id);

}
