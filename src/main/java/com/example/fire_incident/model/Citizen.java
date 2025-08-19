//package com.example.fire_incident.model;
//
//import jakarta.persistence.*;
//import org.springframework.web.bind.annotation.CrossOrigin;
//
//
//@Entity
//@CrossOrigin(origins = "*")
////@Table(name = "citizen")
//public class Citizen {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String name;
//    private String address;
//    private String phone;
//    private String email;
//    private String username;
//    private String password;
//
//    public Citizen() {
//    }
//    private String status = "Active"; // default
//
//
//    public Citizen(String name, String address, String phone, String email, String username, String password) {
//        this.name = name;
//        this.address = address;
//        this.phone = phone;
//        this.email = email;
//        this.username = username;
//        this.password = password;
//        this.status = status;
//
//    }
//
//    // Getters and Setters
//
//    public Long getId() { return id; }
//    public void setId(Long id) { this.id = id; }
//
//    public String getName() { return name; }
//    public void setName(String name) { this.name = name; }
//
//    public String getAddress() { return address; }
//    public void setAddress(String address) { this.address = address; }
//
//    public String getPhone() { return phone; }
//    public void setPhone(String phone) { this.phone = phone; }
//
//    public String getEmail() { return email; }
//    public void setEmail(String email) { this.email = email; }
//
//    public String getUsername() { return username; }
//    public void setUsername(String username) { this.username = username; }
//
//    public String getPassword() { return password; }
//    public void setPassword(String password) { this.password = password; }
//
//    public String getStatus() { return status; }
//    public void setStatus(String status) { this.status = status; }
//
//}



package com.example.fire_incident.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Citizen {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String address;
    private String phone;
    private String email;
    private String username;
    private String password;
    private String status = "Active";
    private String role = "Citizen";
    private LocalDateTime lastLogin;

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public LocalDateTime getLastLogin() { return lastLogin; }
    public void setLastLogin(LocalDateTime lastLogin) { this.lastLogin = lastLogin; }
}
