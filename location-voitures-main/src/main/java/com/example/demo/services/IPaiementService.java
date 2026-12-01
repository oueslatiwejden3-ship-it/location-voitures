package com.example.demo.services;

import com.example.demo.domaine.Paiement;

import java.util.List;

public interface IPaiementService {
    List<Paiement> findAll();
    Paiement findById(long id);
    Paiement add(Paiement paiement);
    Paiement update(Paiement paiement);
    void delete(long id);
}
