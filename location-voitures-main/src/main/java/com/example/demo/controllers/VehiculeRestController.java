package com.example.demo.controllers;

import com.example.demo.dto.NbVehiculesAgenceDTO;
import com.example.demo.dto.VehiculeRequestDTO;
import com.example.demo.dto.VehiculeResponseDTO;
import com.example.demo.dto.VehiculeResumeDTO;
import com.example.demo.entities.CategorieVehicule;
import com.example.demo.entities.StatutVehicule;
import com.example.demo.entities.Vehicule;
import com.example.demo.services.IVehiculeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "Véhicules", description = "Gestion des véhicules")
@RestController
@RequestMapping("api/vehicules")
@RequiredArgsConstructor
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;

    @Operation(summary = "Ajouter un véhicule")
    @PostMapping
    ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.create(dto));
    }

    @Operation(summary = "Récupérer un véhicule par son identifiant")
    @GetMapping("{id}")
    VehiculeResponseDTO getById(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @Operation(summary = "Lister les véhicules")
    @GetMapping
    List<VehiculeResumeDTO> getAll() {
        return vehiculeService.findAll();
    }

    @Operation(summary = "Mettre à jour un véhicule")
    @PutMapping("update")
    VehiculeResponseDTO update(@RequestBody Vehicule vehicule) {
        return vehiculeService.update(vehicule);
    }

    @Operation(summary = "Supprimer un véhicule par son identifiant")
    @DeleteMapping("delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteById(@PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    @Operation(summary = "Affecter un véhicule à une agence")
    @PutMapping("{idVehicule}/agence/{idAgence}")
    VehiculeResponseDTO assignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.assignToAgence(idVehicule, idAgence);
    }

    @Operation(summary = "Retirer un véhicule de son agence")
    @PutMapping("{idVehicule}/unassign-agence")
    VehiculeResponseDTO unassignFromAgence(@PathVariable Long idVehicule) {
        return vehiculeService.unassignFromAgence(idVehicule);
    }

    @Operation(summary = "Affecter un équipement à un véhicule")
    @PutMapping("{idVehicule}/equipements/{idEquipement}")
    VehiculeResponseDTO assignToEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.assignToEquipement(idVehicule, idEquipement);
    }

    @Operation(summary = "Retirer un équipement d'un véhicule")
    @PutMapping("{idVehicule}/unassign-equipements/{idEquipement}")
    VehiculeResponseDTO unassignFromEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.unassignFromEquipement(idVehicule, idEquipement);
    }

    @Operation(summary = "Lister les véhicules par catégorie")
    @GetMapping("listbycategorie/{categorie}")
    List<VehiculeResumeDTO> getByCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.findByCategorie(categorie);
    }

    @Operation(summary = "Lister les véhicules par catégorie et tarif journalier entre min et max")
    @GetMapping("listbycategorie-tarif/{categorie}")
    List<VehiculeResumeDTO> getByCategorieAndTarif(@PathVariable CategorieVehicule categorie,
                                                   @RequestParam double min,
                                                   @RequestParam double max) {
        return vehiculeService.findByCategorieAndTarif(categorie, min, max);
    }

    @Operation(summary = "Lister les véhicules d'une marque")
    @GetMapping("recherche/marque/{marque}")
    List<VehiculeResumeDTO> getByMarque(@PathVariable String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @Operation(summary = "Lister les véhicules d'une catégorie et d'un statut")
    @GetMapping("recherche/categorie/{categorie}/statut/{statut}")
    List<VehiculeResumeDTO> getByCategorieAndStatut(@PathVariable CategorieVehicule categorie,
                                                    @PathVariable StatutVehicule statut) {
        return vehiculeService.findByCategorieAndStatut(categorie, statut);
    }

    @Operation(summary = "Lister les véhicules dont le tarif est entre min et max, triés par tarif croissant")
    @GetMapping("recherche/tarif/{min}/{max}")
    List<VehiculeResumeDTO> getByTarif(@PathVariable double min, @PathVariable double max) {
        return vehiculeService.findByTarif(min, max);
    }

    @Operation(summary = "Lister les véhicules dont le modèle contient un mot-clé")
    @GetMapping("recherche/modele/{motCle}")
    List<VehiculeResumeDTO> getByModele(@PathVariable String motCle) {
        return vehiculeService.findByModele(motCle);
    }

    @Operation(summary = "Lister les véhicules appartenant à une liste de catégories")
    @GetMapping("recherche/categories/{categories}")
    List<VehiculeResumeDTO> getByCategories(@PathVariable List<CategorieVehicule> categories) {
        return vehiculeService.findByCategories(categories);
    }

    @Operation(summary = "Vérifier si une immatriculation existe déjà")
    @GetMapping("recherche/existe/{immatriculation}")
    boolean existsByImmatriculation(@PathVariable String immatriculation) {
        return vehiculeService.existsByImmatriculation(immatriculation);
    }

    @Operation(summary = "Compter les véhicules d'un statut")
    @GetMapping("recherche/count/statut/{statut}")
    long countByStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.countByStatut(statut);
    }

    @Operation(summary = "Lister les 3 véhicules les moins chers")
    @GetMapping("recherche/top3-moins-chers")
    List<VehiculeResumeDTO> getTroisMoinsChers() {
        return vehiculeService.findTroisMoinsChers();
    }

    @Operation(summary = "Lister les véhicules d'une agence")
    @GetMapping("recherche/agence/{agenceId}")
    List<VehiculeResumeDTO> getByAgence(@PathVariable Long agenceId) {
        return vehiculeService.findByAgence(agenceId);
    }

    @Operation(summary = "Lister les véhicules sans agence")
    @GetMapping("recherche/sans-agence")
    List<VehiculeResumeDTO> getSansAgence() {
        return vehiculeService.findSansAgence();
    }

    @Operation(summary = "Lister les véhicules des agences d'une ville")
    @GetMapping("ville/{ville}")
    List<VehiculeResumeDTO> getByVilleAgence(@PathVariable String ville) {
        return vehiculeService.findByVilleAgence(ville);
    }

    @Operation(summary = "Lister les véhicules possédant un équipement donné")
    @GetMapping("equipement/{libelle}")
    List<VehiculeResumeDTO> getByEquipement(@PathVariable String libelle) {
        return vehiculeService.findByEquipement(libelle);
    }

    @Operation(summary = "Lister les véhicules possédant au moins n équipements")
    @GetMapping("equipements-min/{n}")
    List<VehiculeResumeDTO> getAvecAuMoinsNEquipements(@PathVariable long n) {
        return vehiculeService.findAvecAuMoinsNEquipements(n);
    }

    @Operation(summary = "Lister les véhicules déjà réservés par un client")
    @GetMapping("client/{clientId}")
    List<VehiculeResumeDTO> getReservesParClient(@PathVariable Long clientId) {
        return vehiculeService.findReservesParClient(clientId);
    }

    @Operation(summary = "Lister les véhicules jamais réservés")
    @GetMapping("jamais-reserves")
    List<VehiculeResumeDTO> getJamaisReserves() {
        return vehiculeService.findJamaisReserves();
    }

    @Operation(summary = "Lister les véhicules en maintenance à une date")
    @GetMapping("maintenance/{date}")
    List<VehiculeResumeDTO> getEnMaintenanceLe(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return vehiculeService.findEnMaintenanceLe(date);
    }

    @Operation(summary = "Compter les véhicules par agence")
    @GetMapping("stats/par-agence")
    List<NbVehiculesAgenceDTO> getNbVehiculesParAgence() {
        return vehiculeService.compterParAgence();
    }
}
