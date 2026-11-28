package com.example.demo.repositories;

import com.example.demo.entities.Reservation;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByClientEmail(String email);

    @Query("""
            SELECT res FROM Reservation res
            WHERE :d < current_date
            """)
    List<Reservation> findReservationsByDate(@Param("d") LocalDate date);
}
