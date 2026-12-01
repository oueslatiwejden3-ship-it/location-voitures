package com.example.demo.services;

import com.example.demo.entities.Agence;

import java.util.List;

public interface IAgenceService {

    Agence add(Agence agence);

    Agence findById(Long id);

    List<Agence> findAll();

    Agence update(Agence agence);

    void deleteById(Long id);

}
