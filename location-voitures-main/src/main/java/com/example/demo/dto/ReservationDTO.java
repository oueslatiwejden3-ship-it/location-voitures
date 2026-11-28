package com.example.demo.dto;

import com.example.demo.entities.StatutReservation;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReservationDTO {
    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;
    private Long idVehicule;
    private Long idClient;
    private Long idContrat;
}
