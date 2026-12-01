package com.example.demo.controllers;

import com.example.demo.dto.ContratDTO;
import com.example.demo.entities.Contrat;
import com.example.demo.mappers.ContratMapper;
import com.example.demo.services.IContratService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Contrats", description = "Gestion des contrats")
@RestController
@RequestMapping("contrats")
@RequiredArgsConstructor
public class ContratRestController {

    private final IContratService contratService;
    private final ContratMapper contratMapper;

    @Operation(summary = "Ajouter un contrat")
    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    ContratDTO create(@RequestBody Contrat contrat) {
        return contratMapper.toDto(contratService.add(contrat));
    }

    @Operation(summary = "Récupérer un contrat par son identifiant")
    @GetMapping("get/{id}")
    ContratDTO getById(@PathVariable Long id) {
        return contratMapper.toDto(contratService.findById(id));
    }

    @Operation(summary = "Lister les contrats")
    @GetMapping("all")
    List<ContratDTO> getAll() {
        return contratMapper.toDtoList(contratService.findAll());
    }

    @Operation(summary = "Mettre à jour un contrat")
    @PutMapping("update")
    ContratDTO update(@RequestBody Contrat contrat) {
        return contratMapper.toDto(contratService.update(contrat));
    }

    @Operation(summary = "Supprimer un contrat par son identifiant")
    @DeleteMapping("delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteById(@PathVariable Long id) {
        contratService.deleteById(id);
    }
}
