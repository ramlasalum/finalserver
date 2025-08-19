//package com.example.fire_incident.service;
//
//import com.example.fire_incident.Repository.FireIncidentReportRepository;
//import com.example.fire_incident.Repository.FireReportRepository;
//import com.example.fire_incident.model.FireIncidentReport;
//import com.example.fire_incident.model.FireReport;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import jakarta.transaction.Transactional;
//import java.util.List;
//
//@Service
//public class FireReportService {
//
//    @Autowired
//    private FireReportRepository fireReportRepository;
//
//    @Autowired
//    private FireIncidentReportRepository fireIncidentReportRepository;
//
//    private String generateReportNumber(Long id) {
//        return String.format("RM-%04d", id);
//    }
//
//    @Transactional
//    public FireReport saveReport(FireReport fireReport) {
//        if (fireReport.getFireIncident() == null || fireReport.getFireIncident().getIncidentId() == null) {
//            throw new RuntimeException("Incident id is required");
//        }
//
//        FireIncidentReport incident = fireIncidentReportRepository.findById(fireReport.getFireIncident().getIncidentId())
//                .orElseThrow(() -> new RuntimeException("Incident not found"));
//
//        fireReport.setFireIncident(incident);
//
//        FireReport savedReport = fireReportRepository.save(fireReport);
//
//        savedReport.setReportNumber(generateReportNumber(savedReport.getReportId()));
//
//        savedReport = fireReportRepository.save(savedReport);
//
//        // Update incident status
//        incident.setStatus("Resolved");
//        fireIncidentReportRepository.save(incident);
//
//        return savedReport;
//    }
//
//    public List<FireReport> getAllReports() {
//        return fireReportRepository.findAll();
//    }
//
//    public FireReport getReportById(Long id) {
//        return fireReportRepository.findById(id).orElse(null);
//    }
//}
