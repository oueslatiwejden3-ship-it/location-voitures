package com.example.demo.controllers;

import com.example.demo.dto.EmployeeDTO;
import com.example.demo.entities.Employee;
import com.example.demo.mappers.EmployeeMapper;
import com.example.demo.services.IEmployeeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Employés", description = "Gestion des employés")
@RestController
@RequestMapping("employees")
@RequiredArgsConstructor
public class EmployeeRestController {

    private final IEmployeeService employeeService;
    private final EmployeeMapper employeeMapper;

    @Operation(summary = "Ajouter un employé")
    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    EmployeeDTO create(@RequestBody Employee employee) {
        return employeeMapper.toDto(employeeService.add(employee));
    }

    @Operation(summary = "Récupérer un employé par son identifiant")
    @GetMapping("get/{id}")
    EmployeeDTO getById(@PathVariable Long id) {
        return employeeMapper.toDto(employeeService.findById(id));
    }

    @Operation(summary = "Lister les employés")
    @GetMapping("all")
    List<EmployeeDTO> getAll() {
        return employeeMapper.toDtoList(employeeService.findAll());
    }

    @Operation(summary = "Mettre à jour un employé")
    @PutMapping("update")
    EmployeeDTO update(@RequestBody Employee employee) {
        return employeeMapper.toDto(employeeService.update(employee));
    }

    @Operation(summary = "Supprimer un employé par son identifiant")
    @DeleteMapping("delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteById(@PathVariable Long id) {
        employeeService.deleteById(id);
    }
}
