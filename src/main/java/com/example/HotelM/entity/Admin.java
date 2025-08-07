package com.example.HotelM.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "adminlogin")
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int aid;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    public int getAid() { return aid; }
    public void setAid(int aid) { this.aid = aid; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
