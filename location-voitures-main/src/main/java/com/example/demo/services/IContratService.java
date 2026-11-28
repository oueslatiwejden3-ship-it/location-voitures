package com.example.demo.services;

import com.example.demo.entities.Contrat;

import java.util.List;

public interface IContratService {

    Contrat add(Contrat contrat);

    Contrat findById(Long id);

    List<Contrat> findAll();

    Contrat update(Contrat contrat);

    void deleteById(Long id);

}
