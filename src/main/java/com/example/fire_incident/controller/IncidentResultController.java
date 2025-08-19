//package com.example.fire_incident.controller;
//
//import com.example.fire_incident.model.IncidentResult;
//
//import com.example.fire_incident.services.IncidentResultService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/incidents")
//@CrossOrigin(origins = "*")
//public class IncidentResultController {
//
//    @Autowired
//    private IncidentResultService resultService;
//
//    @PostMapping("/{id}/results")
//    public IncidentResult submitResult(@PathVariable Long id, @RequestBody IncidentResult result) {
//        return resultService.saveIncidentResult(id, result);
//    }
//}
