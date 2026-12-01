package com.example.demo.repositories;

import com.example.demo.entities.Contrat;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ContratRepository extends JpaRepository<Contrat, Long> {
}
