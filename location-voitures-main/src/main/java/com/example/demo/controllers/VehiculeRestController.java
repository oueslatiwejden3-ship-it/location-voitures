package com.example.demo.controllers;

import com.example.demo.domaine.Vehicule;
import com.example.demo.services.IVehiculeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Véhicules", description = "Gestion des véhicules")
@RestController
@RequestMapping("vehicules")
@RequiredArgsConstructor
public class VehiculeRestController {
    private final IVehiculeService vehiculeService;

    @Operation(summary = "Ajouter un véhicule")
    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    Vehicule create(@RequestBody Vehicule vehicule) {
        return vehiculeService.add(vehicule);
    }

    @Operation(summary = "Lister tous les véhicules")
    @GetMapping("all")
    List<Vehicule> getAll() {
        return vehiculeService.findAll();
    }

    @Operation(summary = "Récupérer un véhicule par son id")
    @GetMapping("get/{id}")
    Vehicule getById(@PathVariable Long id) {
        return vehiculeService.getById(id);
    }

    @Operation(summary = "Modifier un véhicule")
    @PutMapping("update")
    Vehicule update(@RequestBody Vehicule vehicule) {
        return vehiculeService.update(vehicule);
    }

    @Operation(summary = "Affecter une agence à un véhicule")
    @PutMapping("affecter-agence/{idVehicule}/{idAgence}")
    Vehicule assignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.assignToAgence(idVehicule, idAgence);
    }

    @Operation(summary = "Désaffecter l'agence d'un véhicule")
    @PutMapping("desaffecter-agence/{idVehicule}/{idAgence}")
    Vehicule removeFromAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.removeFromAgence(idVehicule, idAgence);
    }

    @Operation(summary = "Affecter un équipement à un véhicule")
    @PutMapping("affecter-equipement/{idVehicule}/{idEquipement}")
    Vehicule assignToEquipements(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.assignToEquipements(idVehicule, idEquipement);
    }

    @Operation(summary = "Désaffecter un équipement d'un véhicule")
    @PutMapping("desaffecter-equipement/{idVehicule}/{idEquipement}")
    Vehicule removeFromEquipements(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.removeFromEquipements(idVehicule, idEquipement);
    }

    @Operation(summary = "Supprimer un véhicule")
    @DeleteMapping("delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable Long id) {
        vehiculeService.deleteById(id);
    }
}
