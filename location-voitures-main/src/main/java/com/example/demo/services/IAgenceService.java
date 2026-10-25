package com.example.demo.services;

import com.example.demo.domaine.Agence;

import java.util.List;

public interface IAgenceService {
    List<Agence> findAll();
    Agence findById(long id);
    Agence add(Agence agence);
    Agence update(Agence agence);
    void delete(long id);
}
