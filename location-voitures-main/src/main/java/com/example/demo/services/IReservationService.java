package com.example.demo.services;

import com.example.demo.entities.Reservation;
import java.time.LocalDate;
import java.util.List;

public interface IReservationService {

    Reservation add(Reservation reservation);

    Reservation findById(Long id);

    List<Reservation> findAll();

    Reservation update(Reservation reservation);

    void deleteById(Long id);

    List<Reservation> findReservationsByDate(LocalDate date);
}
