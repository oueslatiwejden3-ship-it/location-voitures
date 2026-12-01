package com.example.demo.dto;

import com.example.demo.domaine.Vehicule;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    VehiculeDTO toDto(Vehicule vehicule);

    Vehicule toEntity(VehiculeDTO dto);

    List<VehiculeDTO> toDtoList(List<Vehicule> vehicules);

    void updateEntityFromDto(VehiculeDTO dto, @MappingTarget Vehicule vehicule);
}