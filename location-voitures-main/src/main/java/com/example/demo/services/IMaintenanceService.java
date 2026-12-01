package com.example.demo.services;

import com.example.demo.domaine.Maintenance;

import java.util.List;

public interface IMaintenanceService {
    List<Maintenance> findAll();
    Maintenance findById(long id);
    Maintenance add(Maintenance maintenance);
    Maintenance update(Maintenance maintenance);
    void delete(long id);
}
