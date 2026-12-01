package com.example.demo.services;

import com.example.demo.domaine.Client;

import java.util.List;

public interface IClientService {
    List<Client> findAll();
    Client findById(long id);
    Client add(Client client);
    Client update(Client client);
    void delete(long id);
}
