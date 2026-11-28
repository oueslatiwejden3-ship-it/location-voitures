package com.example.demo.mappers;

import com.example.demo.dto.ContratDTO;
import com.example.demo.entities.Contrat;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ContratMapper {

    @Mapping(target = "idReservation", source = "reservation.idReservation")
    ContratDTO toDto(Contrat contrat);

    List<ContratDTO> toDtoList(List<Contrat> list);
}
