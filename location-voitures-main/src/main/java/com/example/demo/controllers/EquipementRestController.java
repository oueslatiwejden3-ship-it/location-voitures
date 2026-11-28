package com.example.demo.controllers;

import com.example.demo.dto.EquipementDTO;
import com.example.demo.entities.Equipement;
import com.example.demo.mappers.EquipementMapper;
import com.example.demo.services.IEquipementService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Équipements", description = "Gestion des équipements")
@RestController
@RequestMapping("equipements")
@RequiredArgsConstructor
public class EquipementRestController {

    private final IEquipementService equipementService;
    private final EquipementMapper equipementMapper;

    @Operation(summary = "Ajouter un équipement")
    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    EquipementDTO create(@RequestBody Equipement equipement) {
        return equipementMapper.toDto(equipementService.add(equipement));
    }

    @Operation(summary = "Récupérer un équipement par son identifiant")
    @GetMapping("get/{id}")
    EquipementDTO getById(@PathVariable Long id) {
        return equipementMapper.toDto(equipementService.findById(id));
    }

    @Operation(summary = "Lister les équipements")
    @GetMapping("all")
    List<EquipementDTO> getAll() {
        return equipementMapper.toDtoList(equipementService.findAll());
    }

    @Operation(summary = "Mettre à jour un équipement")
    @PutMapping("update")
    EquipementDTO update(@RequestBody Equipement equipement) {
        return equipementMapper.toDto(equipementService.update(equipement));
    }

    @Operation(summary = "Supprimer un équipement par son identifiant")
    @DeleteMapping("delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteById(@PathVariable Long id) {
        equipementService.deleteById(id);
    }
}
