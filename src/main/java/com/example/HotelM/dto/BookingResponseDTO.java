package com.example.HotelM.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class BookingResponseDTO {
    private int id;
    private CustomerInfo customer;
    private RoomInfo room;
    private RoomboyInfo roomboy;
    private LocalDate checkInDate;
    private LocalTime checkInTime;
    private LocalDate checkOutDate;
    private LocalTime checkOutTime;
    private String specialRequest;
    private double totalAmount;
    private String status;

    public static class CustomerInfo {
        private int id;
        private String fname;
        private String email;
        private String phone;

        public CustomerInfo(int id, String fname, String email, String phone ) {
            this.id = id;
            this.fname = fname;
            this.email = email;
            this.phone = phone;
        }

        public int getId() { return id; }
        public String getFname() { return fname; }
        public String getEmail() { return email; }
        public String getPhone() { return phone; }
    }

    public static class RoomInfo {
        private int id;
        private String roomNumber;
        private double price;

        public RoomInfo(int id, String roomNumber, double price) {
            this.id = id;
            this.roomNumber = roomNumber;
            this.price = price;
        }

        public int getId() { return id; }
        public String getRoomNumber() { return roomNumber; }
        public double getPrice() { return price; }
    }

    public static class RoomboyInfo {
        private int id;
        private String username;

        public RoomboyInfo(int id, String username) {
            this.id = id;
            this.username = username;
        }

        public int getId() { return id; }
        public String getUsername() { return username; }
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public CustomerInfo getCustomer() { return customer; }
    public void setCustomer(CustomerInfo customer) { this.customer = customer; }

    public RoomInfo getRoom() { return room; }
    public void setRoom(RoomInfo room) { this.room = room; }

    public RoomboyInfo getRoomboy() { return roomboy; }
    public void setRoomboy(RoomboyInfo roomboy) { this.roomboy = roomboy; }

    public LocalDate getCheckInDate() { return checkInDate; }
    public void setCheckInDate(LocalDate checkInDate) { this.checkInDate = checkInDate; }

    public LocalTime getCheckInTime() { return checkInTime; }
    public void setCheckInTime(LocalTime checkInTime) { this.checkInTime = checkInTime; }

    public LocalDate getCheckOutDate() { return checkOutDate; }
    public void setCheckOutDate(LocalDate checkOutDate) { this.checkOutDate = checkOutDate; }

    public LocalTime getCheckOutTime() { return checkOutTime; }
    public void setCheckOutTime(LocalTime checkOutTime) { this.checkOutTime = checkOutTime; }

    public String getSpecialRequest() { return specialRequest; }
    public void setSpecialRequest(String specialRequest) { this.specialRequest = specialRequest; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
