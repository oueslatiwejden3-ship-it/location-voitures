package com.example.demo.mappers;

import com.example.demo.dto.ClientDTO;
import com.example.demo.entities.Client;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    
    ClientDTO toDto(Client client);

    List<ClientDTO> toDtoList(List<Client> list);
}
