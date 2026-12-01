package com.example.demo.services;

import com.example.demo.dto.NbVehiculesAgenceDTO;
import com.example.demo.dto.VehiculeRequestDTO;
import com.example.demo.dto.VehiculeResponseDTO;
import com.example.demo.dto.VehiculeResumeDTO;
import com.example.demo.entities.CategorieVehicule;
import com.example.demo.entities.StatutVehicule;
import com.example.demo.entities.Vehicule;

import java.time.LocalDate;
import java.util.List;

public interface IVehiculeService {

    VehiculeResponseDTO create(VehiculeRequestDTO dto);

    VehiculeResponseDTO findById(Long id);

    List<VehiculeResumeDTO> findAll();

    VehiculeResponseDTO update(Vehicule vehicule);

    void deleteById(Long id);

    VehiculeResponseDTO assignToAgence(Long idVehicule, Long idAgence);

    VehiculeResponseDTO unassignFromAgence(Long idVehicule);

    VehiculeResponseDTO assignToEquipement(Long idVehicule, Long idEquipement);

    VehiculeResponseDTO unassignFromEquipement(Long idVehicule, Long idEquipement);

    List<VehiculeResumeDTO> findByCategorie(CategorieVehicule categorie);

    List<VehiculeResumeDTO> findByCategorieAndTarif(CategorieVehicule categorie, double min, double max);

    List<VehiculeResumeDTO> findByMarque(String marque);

    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);

    List<VehiculeResumeDTO> findByTarif(double min, double max);

    List<VehiculeResumeDTO> findByModele(String motCle);

    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);

    boolean existsByImmatriculation(String immatriculation);

    long countByStatut(StatutVehicule statut);

    List<VehiculeResumeDTO> findTroisMoinsChers();

    List<VehiculeResumeDTO> findByAgence(Long agenceId);

    List<VehiculeResumeDTO> findSansAgence();

    List<VehiculeResumeDTO> findByVilleAgence(String ville);

    List<VehiculeResumeDTO> findByEquipement(String libelle);

    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);

    List<VehiculeResumeDTO> findReservesParClient(Long clientId);

    List<VehiculeResumeDTO> findJamaisReserves();

    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);

    List<NbVehiculesAgenceDTO> compterParAgence();
}
