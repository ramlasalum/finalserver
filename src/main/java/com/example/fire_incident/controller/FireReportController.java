//package com.example.fire_incident.controller;
//
//import com.example.fire_incident.Repository.FireReportRepository;
//import com.example.fire_incident.model.FireReport;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/fire-reports")
//@CrossOrigin(origins = "http://localhost:3000") // Ruhusu React kuwasiliana
//public class FireReportController {
//
//    @Autowired
//    private FireReportRepository fireReportRepository;
//
//    // Hifadhi ripoti mpya
//    @PostMapping("/add")
//    public ResponseEntity<FireReport> addFireReport(@RequestBody FireReport fireReport) {
//        FireReport savedReport = fireReportRepository.save(fireReport);
//        return ResponseEntity.ok(savedReport);
//    }
//
//    // Orodhesha ripoti zote
//    @GetMapping("/all")
//    public List<FireReport> getAllReports() {
//        return fireReportRepository.findAll();
//    }
//
//    // Pata ripoti kwa ID
//    @GetMapping("/{id}")
//    public ResponseEntity<FireReport> getReportById(@PathVariable Long id) {
//        return fireReportRepository.findById(id)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }
//}

//
//package com.example.fire_incident.controller;
//
//import com.example.fire_incident.Repository.FireIncidentReportRepository;
//import com.example.fire_incident.Repository.FireReportRepository;
//import com.example.fire_incident.model.FireReport;
//import com.example.fire_incident.model.FireIncidentReport;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api/fire-reports")
//@CrossOrigin(origins = "http://localhost:3000")
//public class FireReportController {
//
//    @Autowired
//    private FireReportRepository fireReportRepository;
//
//    @Autowired
//    private FireIncidentReportRepository fireIncidentReportRepository;
////yazamani
////    @PostMapping("/add")
////    public ResponseEntity<FireReport> addFireReport(@RequestBody FireReport fireReport) {
////        // Hifadhi ripoti
////        FireReport savedReport = fireReportRepository.save(fireReport);
////
////        // Badilisha status ya tukio kama incidentId ipo
////        if (fireReport.getFireIncident() != null && fireReport.getFireIncident().getIncidentId() != null) {
////            Long incidentId = fireReport.getFireIncident().getIncidentId();
////            fireIncidentReportRepository.findById(incidentId).ifPresent(incident -> {
////                incident.setStatus("Reported"); // Badili status unavyotaka
////                fireIncidentReportRepository.save(incident);
////
////                Map<String, Object> response = new HashMap<>();
////                response.put("message", "Ripoti imehifadhiwa kikamilifu");
////            });
////        }
////
////        return ResponseEntity.ok(savedReport);
////    }
////yapili
////    @PostMapping("/add")
////    public ResponseEntity<Map<String, Object>> addFireReport(@RequestBody FireReport fireReport) {
////        Map<String, Object> response = new HashMap<>();
////
////        // Hifadhi ripoti
////        FireReport savedReport = fireReportRepository.save(fireReport);
////
////        // Badilisha status ya tukio kama incidentId ipo
////        if (fireReport.getFireIncident() != null && fireReport.getFireIncident().getIncidentId() != null) {
////            Long incidentId = fireReport.getFireIncident().getIncidentId();
////            fireIncidentReportRepository.findById(incidentId).ifPresent(incident -> {
////                incident.setStatus("Reported");
////                fireIncidentReportRepository.saveAndFlush(incident); // hakikisha mara moja imehifadhiwa
////            });
////        }
////
////        response.put("message", "Ripoti imehifadhiwa kikamilifu");
////        response.put("savedReport", savedReport);
////
////        return ResponseEntity.ok(response);
////    }
////
//
////    baada ya kulalamika sana
//
//
//
//
//    @GetMapping("/all")
//    public List<FireReport> getAllReports() {
//        return fireReportRepository.findAll();
//    }
//
//    @GetMapping("/resolved")
//    public List<FireReport> getResolvedReports() {
//        return fireReportRepository.findByStatus("completed");
//        // Au "resolved" au status nyingine unayotumia kuonyesha tukio limekamilika
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<FireReport> getReportById(@PathVariable Long id) {
//        return fireReportRepository.findById(id)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }
//}


//   new versionnnnnn



package com.example.fire_incident.controller;

import com.example.fire_incident.Repository.FireIncidentReportRepository;
import com.example.fire_incident.Repository.FireReportRepository;
import com.example.fire_incident.model.FireReport;
import com.example.fire_incident.model.FireIncidentReport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/fire-reports")
@CrossOrigin(origins = "http://localhost:3000")// Ruhusu frontend ya localhost:3000 ku-access API hii
public class FireReportController {

    @Autowired
    private FireReportRepository fireReportRepository;

    @Autowired
    private FireIncidentReportRepository fireIncidentReportRepository;

    /**
     * Endpoint ya kuhifadhi ripoti mpya ya tukio la moto.
     * Inapokea JSON ya FireReport, ina-save na pia inabadilisha status ya tukio la moto (FireIncident)
     * kama reference ya tukio ipo kwenye ripoti.
     */
    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addFireReport(@RequestBody FireReport fireReport) {
        Map<String, Object> response = new HashMap<>();

        try {
            // Hifadhi ripoti kwenye DB
            FireReport savedReport = fireReportRepository.save(fireReport);

            // Ikiwa ripoti ina reference ya tukio la moto, badilisha status ya tukio hilo
            if (fireReport.getFireIncident() != null && fireReport.getFireIncident().getIncidentId() != null) {
                Long incidentId = fireReport.getFireIncident().getIncidentId();

                fireIncidentReportRepository.findById(incidentId).ifPresent(incident -> {
                    incident.setFireStatus("In Progress");  // Badilisha status unavyotaka, mfano "Reported"
                    fireIncidentReportRepository.saveAndFlush(incident);  // Hifadhi mara moja
                });
            }

            // Tuma response yenye ujumbe na ripoti iliyohifadhiwa
            response.put("message", "Ripoti imehifadhiwa kikamilifu");
            response.put("savedReport", savedReport);

            return ResponseEntity.status(201).body(response);

        } catch (Exception ex) {
            ex.printStackTrace();
            response.put("message", "Kosa katika kuhifadhi ripoti");
            response.put("error", ex.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    /**
     * Rudisha orodha yote ya ripoti zilizohifadhiwa.
     */

    @GetMapping("/all")
    public ResponseEntity<?> getAllReports() {
        try {
            List<FireReport> reports = fireReportRepository.findAll();
            return ResponseEntity.ok(reports);
        } catch (Exception e) {
            e.printStackTrace(); // <-- This prints the real cause in the console
            return ResponseEntity.status(500).body("Error fetching reports: " + e.getMessage());
        }
    }




    /**
     * Rudisha orodha ya ripoti ambazo status yao ni 'completed' (au status nyingine unayotumia).
     */
//    @GetMapping("/resolved")
//    public List<FireReport> getResolvedReports() {
//        return fireReportRepository.findByStatus("completed");
//    }

    /**
     * Rudisha ripoti kwa ID yake.
     */
    // Rudisha ripoti zote za moto kwa incidentId fulani
    @GetMapping("/report/{reportId}")
    public ResponseEntity<FireReport> getReportById(@PathVariable Long reportId) {
        Optional<FireReport> report = fireReportRepository.findById(reportId);
        if (report.isPresent()) {
            return ResponseEntity.ok(report.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
