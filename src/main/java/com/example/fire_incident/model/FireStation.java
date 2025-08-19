package com.example.fire_incident.model;

import jakarta.persistence.*;

@Entity
public class FireStation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "id")
    private Long fireId;  // Hapa tume badilisha kutoka "id" kwenda "fireId"

    private String name;
    private String username;
    private String password;
    private String location;
    private String phone;

    // Constructors
    public FireStation() {}

    public FireStation(String name, String username, String password, String location, String phone) {
        this.name = name;
        this.username = username;
        this.password = password;
        this.location = location;
        this.phone = phone;
    }

    // Getters and Setters
    public Long getFireId() {
        return fireId;
    }

    public void setFireId(Long fireId) {
        this.fireId = fireId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
