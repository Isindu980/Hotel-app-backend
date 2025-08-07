package com.example.HotelM.repository;

import com.example.HotelM.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {
    List<Payment> findByBookingId(int bookingId);
}
