package com.example.demo.controllers;

import com.example.demo.dto.ClientDTO;
import com.example.demo.entities.Client;
import com.example.demo.mappers.ClientMapper;
import com.example.demo.services.IClientService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Clients", description = "Gestion des clients")
@RestController
@RequestMapping("clients")
@RequiredArgsConstructor
public class ClientRestController {

    private final IClientService clientService;
    private final ClientMapper clientMapper;

    @Operation(summary = "Ajouter un client")
    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    ClientDTO create(@RequestBody Client client) {
        return clientMapper.toDto(clientService.add(client));
    }

    @Operation(summary = "Récupérer un client par son identifiant")
    @GetMapping("get/{id}")
    ClientDTO getById(@PathVariable Long id) {
        return clientMapper.toDto(clientService.findById(id));
    }

    @Operation(summary = "Lister les clients")
    @GetMapping("all")
    List<ClientDTO> getAll() {
        return clientMapper.toDtoList(clientService.findAll());
    }

    @Operation(summary = "Mettre à jour un client")
    @PutMapping("update")
    ClientDTO update(@RequestBody Client client) {
        return clientMapper.toDto(clientService.update(client));
    }

    @Operation(summary = "Supprimer un client par son identifiant")
    @DeleteMapping("delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteById(@PathVariable Long id) {
        clientService.deleteById(id);
    }
}
