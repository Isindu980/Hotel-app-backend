package com.example.HotelM.repository;

import com.example.HotelM.entity.Booking;
import com.example.HotelM.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Integer> {
    List<Booking> findByCustomer(Customer customer);

}
