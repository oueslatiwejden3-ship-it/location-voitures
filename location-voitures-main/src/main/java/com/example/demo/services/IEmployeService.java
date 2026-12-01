package com.example.demo.services;

import com.example.demo.domaine.Employe;

import java.util.List;

public interface IEmployeService {
    List<Employe> findAll();
    Employe findById(long id);
    Employe add(Employe employe);
    Employe update(Employe employe);
    void delete(long id);
}
