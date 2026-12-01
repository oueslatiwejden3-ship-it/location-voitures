package com.example.demo.controllers;

import com.example.demo.domaine.Paiement;
import com.example.demo.services.IPaiementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("paiements")
@RequiredArgsConstructor
public class PaiementRestController {
    private final IPaiementService paiementService;

    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    Paiement create(@RequestBody Paiement paiement) {
        return paiementService.add(paiement);
    }

    @GetMapping("all")
    List<Paiement> getAll() {
        return paiementService.findAll();
    }

    @GetMapping("get/{id}")
    Paiement getById(@PathVariable long id) {
        return paiementService.findById(id);
    }

    @PutMapping("update")
    Paiement update(@RequestBody Paiement paiement) {
        return paiementService.update(paiement);
    }

    @DeleteMapping("delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable long id) {
        paiementService.delete(id);
    }
}
