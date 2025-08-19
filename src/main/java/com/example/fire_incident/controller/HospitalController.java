package com.example.fire_incident.controller;

import com.example.fire_incident.Repository.HospitalRepository;
import com.example.fire_incident.model.Hospital;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/hospital")
@CrossOrigin(origins = "*")
public class HospitalController {

    @Autowired
    private HospitalRepository hospitalRepository;

    @GetMapping
    public List<Hospital> getAllStations() {
        return hospitalRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Hospital> getStationById(@PathVariable Long id) {
        return hospitalRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public ResponseEntity<Hospital> addStation(@RequestBody Hospital hospital) {
        Hospital saved = hospitalRepository.save(hospital);
        return ResponseEntity
                .created(URI.create("/api/hospital/" + saved.getHospId()))
                .body(saved);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthController.LoginRequest loginRequest) {
        Hospital hospital = hospitalRepository
                .findByUsernameAndPassword(loginRequest.getUsername(), loginRequest.getPassword())
                .orElse(null);

        if (hospital == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Invalid username or password"));
        }

        Map<String, Object> response = new HashMap<>();
        response.put("id", hospital.getHospId()); // uniform name
        response.put("name", hospital.getName());
        response.put("role", "hospital");

        return ResponseEntity.ok(response);
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<Hospital> updateStation(@PathVariable Long id, @RequestBody Hospital details) {
        return hospitalRepository.findById(id)
                .map(station -> {
                    station.setName(details.getName());
                    station.setUsername(details.getUsername());
                    if (details.getPassword() != null && !details.getPassword().isEmpty()) {
                        station.setPassword(details.getPassword());
                    }
                    station.setLocation(details.getLocation());
                    station.setPhone(details.getPhone());
                    return ResponseEntity.ok(hospitalRepository.save(station));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteStation(@PathVariable Long id) {
        hospitalRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
