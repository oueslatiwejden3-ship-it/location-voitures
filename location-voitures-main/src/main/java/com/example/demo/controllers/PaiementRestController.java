package com.example.demo.controllers;

import com.example.demo.dto.PaiementDTO;
import com.example.demo.entities.Paiement;
import com.example.demo.mappers.PaiementMapper;
import com.example.demo.services.IPaiementService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Paiements", description = "Gestion des paiements")
@RestController
@RequestMapping("paiements")
@RequiredArgsConstructor
public class PaiementRestController {

    private final IPaiementService paiementService;
    private final PaiementMapper paiementMapper;

    @Operation(summary = "Ajouter un paiement")
    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    PaiementDTO create(@RequestBody Paiement paiement) {
        return paiementMapper.toDto(paiementService.add(paiement));
    }

    @Operation(summary = "Récupérer un paiement par son identifiant")
    @GetMapping("get/{id}")
    PaiementDTO getById(@PathVariable Long id) {
        return paiementMapper.toDto(paiementService.findById(id));
    }

    @Operation(summary = "Lister les paiements")
    @GetMapping("all")
    List<PaiementDTO> getAll() {
        return paiementMapper.toDtoList(paiementService.findAll());
    }

    @Operation(summary = "Mettre à jour un paiement")
    @PutMapping("update")
    PaiementDTO update(@RequestBody Paiement paiement) {
        return paiementMapper.toDto(paiementService.update(paiement));
    }

    @Operation(summary = "Supprimer un paiement par son identifiant")
    @DeleteMapping("delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteById(@PathVariable Long id) {
        paiementService.deleteById(id);
    }
}
