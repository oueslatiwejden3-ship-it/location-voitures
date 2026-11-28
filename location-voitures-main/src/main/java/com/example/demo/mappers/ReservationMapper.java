package com.example.demo.mappers;

import com.example.demo.dto.ReservationDTO;
import com.example.demo.entities.Reservation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    @Mapping(target = "idVehicule", source = "vehicule.idVehicule")
    @Mapping(target = "idClient", source = "client.idClient")
    @Mapping(target = "idContrat", source = "contrat.idContrat")
    ReservationDTO toDto(Reservation reservation);

    List<ReservationDTO> toDtoList(List<Reservation> list);
}
