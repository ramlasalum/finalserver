//package com.example.fire_incident.model;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "stations")
//public class Station {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String name;
//
//    @Column(unique = true)
//    private String username;
//
//    private String password;
//
//    private String role;  // Fire, Police, Hospital, Admin
//
//    private String location;
//
//    // Constructors
//    public Station() {}
//
//    public Station(String name, String username, String password, String role, String location) {
//        this.name = name;
//        this.username = username;
//        this.password = password;
//        this.role = role;
//        this.location = location;
//    }
//
//    // Getters and Setters
//    public Long getId() {
//        return id;
//    }
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getName() {
//        return name;
//    }
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getUsername() {
//        return username;
//    }
//    public void setUsername(String username) {
//        this.username = username;
//    }
//
//    public String getPassword() {
//        return password;
//    }
//    public void setPassword(String password) {
//        this.password = password;
//    }
//
//    public String getRole() {
//        return role;
//    }
//    public void setRole(String role) {
//        this.role = role;
//    }
//
//    public String getLocation() {
//        return location;
//    }
//    public void setLocation(String location) {
//        this.location = location;
//    }
//}
