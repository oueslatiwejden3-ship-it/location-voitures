package com.example.demo.repositories;

import com.example.demo.entities.Equipement;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipementRepository extends JpaRepository<Equipement, Long> {
}
