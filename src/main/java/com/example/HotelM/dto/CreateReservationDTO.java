package com.example.HotelM.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class CreateReservationDTO {
    private int customerId;
    private int roomId;
    private LocalDate reservedFromDate;
    private LocalTime reservedFromTime;
    private LocalDate reservedUntilDate;
    private LocalTime reservedUntilTime;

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
}
