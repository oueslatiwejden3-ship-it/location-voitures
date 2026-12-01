package com.example.demo.controllers;

import com.example.demo.domaine.Employe;
import com.example.demo.services.IEmployeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("employes")
@RequiredArgsConstructor
public class EmployeRestController {
    private final IEmployeService employeService;

    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    Employe create(@RequestBody Employe employe) {
        return employeService.add(employe);
    }

    @GetMapping("all")
    List<Employe> getAll() {
        return employeService.findAll();
    }

    @GetMapping("get/{id}")
    Employe getById(@PathVariable long id) {
        return employeService.findById(id);
    }

    @PutMapping("update")
    Employe update(@RequestBody Employe employe) {
        return employeService.update(employe);
    }

    @DeleteMapping("delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable long id) {
        employeService.delete(id);
    }
}
