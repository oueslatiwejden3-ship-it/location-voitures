package com.example.demo.repositories;

import com.example.demo.entities.Vehicule;
import com.example.demo.entities.CategorieVehicule;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    List<Vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, double min, double max);
}
