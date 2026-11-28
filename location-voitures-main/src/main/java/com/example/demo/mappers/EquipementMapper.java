package com.example.demo.mappers;

import com.example.demo.dto.EquipementDTO;
import com.example.demo.entities.Equipement;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EquipementMapper {

    
    EquipementDTO toDto(Equipement equipement);

    List<EquipementDTO> toDtoList(List<Equipement> list);
}
