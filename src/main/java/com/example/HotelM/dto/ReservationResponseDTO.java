package com.example.HotelM.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class ReservationResponseDTO {
    private int id;
    private int customerId;
    private int roomId;
    private LocalDate reservedFromDate;
    private LocalTime reservedFromTime;
    private LocalDate reservedUntilDate;
    private LocalTime reservedUntilTime;
    private String status;
    private LocalDate createdAt;
    private String customerFirstName;
    private String roomNumber;
    private double totalAmount;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public LocalDate getReservedFromDate() {
        return reservedFromDate;
    }

    public void setReservedFromDate(LocalDate reservedFromDate) {
        this.reservedFromDate = reservedFromDate;
    }

    public LocalTime getReservedFromTime() {
        return reservedFromTime;
    }

    public void setReservedFromTime(LocalTime reservedFromTime) {
        this.reservedFromTime = reservedFromTime;
    }

    public LocalDate getReservedUntilDate() {
        return reservedUntilDate;
    }

    public void setReservedUntilDate(LocalDate reservedUntilDate) {
        this.reservedUntilDate = reservedUntilDate;
    }

    public LocalTime getReservedUntilTime() {
        return reservedUntilTime;
    }

    public void setReservedUntilTime(LocalTime reservedUntilTime) {
        this.reservedUntilTime = reservedUntilTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public String getCustomerFirstName() {
        return customerFirstName;
    }

    public void setCustomerFirstName(String customerFirstName) {
        this.customerFirstName = customerFirstName;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
