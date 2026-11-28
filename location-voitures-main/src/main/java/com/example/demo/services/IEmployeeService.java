package com.example.demo.services;

import com.example.demo.entities.Employee;

import java.util.List;

public interface IEmployeeService {

    Employee add(Employee employee);

    Employee findById(Long id);

    List<Employee> findAll();

    Employee update(Employee employee);

    void deleteById(Long id);

}
