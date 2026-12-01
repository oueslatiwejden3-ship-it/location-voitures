package com.example.demo.services.impl;

import com.example.demo.domaine.Client;
import com.example.demo.domaine.Contrat;
import com.example.demo.domaine.Paiement;
import com.example.demo.domaine.Reservation;
import com.example.demo.domaine.StatutReservation;
import com.example.demo.domaine.Vehicule;
import com.example.demo.repositories.ClientRepository;
import com.example.demo.repositories.PaiementRepository;
import com.example.demo.repositories.ReservationRepository;
import com.example.demo.repositories.VehiculeRepository;
import com.example.demo.services.IReservationService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservationServiceImpl implements IReservationService {
    private final ReservationRepository reservationRepository;
    private final VehiculeRepository vehiculeRepository;
    private final ClientRepository clientRepository;
    private final PaiementRepository paiementRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Reservation findById(long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Reservation introuvable : " + id));
    }

    @Override
    public Reservation add(Reservation reservation) {
        reservation.setIdReservation(null);
        verifierDates(reservation);
        if (reservation.getStatut() == null) {
            reservation.setStatut(StatutReservation.EN_ATTENTE);
        }
        reservation.setVehicule(resoudreVehicule(reservation.getVehicule()));
        reservation.setClient(resoudreClient(reservation.getClient()));

        // La cle etrangere est portee par Contrat : on relie les deux cotes avant la cascade
        Contrat contrat = reservation.getContrat();
        if (contrat != null) {
            contrat.setIdContrat(null);
            contrat.setReservation(reservation);
            // Le contrat est l'enfant : il doit etre rattache a un paiement existant (idPaiement)
            Long idPaiement = contrat.getIdPaiement();
            if (idPaiement == null) {
                throw new IllegalArgumentException("Un contrat doit etre rattache a un paiement (idPaiement)");
            }
            Paiement paiement = paiementRepository.findById(idPaiement)
                    .orElseThrow(() -> new EntityNotFoundException("Paiement introuvable : " + idPaiement));
            paiement.addContrat(contrat);
        }
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation update(Reservation reservation) {
        verifierDates(reservation);
        Reservation existante = findById(reservation.getIdReservation());
        existante.setDateDebut(reservation.getDateDebut());
        existante.setDateFin(reservation.getDateFin());
        existante.setStatut(reservation.getStatut());
        existante.setVehicule(resoudreVehicule(reservation.getVehicule()));
        existante.setClient(resoudreClient(reservation.getClient()));
        return existante;
    }

    @Override
    public void delete(long id) {
        // CascadeType.ALL : le contrat part avec la reservation. On le retire d'abord de son paiement.
        Reservation reservation = findById(id);
        Contrat contrat = reservation.getContrat();
        if (contrat != null && contrat.getPaiement() != null) {
            contrat.getPaiement().removeContrat(contrat);
        }
        reservationRepository.delete(reservation);
    }

    private void verifierDates(Reservation reservation) {
        if (reservation.getDateDebut() != null && reservation.getDateFin() != null
                && reservation.getDateFin().isBefore(reservation.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin doit etre apres la date de debut");
        }
    }

    private Vehicule resoudreVehicule(Vehicule vehicule) {
        if (vehicule == null || vehicule.getIdVehicule() == null) {
            return null;
        }
        return vehiculeRepository.findById(vehicule.getIdVehicule())
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable : " + vehicule.getIdVehicule()));
    }

    private Client resoudreClient(Client client) {
        if (client == null || client.getIdClient() == null) {
            return null;
        }
        return clientRepository.findById(client.getIdClient())
                .orElseThrow(() -> new EntityNotFoundException("Client introuvable : " + client.getIdClient()));
    }
}
