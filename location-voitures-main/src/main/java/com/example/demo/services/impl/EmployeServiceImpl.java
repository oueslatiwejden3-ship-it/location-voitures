package com.example.demo.services.impl;

import com.example.demo.domaine.Agence;
import com.example.demo.domaine.Employe;
import com.example.demo.repositories.AgenceRepository;
import com.example.demo.repositories.EmployeRepository;
import com.example.demo.services.IEmployeService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeServiceImpl implements IEmployeService {
    private final EmployeRepository employeRepository;
    private final AgenceRepository agenceRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Employe> findAll() {
        return employeRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Employe findById(long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Employe introuvable : " + id));
    }

    @Override
    public Employe add(Employe employe) {
        employe.setIdEmploye(null);
        employe.setAgence(resoudreAgence(employe.getAgence()));
        return employeRepository.save(employe);
    }

    @Override
    public Employe update(Employe employe) {
        Employe existant = findById(employe.getIdEmploye());
        existant.setNom(employe.getNom());
        existant.setPrenom(employe.getPrenom());
        existant.setRole(employe.getRole());
        existant.setAgence(resoudreAgence(employe.getAgence()));
        return existant;
    }

    @Override
    public void delete(long id) {
        employeRepository.delete(findById(id));
    }

    private Agence resoudreAgence(Agence agence) {
        if (agence == null || agence.getIdAgence() == null) {
            return null;
        }
        return agenceRepository.findById(agence.getIdAgence())
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable : " + agence.getIdAgence()));
    }
}
