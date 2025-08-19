//package com.example.fire_incident.controller;
//
//import com.example.fire_incident.model.IncidentResponse;
//import com.example.fire_incident.repository.IncidentResponseRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api/incident-response")
//@CrossOrigin(origins = "*")
//public class IncidentResponseController {
//
//    @Autowired
//    private IncidentResponseRepository responseRepo;
//
//    // ------------------- GET -------------------
//    @GetMapping("/incident/{incidentId}")
//    public List<IncidentResponse> getByIncident(@PathVariable Long incidentId) {
//        return responseRepo.findByIncidentId(incidentId);
//    }
//
//    @GetMapping("/fire/{fireId}")
//    public List<IncidentResponse> getByFireStation(@PathVariable Long fireId) {
//        return responseRepo.findByFireId(fireId);
//    }
//
//    @GetMapping("/police/{policeId}")
//    public List<IncidentResponse> getByPoliceStation(@PathVariable Long policeId) {
//        return responseRepo.findByPoliceId(policeId);
//    }
//
//    @GetMapping("/hospital/{hospId}")
//    public List<IncidentResponse> getByHospital(@PathVariable Long hospId) {
//        return responseRepo.findByHospId(hospId);
//    }
//
//    // ------------------- UPDATE STATUS -------------------
//    @PatchMapping("/{id}/status")
//    public ResponseEntity<?> updateStatus(
//            @PathVariable Long id,
//            @RequestBody Map<String, String> request
//    ) {
//        String newStatus = request.get("status");
//
//        IncidentResponse response = responseRepo.findById(id).orElse(null);
//        if (response == null) {
//            return ResponseEntity.notFound().build();
//        }
//
//        response.setStatus(newStatus);
//        responseRepo.save(response);
//
//        return ResponseEntity.ok(Map.of(
//                "message", "Status updated successfully",
//                "newStatus", newStatus
//        ));
//    }
//
//    // ------------------- SUBMIT REPORT -------------------
//    @PostMapping("/{id}/report")
//    public ResponseEntity<?> submitReport(
//            @PathVariable Long id,
//            @RequestBody Map<String, String> request
//    ) {
//        String reportText = request.get("reportText");
//
//        IncidentResponse response = responseRepo.findById(id).orElse(null);
//        if (response == null) {
//            return ResponseEntity.notFound().build();
//        }
//
//        response.setReportText(reportText);
//        response.setStatus("RESOLVED");
//        responseRepo.save(response);
//
//        return ResponseEntity.ok(Map.of(
//                "message", "Report submitted successfully",
//                "status", "RESOLVED"
//        ));
//    }
//
//
//
//
//    // ------------------- STATUS WORKFLOW -------------------
//    @PatchMapping("/{incidentId}/approve")
//    public ResponseEntity<?> approveIncident(
//            @PathVariable Long incidentId,
//            @RequestParam Long policeStationId) {
//
//        IncidentResponse response = responseRepo.findByIncidentId(incidentId)
//                .stream()
//                .findFirst()
//                .orElseGet(() -> {
//                    IncidentResponse newResponse = new IncidentResponse();
//                    newResponse.setIncidentId(incidentId);
//                    newResponse.setPoliceId(policeStationId);
//                    return newResponse;
//                });
//
//        response.setStatus("IN_PROGRESS");
//        responseRepo.save(response);
//
//        return ResponseEntity.ok(Map.of(
//                "message", "Incident approved and in progress",
//                "status", "IN_PROGRESS"
//        ));
//    }
//
//    @PatchMapping("/{incidentId}/reject")
//    public ResponseEntity<?> rejectIncident(
//            @PathVariable Long incidentId,
//            @RequestParam Long policeStationId) {
//
//        IncidentResponse response = responseRepo.findByIncidentId(incidentId)
//                .stream()
//                .findFirst()
//                .orElseGet(() -> {
//                    IncidentResponse newResponse = new IncidentResponse();
//                    newResponse.setIncidentId(incidentId);
//                    newResponse.setPoliceId(policeStationId);
//                    return newResponse;
//                });
//
//        response.setStatus("REJECTED");
//        responseRepo.save(response);
//
//        return ResponseEntity.ok(Map.of(
//                "message", "Incident rejected",
//                "status", "REJECTED"
//        ));
//    }
//
//    @PostMapping("/{incidentId}/complete")
//    public ResponseEntity<?> completeIncident(
//            @PathVariable Long incidentId,
//            @RequestBody Map<String, String> report) {
//
//        IncidentResponse response = responseRepo.findByIncidentId(incidentId)
//                .stream()
//                .findFirst()
//                .orElseThrow(() -> new RuntimeException("Incident not found"));
//
//        response.setStatus("RESOLVED");
//        response.setReportText(report.get("reportText"));
//        responseRepo.save(response);
//
//        return ResponseEntity.ok(Map.of(
//                "message", "Incident resolved with report",
//                "status", "RESOLVED"
//        ));
//    }
//}
