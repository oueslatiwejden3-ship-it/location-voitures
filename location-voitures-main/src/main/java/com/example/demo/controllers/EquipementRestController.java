package com.example.demo.controllers;

import com.example.demo.domaine.Equipement;
import com.example.demo.services.IEquipementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("equipements")
@RequiredArgsConstructor
public class EquipementRestController {
    private final IEquipementService equipementService;

    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    Equipement create(@RequestBody Equipement equipement) {
        return equipementService.add(equipement);
    }

    @GetMapping("all")
    List<Equipement> getAll() {
        return equipementService.findAll();
    }

    @GetMapping("get/{id}")
    Equipement getById(@PathVariable long id) {
        return equipementService.findById(id);
    }

    @PutMapping("update")
    Equipement update(@RequestBody Equipement equipement) {
        return equipementService.update(equipement);
    }

    @DeleteMapping("delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable long id) {
        equipementService.delete(id);
    }
}
