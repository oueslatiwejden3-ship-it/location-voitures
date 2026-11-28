package com.example.demo.mappers;

import com.example.demo.dto.EmployeeDTO;
import com.example.demo.entities.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    @Mapping(target = "idAgence", source = "agence.idAgence")
    EmployeeDTO toDto(Employee employee);

    List<EmployeeDTO> toDtoList(List<Employee> list);
}
