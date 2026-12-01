package com.example.demo.controllers;

import com.example.demo.dto.AgenceDTO;
import com.example.demo.entities.Agence;
import com.example.demo.mappers.AgenceMapper;
import com.example.demo.services.IAgenceService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Agences", description = "Gestion des agences")
@RestController
@RequestMapping("agences")
@RequiredArgsConstructor
public class AgenceRestController {

    private final IAgenceService agenceService;
    private final AgenceMapper agenceMapper;

    @Operation(summary = "Ajouter une agence")
    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    AgenceDTO create(@RequestBody Agence agence) {
        return agenceMapper.toDto(agenceService.add(agence));
    }

    @Operation(summary = "Récupérer une agence par son identifiant")
    @GetMapping("get/{id}")
    AgenceDTO getById(@PathVariable Long id) {
        return agenceMapper.toDto(agenceService.findById(id));
    }

    @Operation(summary = "Lister les agences")
    @GetMapping("all")
    List<AgenceDTO> getAll() {
        return agenceMapper.toDtoList(agenceService.findAll());
    }

    @Operation(summary = "Mettre à jour une agence")
    @PutMapping("update")
    AgenceDTO update(@RequestBody Agence agence) {
        return agenceMapper.toDto(agenceService.update(agence));
    }

    @Operation(summary = "Supprimer une agence par son identifiant")
    @DeleteMapping("delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteById(@PathVariable Long id) {
        agenceService.deleteById(id);
    }
}
