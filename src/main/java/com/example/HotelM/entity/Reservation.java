package com.example.HotelM.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;

    private LocalDate reservedFromDate;
    private LocalTime reservedFromTime;
    private LocalDate reservedUntilDate;
    private LocalTime reservedUntilTime;


    private String status;

    private LocalDate createdAt;

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public Room getRoom() { return room; }
    public void setRoom(Room room) { this.room = room; }

    public LocalDate getReservedFromDate() { return reservedFromDate; }
    public void setReservedFromDate(LocalDate reservedFromDate) { this.reservedFromDate = reservedFromDate; }

    public LocalTime getReservedFromTime() { return reservedFromTime; }
    public void setReservedFromTime(LocalTime reservedFromTime) { this.reservedFromTime = reservedFromTime; }

    public LocalDate getReservedUntilDate() { return reservedUntilDate; }
    public void setReservedUntilDate(LocalDate reservedUntilDate) { this.reservedUntilDate = reservedUntilDate; }


    public LocalTime getReservedUntilTime() { return reservedUntilTime; }
    public void setReservedUntilTime(LocalTime reservedUntilTime) { this.reservedUntilTime = reservedUntilTime; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDate createdAt) { this.createdAt = createdAt; }
}
