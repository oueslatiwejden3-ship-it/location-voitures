package com.example.demo.controllers;

import com.example.demo.domaine.Maintenance;
import com.example.demo.services.IMaintenanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("maintenances")
@RequiredArgsConstructor
public class MaintenanceRestController {
    private final IMaintenanceService maintenanceService;

    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    Maintenance create(@RequestBody Maintenance maintenance) {
        return maintenanceService.add(maintenance);
    }

    @GetMapping("all")
    List<Maintenance> getAll() {
        return maintenanceService.findAll();
    }

    @GetMapping("get/{id}")
    Maintenance getById(@PathVariable long id) {
        return maintenanceService.findById(id);
    }

    @PutMapping("update")
    Maintenance update(@RequestBody Maintenance maintenance) {
        return maintenanceService.update(maintenance);
    }

    @DeleteMapping("delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable long id) {
        maintenanceService.delete(id);
    }
}
