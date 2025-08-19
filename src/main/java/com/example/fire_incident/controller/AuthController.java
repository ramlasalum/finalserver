package com.example.fire_incident.controller;

import com.example.fire_incident.Repository.FireStationRepository;
import com.example.fire_incident.Repository.PoliceStationRepository;
import com.example.fire_incident.Repository.HospitalRepository;
import com.example.fire_incident.model.FireStation;
import com.example.fire_incident.model.PoliceStation;
import com.example.fire_incident.model.Hospital;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private FireStationRepository fireStationRepository;

    @Autowired
    private PoliceStationRepository policeStationRepository;

    @Autowired
    private HospitalRepository hospitalRepository;

    // Static admin credentials
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "12345";

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        String username = request.getUsername();
        String password = request.getPassword();

        // Check admin static
        if (ADMIN_USERNAME.equals(username) && ADMIN_PASSWORD.equals(password)) {
            return ResponseEntity.ok(new LoginResponse("admin", "admin", "Administrator"));
        }

        // Check Fire Station
        Optional<FireStation> fireOpt = fireStationRepository.findByUsernameAndPassword(username, password);
        if (fireOpt.isPresent()) {
            FireStation fire = fireOpt.get();
            return ResponseEntity.ok(new LoginResponse("fire", fire.getFireId().toString(), fire.getName()));
        }

        // Check Police Station
        Optional<PoliceStation> policeOpt = policeStationRepository.findByUsernameAndPassword(username, password);
        if (policeOpt.isPresent()) {
            PoliceStation police = policeOpt.get();
            return ResponseEntity.ok(new LoginResponse("police", police.getPoliceId().toString(), police.getName()));
        }

        // Check Hospital
        Optional<Hospital> hospitalOpt = hospitalRepository.findByUsernameAndPassword(username, password);
        if (hospitalOpt.isPresent()) {
            Hospital hospital = hospitalOpt.get();
            return ResponseEntity.ok(new LoginResponse("hospital", hospital.getHospId().toString(), hospital.getName()));
        }

        return ResponseEntity.status(401).body("Invalid credentials");
    }

    // DTO Classes
    static class LoginRequest {
        private String username;
        private String password;

        // Getters and setters
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }

    static class LoginResponse {
        private String role;
        private String id;
        private String name;

        public LoginResponse(String role, String id, String name) {
            this.role = role;
            this.id = id;
            this.name = name;
        }

        // Getters
        public String getRole() { return role; }
        public String getId() { return id; }
        public String getName() { return name; }
    }


}
