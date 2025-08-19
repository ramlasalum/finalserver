//package com.example.fire_incident.model;
//
//import jakarta.persistence.*;
//
//import java.time.LocalDateTime;
//
//
//@Entity
//@Table(name = "fire_incident")
//public class FireIncident {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String location;
//
//    private LocalDateTime time;
//
//    private String description;
//
//    private String status; // to store incident status
//
//    @Column(name = "image_url")
//    private String imageUrl; // to store image URL
//
//    @ManyToOne
//    @JoinColumn(name = "citizen_id")
//    private Citizen citizen;
//
//    // Default constructor
//    public FireIncident() {}
//
//    // Constructor with parameters
//    public FireIncident(String location, LocalDateTime time, String description, String status, String imageUrl, Citizen citizen) {
//        this.location = location;
//        this.time = time;
//        this.description = description;
//        this.status = status;
////        this.imageUrl = imageUrl;
//        this.citizen = citizen;
//    }
//
//    // Getters and setters
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getLocation() {
//        return location;
//    }
//
//    public void setLocation(String location) {
//        this.location = location;
//    }
//
//    public LocalDateTime getTime() {
//        return time;
//    }
//
//    public void setTime(LocalDateTime time) {
//        this.time = time;
//    }
//
//    public String getDescription() {
//        return description;
//    }
//
//    public void setDescription(String description) {
//        this.description = description;
//    }
//
//    public String getStatus() {
//        return status;
//    }
//
//    public void setStatus(String status) {
//        this.status = status;
//    }
//
//    public String getImageUrl() {
//        return imageUrl;
//    }
//
//    public void setImageUrl(String imageUrl) {
//        this.imageUrl = imageUrl;
//    }
//
//    public Citizen getCitizen() {
//        return citizen;
//    }
//
//    public void setCitizen(Citizen citizen) {
//        this.citizen = citizen;
//    }
//}
