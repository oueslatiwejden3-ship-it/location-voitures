package com.example.demo.services;

import com.example.demo.entities.Client;

import java.util.List;

public interface IClientService {

    Client add(Client client);

    Client findById(Long id);

    List<Client> findAll();

    Client update(Client client);

    void deleteById(Long id);

}
