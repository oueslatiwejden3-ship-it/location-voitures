package com.example.demo.controllers;

import com.example.demo.domaine.Client;
import com.example.demo.services.IClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("clients")
@RequiredArgsConstructor
public class ClientRestController {
    private final IClientService clientService;

    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    Client create(@RequestBody Client client) {
        return clientService.add(client);
    }

    @GetMapping("all")
    List<Client> getAll() {
        return clientService.findAll();
    }

    @GetMapping("get/{id}")
    Client getById(@PathVariable long id) {
        return clientService.findById(id);
    }

    @PutMapping("update")
    Client update(@RequestBody Client client) {
        return clientService.update(client);
    }

    @DeleteMapping("delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable long id) {
        clientService.delete(id);
    }
}
