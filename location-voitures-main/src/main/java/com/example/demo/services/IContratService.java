package com.example.demo.services;

import com.example.demo.domaine.Contrat;

import java.util.List;

public interface IContratService {
    List<Contrat> findAll();
    Contrat findById(long id);
    Contrat add(Contrat contrat);
    Contrat update(Contrat contrat);
    void delete(long id);
}
