package com.example.demo.services.impl;

import com.example.demo.domaine.Maintenance;
import com.example.demo.domaine.Vehicule;
import com.example.demo.repositories.MaintenanceRepository;
import com.example.demo.repositories.VehiculeRepository;
import com.example.demo.services.IMaintenanceService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MaintenanceServiceImpl implements IMaintenanceService {
    private final MaintenanceRepository maintenanceRepository;
    private final VehiculeRepository vehiculeRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Maintenance> findAll() {
        return maintenanceRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Maintenance findById(long id) {
        return maintenanceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Maintenance introuvable : " + id));
    }

    @Override
    public Maintenance add(Maintenance maintenance) {
        maintenance.setIdMaintenance(null);
        verifierDates(maintenance);
        maintenance.setVehicule(resoudreVehicule(maintenance.getVehicule()));
        return maintenanceRepository.save(maintenance);
    }

    @Override
    public Maintenance update(Maintenance maintenance) {
        verifierDates(maintenance);
        Maintenance existante = findById(maintenance.getIdMaintenance());
        existante.setDateDebut(maintenance.getDateDebut());
        existante.setDateFin(maintenance.getDateFin());
        existante.setDescription(maintenance.getDescription());
        existante.setVehicule(resoudreVehicule(maintenance.getVehicule()));
        return existante;
    }

    @Override
    public void delete(long id) {
        maintenanceRepository.delete(findById(id));
    }

    private void verifierDates(Maintenance maintenance) {
        if (maintenance.getDateDebut() != null && maintenance.getDateFin() != null
                && maintenance.getDateFin().isBefore(maintenance.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin doit etre apres la date de debut");
        }
    }

    private Vehicule resoudreVehicule(Vehicule vehicule) {
        if (vehicule == null || vehicule.getIdVehicule() == null) {
            return null;
        }
        return vehiculeRepository.findById(vehicule.getIdVehicule())
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable : " + vehicule.getIdVehicule()));
    }
}
