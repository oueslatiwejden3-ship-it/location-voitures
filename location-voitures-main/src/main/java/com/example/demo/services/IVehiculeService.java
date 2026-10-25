package com.example.demo.services;

import com.example.demo.domaine.Vehicule;

import java.util.List;

public interface IVehiculeService {
    List<Vehicule> findAll();
    Vehicule findById(long id);
    Vehicule add(Vehicule vehicule);
    Vehicule update(Vehicule vehicule);
    void delete(long id);
}
