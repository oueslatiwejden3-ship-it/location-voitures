package com.example.demo.controllers;

import com.example.demo.dto.VehiculeDTO;
import com.example.demo.entities.Vehicule;
import com.example.demo.mappers.VehiculeMapper;
import com.example.demo.services.IVehiculeService;
import com.example.demo.entities.CategorieVehicule;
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
    private final VehiculeMapper vehiculeMapper;

    @Operation(summary = "Ajouter un véhicule")
    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    VehiculeDTO create(@RequestBody Vehicule vehicule) {
        return vehiculeMapper.toDto(vehiculeService.add(vehicule));
    }

    @Operation(summary = "Récupérer un véhicule par son identifiant")
    @GetMapping("get/{id}")
    VehiculeDTO getById(@PathVariable Long id) {
        return vehiculeMapper.toDto(vehiculeService.findById(id));
    }

    @Operation(summary = "Lister les véhicules")
    @GetMapping("all")
    List<VehiculeDTO> getAll() {
        return vehiculeMapper.toDtoList(vehiculeService.findAll());
    }

    @Operation(summary = "Mettre à jour un véhicule")
    @PutMapping("update")
    VehiculeDTO update(@RequestBody Vehicule vehicule) {
        return vehiculeMapper.toDto(vehiculeService.update(vehicule));
    }

    @Operation(summary = "Supprimer un véhicule par son identifiant")
    @DeleteMapping("delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteById(@PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    @Operation(summary = "Lister les véhicules par catégorie")
    @GetMapping("listbycategorie/{categorie}")
    List<VehiculeDTO> getByCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeMapper.toDtoList(vehiculeService.findByCategorie(categorie));
    }

    @Operation(summary = "Lister les véhicules par catégorie et tarif journalier entre min et max")
    @GetMapping("listbycategorie-tarif/{categorie}")
    List<VehiculeDTO> getByCategorieAndTarif(@PathVariable CategorieVehicule categorie,
                                             @RequestParam double min,
                                             @RequestParam double max) {
        return vehiculeMapper.toDtoList(vehiculeService.findByCategorieAndTarif(categorie, min, max));
    }

    @Operation(summary = "Affecter un véhicule à une agence")
    @PutMapping("{idVehicule}/agence/{idAgence}")
    VehiculeDTO assignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeMapper.toDto(vehiculeService.assignToAgence(idVehicule, idAgence));
    }

    @Operation(summary = "Retirer un véhicule de son agence")
    @PutMapping("{idVehicule}/unassign-agence")
    VehiculeDTO unassignFromAgence(@PathVariable Long idVehicule) {
        return vehiculeMapper.toDto(vehiculeService.unassignFromAgence(idVehicule));
    }

    @Operation(summary = "Affecter un équipement à un véhicule")
    @PutMapping("{idVehicule}/equipements/{idEquipement}")
    VehiculeDTO assignToEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeMapper.toDto(vehiculeService.assignToEquipement(idVehicule, idEquipement));
    }

    @Operation(summary = "Retirer un équipement d'un véhicule")
    @PutMapping("{idVehicule}/unassign-equipements/{idEquipement}")
    VehiculeDTO unassignFromEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeMapper.toDto(vehiculeService.unassignFromEquipement(idVehicule, idEquipement));
    }

    @Operation(summary = "Ajouter un véhicule et l'affecter à une agence")
    @PostMapping("add/{idAgence}")
    @ResponseStatus(HttpStatus.CREATED)
    VehiculeDTO addAndAssignToAgence(@RequestBody Vehicule vehicule, @PathVariable Long idAgence) {
        return vehiculeMapper.toDto(vehiculeService.addAndAssignToAgence(vehicule, idAgence));
    }
}
