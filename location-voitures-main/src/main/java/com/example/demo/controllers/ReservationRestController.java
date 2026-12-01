package com.example.demo.controllers;

import com.example.demo.domaine.Reservation;
import com.example.demo.services.IReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("reservations")
@RequiredArgsConstructor
public class ReservationRestController {
    private final IReservationService reservationService;

    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    Reservation create(@RequestBody Reservation reservation) {
        return reservationService.add(reservation);
    }

    @GetMapping("all")
    List<Reservation> getAll() {
        return reservationService.findAll();
    }

    @GetMapping("get/{id}")
    Reservation getById(@PathVariable long id) {
        return reservationService.findById(id);
    }

    @PutMapping("update")
    Reservation update(@RequestBody Reservation reservation) {
        return reservationService.update(reservation);
    }

    @DeleteMapping("delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable long id) {
        reservationService.delete(id);
    }
}
