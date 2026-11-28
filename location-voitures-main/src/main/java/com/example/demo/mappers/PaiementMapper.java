package com.example.demo.mappers;

import com.example.demo.dto.PaiementDTO;
import com.example.demo.entities.Paiement;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PaiementMapper {

    @Mapping(target = "idContrat", source = "contrat.idContrat")
    PaiementDTO toDto(Paiement paiement);

    List<PaiementDTO> toDtoList(List<Paiement> list);
}
