package com.example.demo.controllers;

import com.example.demo.dto.ReservationDTO;
import com.example.demo.entities.Reservation;
import com.example.demo.mappers.ReservationMapper;
import com.example.demo.services.IReservationService;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Réservations", description = "Gestion des réservations")
@RestController
@RequestMapping("reservations")
@RequiredArgsConstructor
public class ReservationRestController {

    private final IReservationService reservationService;
    private final ReservationMapper reservationMapper;

    @Operation(summary = "Ajouter une réservation")
    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    ReservationDTO create(@RequestBody Reservation reservation) {
        return reservationMapper.toDto(reservationService.add(reservation));
    }

    @Operation(summary = "Récupérer une réservation par son identifiant")
    @GetMapping("get/{id}")
    ReservationDTO getById(@PathVariable Long id) {
        return reservationMapper.toDto(reservationService.findById(id));
    }

    @Operation(summary = "Lister les réservations")
    @GetMapping("all")
    List<ReservationDTO> getAll() {
        return reservationMapper.toDtoList(reservationService.findAll());
    }

    @Operation(summary = "Mettre à jour une réservation")
    @PutMapping("update")
    ReservationDTO update(@RequestBody Reservation reservation) {
        return reservationMapper.toDto(reservationService.update(reservation));
    }

    @Operation(summary = "Supprimer une réservation par son identifiant")
    @DeleteMapping("delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteById(@PathVariable Long id) {
        reservationService.deleteById(id);
    }

    @Operation(summary = "Lister les réservations par date")
    @GetMapping("listbydate/{date}")
    List<ReservationDTO> getByDate(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationMapper.toDtoList(reservationService.findReservationsByDate(date));
    }
}
