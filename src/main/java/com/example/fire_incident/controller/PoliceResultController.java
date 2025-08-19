package com.example.fire_incident.controller;

import com.example.fire_incident.Repository.PoliceResultRepository;
import com.example.fire_incident.Repository.FireIncidentReportRepository;
import com.example.fire_incident.model.PoliceResult;
import com.example.fire_incident.model.FireIncidentReport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/police-results")
@CrossOrigin(origins = "*")
public class PoliceResultController {

    @Autowired
    private PoliceResultRepository policeResultRepository;

    @Autowired
    private FireIncidentReportRepository fireIncidentReportRepository;

    // Get all police reports
    @GetMapping
    public ResponseEntity<List<PoliceResult>> getAllReports() {
        return ResponseEntity.ok(policeResultRepository.findAll());
    }

    // Get one police report by id
    @GetMapping("/{id}")
    public ResponseEntity<?> getReportById(@PathVariable Long id) {
        Optional<PoliceResult> optionalResult = policeResultRepository.findById(id);
        if (optionalResult.isPresent()) {
            return ResponseEntity.ok(optionalResult.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Create police report for a specific incident
    @PostMapping
    public ResponseEntity<?> createPoliceReport(@RequestBody PoliceResult policeResult) {
        try {
            Long incidentId = policeResult.getIncidentId();
            if (incidentId == null) {
                System.out.println("ERROR: incidentId is null");
                return ResponseEntity.badRequest().body("Tukio halijatolewa (incidentId ni null).");
            }

            // Angalia kama ripoti tayari imefanywa
            Optional<PoliceResult> existing = policeResultRepository.findByIncidentId(incidentId);
            if (existing.isPresent()) {
                System.out.println("WARNING: Ripoti tayari imetengenezwa kwa incidentId: " + incidentId);
                return ResponseEntity.badRequest().body("Ripoti tayari imetengenezwa kwa tukio hili.");
            }

            // Update status ya tukio kuwa COMPLETED
            Optional<FireIncidentReport> incidentOpt = fireIncidentReportRepository.findById(incidentId);
            if (incidentOpt.isPresent()) {
                FireIncidentReport incident = incidentOpt.get();
//                incident.setFireStatus("In Progress");      // kwa Fire Station
                incident.setPoliceStatus("Accepted");       // kwa Police Station
//                incident.setHospitalStatus("Responding");  // kwa Hospital

                fireIncidentReportRepository.save(incident);
            } else {
                System.out.println("ERROR: Tukio halipo kwa id: " + incidentId);
                return ResponseEntity.badRequest().body("Tukio halipo.");
            }

            PoliceResult saved = policeResultRepository.save(policeResult);
            System.out.println("SUCCESS: Ripoti imehifadhiwa: " + saved);
            return ResponseEntity.ok(saved);

        } catch (Exception e) {
            System.out.println("EXCEPTION while creating police report:");
            e.printStackTrace();  // Hii itakuonyesha exact reason ya 500
            return ResponseEntity.status(500).body("Tatizo la ndani la server: " + e.getMessage());
        }
    }
}
