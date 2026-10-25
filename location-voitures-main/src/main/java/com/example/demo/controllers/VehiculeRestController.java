package com.example.demo.controllers;

import com.example.demo.domaine.Vehicule;
import com.example.demo.services.IVehiculeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("vehicules")
@RequiredArgsConstructor
public class VehiculeRestController {
    private final IVehiculeService vehiculeService;

    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    Vehicule create(@RequestBody Vehicule vehicule) {
        return vehiculeService.add(vehicule);
    }

    @GetMapping("all")
    List<Vehicule> getAll() {
        return vehiculeService.findAll();
    }

    @GetMapping("get/{id}")
    Vehicule getById(@PathVariable long id) {
        return vehiculeService.findById(id);
    }

    @PutMapping("update")
    Vehicule update(@RequestBody Vehicule vehicule) {
        return vehiculeService.update(vehicule);
    }

    @DeleteMapping("delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable long id) {
        vehiculeService.delete(id);
    }
}
