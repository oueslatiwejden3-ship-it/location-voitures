package com.example.demo.controllers;

import com.example.demo.dto.MaintenanceDTO;
import com.example.demo.entities.Maintenance;
import com.example.demo.mappers.MaintenanceMapper;
import com.example.demo.services.IMaintenanceService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Maintenances", description = "Suivi de maintenance des véhicules")
@RestController
@RequestMapping("maintenances")
@RequiredArgsConstructor
public class MaintenanceRestController {

    private final IMaintenanceService maintenanceService;
    private final MaintenanceMapper maintenanceMapper;

    @Operation(summary = "Ajouter une maintenance")
    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    MaintenanceDTO create(@RequestBody Maintenance maintenance) {
        return maintenanceMapper.toDto(maintenanceService.add(maintenance));
    }

    @Operation(summary = "Récupérer une maintenance par son identifiant")
    @GetMapping("get/{id}")
    MaintenanceDTO getById(@PathVariable Long id) {
        return maintenanceMapper.toDto(maintenanceService.findById(id));
    }

    @Operation(summary = "Lister les maintenances")
    @GetMapping("all")
    List<MaintenanceDTO> getAll() {
        return maintenanceMapper.toDtoList(maintenanceService.findAll());
    }

    @Operation(summary = "Mettre à jour une maintenance")
    @PutMapping("update")
    MaintenanceDTO update(@RequestBody Maintenance maintenance) {
        return maintenanceMapper.toDto(maintenanceService.update(maintenance));
    }

    @Operation(summary = "Supprimer une maintenance par son identifiant")
    @DeleteMapping("delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteById(@PathVariable Long id) {
        maintenanceService.deleteById(id);
    }
}
