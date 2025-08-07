package com.example.HotelM.dto;

import java.time.LocalDateTime;

public class PaymentDTO {
    private int bookingId;
    private double amount;

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}


