//package com.example.fire_incident.services;
//
//import com.example.fire_incident.Repository.FireIncidentRepository;
//import com.example.fire_incident.Repository.IncidentResultRepository;
//import com.example.fire_incident.model.*;
//
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//
//@Service
//public class IncidentResultService {
//
//    private final IncidentResultRepository resultRepository;
//    private final FireIncidentRepository incidentRepository;
//
//    public IncidentResultService(IncidentResultRepository resultRepo, FireIncidentRepository incidentRepo) {
//        this.resultRepository = resultRepo;
//        this.incidentRepository = incidentRepo;
//    }
//
//    public IncidentResult saveIncidentResult(Long incidentId, IncidentResult result) {
//        FireIncident incident = incidentRepository.findById(incidentId)
//                .orElseThrow(() -> new RuntimeException("Tukio halijapatikana"));
//
//        result.setIncident(incident);
//        incident.setStatus("Resolved");
//        incidentRepository.save(incident);
//
//        return resultRepository.save(result);
//    }
//}
