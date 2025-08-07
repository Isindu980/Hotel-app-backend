package com.example.HotelM.repository;

import com.example.HotelM.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Integer> {
    List<Reservation> findByStatusAndReservedUntilDateBeforeAndReservedUntilTimeBefore(String status, LocalDate reservedUntilDate, LocalTime reservedUntilTime);
    List<Reservation> findByStatus(String status);
}
