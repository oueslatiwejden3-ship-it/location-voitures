package com.example.demo.controllers;

import com.example.demo.domaine.Agence;
import com.example.demo.services.IAgenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("agences")
@RequiredArgsConstructor
public class AgenceRestController {
    private final IAgenceService agenceService;

    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    Agence create(@RequestBody Agence agence) {
        return agenceService.add(agence);
    }

    @GetMapping("all")
    List<Agence> getAll() {
        return agenceService.findAll();
    }

    @GetMapping("get/{id}")
    Agence getById(@PathVariable long id) {
        return agenceService.findById(id);
    }

    @PutMapping("update")
    Agence update(@RequestBody Agence agence) {
        return agenceService.update(agence);
    }

    @DeleteMapping("delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable long id) {
        agenceService.delete(id);
    }
}
