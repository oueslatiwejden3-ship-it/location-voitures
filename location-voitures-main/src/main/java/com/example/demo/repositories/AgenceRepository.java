package com.example.demo.repositories;

import com.example.demo.entities.Agence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AgenceRepository extends JpaRepository<Agence, Long> {
}
