package com.example.demo.services;

import com.example.demo.entities.Maintenance;

import java.util.List;

public interface IMaintenanceService {

    Maintenance add(Maintenance maintenance);

    Maintenance findById(Long id);

    List<Maintenance> findAll();

    Maintenance update(Maintenance maintenance);

    void deleteById(Long id);

}
