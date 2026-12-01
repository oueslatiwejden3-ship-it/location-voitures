package com.example.demo.services;

import com.example.demo.domaine.Reservation;

import java.util.List;

public interface IReservationService {
    List<Reservation> findAll();
    Reservation findById(long id);
    Reservation add(Reservation reservation);
    Reservation update(Reservation reservation);
    void delete(long id);
}
