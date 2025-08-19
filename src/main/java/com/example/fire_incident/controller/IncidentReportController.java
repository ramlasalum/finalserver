//package com.example.fire_incident.controller;
//
//import com.example.fire_incident.Repository.FireIncidentRepository;
//import com.example.fire_incident.Repository.IncidentReportRepository;
//import com.example.fire_incident.model.FireIncident;
//import com.example.fire_incident.model.IncidentReportDetail;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.Optional;
//
//@RestController
//@RequestMapping("/api/incidents")
//@CrossOrigin(origins = "*")
//public class IncidentReportController {
//
//    @Autowired
//    private FireIncidentRepository fireIncidentRepo;
//
//    @Autowired
//    private IncidentReportRepository reportRepo;
//
//    // POST: Tuma ripoti ya tukio
//    @PostMapping("/{id}/results")
//    public IncidentReportDetail submitReport(
//            @PathVariable Long id,
//            @RequestBody IncidentReportDetail reportDetails) {
//
//        FireIncident incident = fireIncidentRepo.findById(id)
//                .orElseThrow(() -> new RuntimeException("Tukio halikupatikana"));
//
//        reportDetails.setIncident(incident);
//        return reportRepo.save(reportDetails);
//    }
//
//    // GET: Pata ripoti ya tukio
//    @GetMapping("/{id}/report")
//    public IncidentReportDetail getReport(@PathVariable Long id) {
//        FireIncident incident = fireIncidentRepo.findById(id)
//                .orElseThrow(() -> new RuntimeException("Tukio halikupatikana"));
//
//        return reportRepo.findByIncident(incident)
//                .orElseThrow(() -> new RuntimeException("Ripoti haijapatikana"));
//    }
//}
