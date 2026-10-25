package com.example.demo.services.impl;

import com.example.demo.domaine.Client;
import com.example.demo.repositories.ClientRepository;
import com.example.demo.services.IClientService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ClientServiceImpl implements IClientService {
    private final ClientRepository clientRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Client findById(long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Client introuvable : " + id));
    }

    @Override
    public Client add(Client client) {
        client.setIdClient(null);
        if (client.getDateInscription() == null) {
            client.setDateInscription(LocalDate.now());
        }
        return clientRepository.save(client);
    }

    @Override
    public Client update(Client client) {
        Client existant = findById(client.getIdClient());
        existant.setNom(client.getNom());
        existant.setPrenom(client.getPrenom());
        existant.setEmail(client.getEmail());
        existant.setTelephone(client.getTelephone());
        existant.setNumPermis(client.getNumPermis());
        return existant;
    }

    @Override
    public void delete(long id) {
        Client client = findById(id);
        // L'historique des reservations est conserve
        client.getReservations().forEach(r -> r.setClient(null));
        clientRepository.delete(client);
    }
}
