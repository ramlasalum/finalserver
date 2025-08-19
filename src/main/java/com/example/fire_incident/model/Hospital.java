//package com.example.fire_incident.model;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "hospitals")
//public class Hospital {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long hospId;  // Badilisha kutoka id kwenda hospId
//
//    private String name;
//
//    @Column(unique = true)
//    private String username;
//
//    private String password;
//
//    private String location;
//
//    private String phone;
//
//    // Getters and Setters
//
//    public Long getHospId() {
//        return hospId;
//    }
//
//    public void setHospId(Long hospId) {
//        this.hospId = hospId;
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
//    public String getLocation() {
//        return location;
//    }
//    public void setLocation(String location) {
//        this.location = location;
//    }
//
//    public String getPhone() {
//        return phone;
//    }
//    public void setPhone(String phone) {
//        this.phone = phone;
//    }
//}


// mpyaaaaaaaaaaaaaaaaaaa



package com.example.fire_incident.model;

import jakarta.persistence.*;

@Entity
@Table(name = "hospitals")
public class Hospital {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "id")  // Hii inaonyesha hospId ni mapped to DB column 'id'
    private Long hospId;

    private String name;

    @Column(unique = true)
    private String username;

    private String password;

    private String location;

    private String phone;

    // Getters and Setters

    public Long getHospId() {
        return hospId;
    }

    public void setHospId(Long hospId) {
        this.hospId = hospId;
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
