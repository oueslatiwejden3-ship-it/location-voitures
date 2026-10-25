package com.example.demo.controllers;

import com.example.demo.domaine.Contrat;
import com.example.demo.services.IContratService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("contrats")
@RequiredArgsConstructor
public class ContratRestController {
    private final IContratService contratService;

    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    Contrat create(@RequestBody Contrat contrat) {
        return contratService.add(contrat);
    }

    @GetMapping("all")
    List<Contrat> getAll() {
        return contratService.findAll();
    }

    @GetMapping("get/{id}")
    Contrat getById(@PathVariable long id) {
        return contratService.findById(id);
    }

    @PutMapping("update")
    Contrat update(@RequestBody Contrat contrat) {
        return contratService.update(contrat);
    }

    @DeleteMapping("delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable long id) {
        contratService.delete(id);
    }
}
