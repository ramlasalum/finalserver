// FireStationController.java
package com.example.fire_incident.controller;

import com.example.fire_incident.Repository.FireStationRepository;
import com.example.fire_incident.model.FireStation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.*;

@RestController
@RequestMapping("/api/firestation")
@CrossOrigin(origins = "*")
public class FireStationController {

    @Autowired
    private FireStationRepository fireStationRepository;

    // ✅ Get all stations
    @GetMapping
    public List<FireStation> getAllStations() {
        return fireStationRepository.findAll();
    }

    // ✅ Get one station by ID
    @GetMapping("/{id}")
    public ResponseEntity<FireStation> getStationById(@PathVariable Long id) {
        return fireStationRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Add new station
    @PostMapping("/add")
    public ResponseEntity<FireStation> addStation(@RequestBody FireStation station) {
        FireStation saved = fireStationRepository.save(station);
        return ResponseEntity
                .created(URI.create("/api/firestation/" + saved.getFireId()))
                .body(saved);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthController.LoginRequest loginRequest) {
        FireStation fireStation = fireStationRepository
                .findByUsernameAndPassword(loginRequest.getUsername(), loginRequest.getPassword())
                .orElse(null);

        if (fireStation == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Invalid username or password"));
        }

        Map<String, Object> response = new HashMap<>();
        response.put("id", fireStation.getFireId());
        response.put("name", fireStation.getName());
        response.put("role", "fire");

        return ResponseEntity.ok(response);
    }


    // ✅ Update station
    @PutMapping("/update/{id}")
    public ResponseEntity<FireStation> updateStation(@PathVariable Long id, @RequestBody FireStation updatedStation) {
        return fireStationRepository.findById(id)
                .map(station -> {
                    station.setName(updatedStation.getName());
                    station.setLocation(updatedStation.getLocation());
                    station.setPhone(updatedStation.getPhone());
                    station.setUsername(updatedStation.getUsername());
                    if (updatedStation.getPassword() != null && !updatedStation.getPassword().isEmpty()) {
                        station.setPassword(updatedStation.getPassword());
                    }
                    return ResponseEntity.ok(fireStationRepository.save(station));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Delete station
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteStation(@PathVariable Long id) {
        fireStationRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }


//    @PatchMapping("/incident/{incidentId}/status")
//    public ResponseEntity<?> updateIncidentStatus(
//            @PathVariable Long incidentId,
//            @RequestParam Long fireId,  // Sasa tunatumia fireId badala ya policeId
//            @RequestBody Map<String, String> statusUpdate) {
//
//        try {
//            // 1. Hakiki kama kituo cha zimamoto kipo
//            FireStation fireStation = fireStationRepository.findById(fireId)
//                    .orElseThrow(() -> new RuntimeException("Fire station not found"));
//
//            // 2. Validate status
//            String newStatus = statusUpdate.get("status");
//            List<String> validStatuses = Arrays.asList("Pending", "In Progress", "Completed", "Rejected");
//
//            if (!validStatuses.contains(newStatus)) {
//                return ResponseEntity.badRequest()
//                        .body(Map.of(
//                                "message", "Invalid status",
//                                "validStatuses", validStatuses
//                        ));
//            }
//
//            // 3. Update status (hapa unaweza kuwa na mantiki ya ziada kama inahitajika)
//            // Note: Hii inategemea na structure yako ya models
//
//            // 4. Return response
//            return ResponseEntity.ok(Map.of(
//                    "message", "Status updated successfully by fire station",
//                    "newStatus", newStatus,
//                    "updatedBy", fireStation.getName(),
//                    "fireStationId", fireStation.getFireId()
//            ));
//
//        } catch (RuntimeException e) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                    .body(Map.of("message", e.getMessage()));
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body(Map.of("message", "Failed to update status: " + e.getMessage()));
//        }
//    }
}