package com.example.fire_incident.controller;

import com.example.fire_incident.Repository.PoliceStationRepository;
import com.example.fire_incident.model.PoliceStation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/policestation")
@CrossOrigin(origins = "*")
public class PoliceStationController {

    @Autowired
    private PoliceStationRepository policeStationRepository;

    @GetMapping
    public List<PoliceStation> getAllStations() {
        return policeStationRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PoliceStation> getStationById(@PathVariable Long id) {
        return policeStationRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public ResponseEntity<PoliceStation> addStation(@RequestBody PoliceStation policeStation) {
        PoliceStation saved = policeStationRepository.save(policeStation);
        return ResponseEntity
                .created(URI.create("/api/policestation/" + saved.getPoliceId()))
                .body(saved);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthController.LoginRequest loginRequest) {
        PoliceStation police = policeStationRepository
                .findByUsernameAndPassword(loginRequest.getUsername(), loginRequest.getPassword())
                .orElse(null);

        if (police == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Invalid username or password"));
        }

        Map<String, Object> response = new HashMap<>();
        response.put("id", police.getPoliceId()); // tumia field ya ID ya police
        response.put("name", police.getName());
        response.put("role", "police");

        return ResponseEntity.ok(response);
    }



    @PutMapping("/update/{id}")
    public ResponseEntity<PoliceStation> updateStation(@PathVariable Long id, @RequestBody PoliceStation details) {
        return policeStationRepository.findById(id)
                .map(station -> {
                    station.setName(details.getName());
                    station.setUsername(details.getUsername());
                    if (details.getPassword() != null && !details.getPassword().isEmpty()) {
                        station.setPassword(details.getPassword());
                    }
                    station.setLocation(details.getLocation());
                    station.setPhone(details.getPhone());
                    return ResponseEntity.ok(policeStationRepository.save(station));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteStation(@PathVariable Long id) {
        policeStationRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}


////password
//
//package com.example.fire_incident.controller;
//
//import com.example.fire_incident.Repository.PoliceStationRepository;
//import com.example.fire_incident.model.PoliceStation;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//
//
//import java.net.URI;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api/policestation")
//@CrossOrigin(origins = "*")
//public class PoliceStationController {
//
//    @Autowired
//    private PoliceStationRepository policeStationRepository;
//
//    // tumia encoder moja kwa moja hapa
//    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
//
//    @GetMapping
//    public List<PoliceStation> getAllStations() {
//        return policeStationRepository.findAll();
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<PoliceStation> getStationById(@PathVariable Long id) {
//        return policeStationRepository.findById(id)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }
//
//    // ADD Station (hash password before save)
//    @PostMapping("/add")
//    public ResponseEntity<PoliceStation> addStation(@RequestBody PoliceStation policeStation) {
//        policeStation.setPassword(passwordEncoder.encode(policeStation.getPassword()));
//        PoliceStation saved = policeStationRepository.save(policeStation);
//
//        return ResponseEntity
//                .created(URI.create("/api/policestation/" + saved.getPoliceId()))
//                .body(saved);
//    }
//
//    // LOGIN
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody AuthController.LoginRequest loginRequest) {
//        PoliceStation police = policeStationRepository
//                .findByUsername(loginRequest.getUsername())
//                .orElse(null);
//
//        if (police == null || !passwordEncoder.matches(loginRequest.getPassword(), police.getPassword())) {
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
//                    .body(Map.of("message", "Invalid username or password"));
//        }
//
//        Map<String, Object> response = new HashMap<>();
//        response.put("id", police.getPoliceId());
//        response.put("name", police.getName());
//        response.put("role", "police");
//
//        return ResponseEntity.ok(response);
//    }
//
//    // UPDATE Station
//    @PutMapping("/update/{id}")
//    public ResponseEntity<PoliceStation> updateStation(@PathVariable Long id, @RequestBody PoliceStation details) {
//        return policeStationRepository.findById(id)
//                .map(station -> {
//                    station.setName(details.getName());
//                    station.setUsername(details.getUsername());
//                    if (details.getPassword() != null && !details.getPassword().isEmpty()) {
//                        station.setPassword(passwordEncoder.encode(details.getPassword()));
//                    }
//                    station.setLocation(details.getLocation());
//                    station.setPhone(details.getPhone());
//                    return ResponseEntity.ok(policeStationRepository.save(station));
//                })
//                .orElse(ResponseEntity.notFound().build());
//    }
//
//    @DeleteMapping("/delete/{id}")
//    public ResponseEntity<Void> deleteStation(@PathVariable Long id) {
//        policeStationRepository.deleteById(id);
//        return ResponseEntity.noContent().build();
//    }
//}







//    @PatchMapping("/incident/{incidentId}/status")
//    public ResponseEntity<?> updateIncidentStatus(
//            @PathVariable Long incidentId,
//            @RequestParam Long policeId,   // Badilisha hapa
//            @RequestBody Map<String, String> statusUpdate) {
//
//        try {
//            PoliceStation policeStation = policeStationRepository.findById(policeId)
//                    .orElseThrow(() -> new RuntimeException("Police station not found"));
//
//            String newStatus = statusUpdate.get("status");
//            if (!Arrays.asList("Pending", "In Progress", "Completed", "Rejected").contains(newStatus)) {
//                return ResponseEntity.badRequest().body(Map.of("message", "Invalid status"));
//            }
//
//            return ResponseEntity.ok(Map.of(
//                    "message", "Status updated successfully",
//                    "newStatus", newStatus,
//                    "updatedBy", policeStation.getName()
//            ));
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body(Map.of("message", "Failed to update status: " + e.getMessage()));
//        }
//    }

