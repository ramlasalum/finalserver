//package com.example.fire_incident.controller;
//
//import com.example.fire_incident.Repository.IncidentStatusRepository;
//import com.example.fire_incident.model.IncidentStatus;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/incident-status")
//public class IncidentStatusController {
//
//    @Autowired
//    private IncidentStatusRepository statusRepo;
//
//    @GetMapping("/fire-station/{fireId}")
//    public List<IncidentStatus> getByFireStation(@PathVariable Long fireId) {
//        return statusRepo.findByFireStation_FireId(fireId);
//    }
//
//    @GetMapping("/police-station/{policeId}")
//    public List<IncidentStatus> getByPoliceStation(@PathVariable Long policeId) {
//        return statusRepo.findByPoliceStation_PoliceId(policeId);
//    }
//
//    @GetMapping("/hospital/{hospId}")
//    public List<IncidentStatus> getByHospital(@PathVariable Long hospId) {
//        return statusRepo.findByHospital_HospId(hospId);
//    }
//
//    @GetMapping("/incident/{incidentId}")
//    public List<IncidentStatus> getByIncident(@PathVariable Long incidentId) {
//        return statusRepo.findByIncident_IncidentId(incidentId);
//    }
//
//}
