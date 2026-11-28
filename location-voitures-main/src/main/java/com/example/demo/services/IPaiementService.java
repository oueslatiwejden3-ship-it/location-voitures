package com.example.demo.services;

import com.example.demo.entities.Paiement;

import java.util.List;

public interface IPaiementService {

    Paiement add(Paiement paiement);

    Paiement findById(Long id);

    List<Paiement> findAll();

    Paiement update(Paiement paiement);

    void deleteById(Long id);

}
