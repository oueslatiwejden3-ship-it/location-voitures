package com.example.demo.mappers;

import com.example.demo.dto.AgenceDTO;
import com.example.demo.entities.Agence;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AgenceMapper {

    
    AgenceDTO toDto(Agence agence);

    List<AgenceDTO> toDtoList(List<Agence> list);
}
