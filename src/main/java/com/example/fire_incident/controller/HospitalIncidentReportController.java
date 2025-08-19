//////package com.example.fire_incident.controller;
//////
//////import com.example.fire_incident.Repository.HospitalIncidentReportRepository;
//////import com.example.fire_incident.Repository.FireIncidentRepository;
//////import com.example.fire_incident.model.HospitalIncidentReport;
//////import com.example.fire_incident.model.FireIncident;
//////import com.example.fire_incident.services.HospitalIncidentReportService;
//////
//////import org.springframework.beans.factory.annotation.Autowired;
//////import org.springframework.web.bind.annotation.*;
//////
//////import java.util.List;
//////
//////@RestController
//////@RequestMapping("/api/incidents")
//////@CrossOrigin(origins = "*")
//////public class HospitalIncidentReportController {
//////
//////    @Autowired
//////    private HospitalIncidentReportService reportService;
//////
//////    @Autowired
//////    private HospitalIncidentReportRepository hospitalIncidentReportRepository;
//////
//////    @Autowired
//////    private FireIncidentRepository fireIncidentRepository;
//////
//////    // ✅ Hospital submits report
//////    @PostMapping("/{incidentId}/hospital-result")
//////    public HospitalIncidentReport submitHospitalReport(
//////            @PathVariable Long incidentId,
//////            @RequestBody HospitalIncidentReport report
//////    ) {
//////        report.setIncidentId(incidentId);
//////        HospitalIncidentReport savedReport = reportService.saveReport(report);
//////
//////        // ✅ Update hospitalStatus to "Resolved" in FireIncident table
//////        fireIncidentRepository.findById(incidentId).ifPresent(incident -> {
//////            incident.setHospitalStatus("Resolved");
//////            fireIncidentRepository.save(incident);
//////        });
//////
//////        return savedReport;
//////    }
//////
//////    // ✅ Get hospital reports by logged in hospital station (for history)
//////    @GetMapping("/hospital-result/by-hospital/{hospitalStationId}")
//////    public List<HospitalIncidentReport> getReportsByHospital(@PathVariable Long hospitalStationId) {
//////        return hospitalIncidentReportRepository.findByHospitalStationId(hospitalStationId);
//////    }
//////}
////package com.example.fire_incident.controller;
////
////import com.example.fire_incident.Repository.HospitalIncidentReportRepository;
////import com.example.fire_incident.Repository.FireIncidentRepository;
////import com.example.fire_incident.model.HospitalIncidentReport;
////import com.example.fire_incident.model.FireIncident;
////import com.example.fire_incident.services.HospitalIncidentReportService;
////
////import jakarta.validation.Valid;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.web.bind.annotation.*;
////
////import java.util.List;
////
////@RestController
////@RequestMapping("/api/incidents")
////@CrossOrigin(origins = "*")
////public class HospitalIncidentReportController {
////
////    @Autowired
////    private HospitalIncidentReportService reportService;
////
////    @Autowired
////    private HospitalIncidentReportRepository hospitalIncidentReportRepository;
////
////    @Autowired
////    private FireIncidentRepository fireIncidentRepository;
////
////    // ✅ Hospital submits report with validation
////    @PostMapping("/{incidentId}/hospital-result")
////    public HospitalIncidentReport submitHospitalReport(
////            @PathVariable Long incidentId,
////            @Valid @RequestBody HospitalIncidentReport report
////    ) {
////        report.setIncidentId(incidentId);
////        HospitalIncidentReport savedReport = reportService.saveReport(report);
////
////        // ✅ Update hospitalStatus to "Resolved"
////        fireIncidentRepository.findById(incidentId).ifPresent(incident -> {
////            incident.setHospitalStatus("Resolved");
////            fireIncidentRepository.save(incident);
////        });
////
////        return savedReport;
////    }
////
////    // ✅ Get hospital reports for a specific hospital station
////    @GetMapping("/hospital-result/by-hospital/{hospitalStationId}")
////    public List<HospitalIncidentReport> getReportsByHospital(@PathVariable Long hospitalStationId) {
////        return hospitalIncidentReportRepository.findByHospitalStationId(hospitalStationId);
////    }
////}
////
////
//package com.example.fire_incident.controller;
//
//import com.example.fire_incident.Repository.HospitalIncidentReportRepository;
//import com.example.fire_incident.Repository.FireIncidentRepository;
//import com.example.fire_incident.model.HospitalIncidentReport;
//import com.example.fire_incident.model.FireIncident;
//import com.example.fire_incident.services.HospitalIncidentReportService;
//
//import jakarta.validation.Valid;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/incidents")
//@CrossOrigin(origins = "*")
//public class HospitalIncidentReportController {
//
//    @Autowired
//    private HospitalIncidentReportService reportService;
//
//    @Autowired
//    private HospitalIncidentReportRepository hospitalIncidentReportRepository;
//
//    @Autowired
//    private FireIncidentRepository fireIncidentRepository;
//
//    @PostMapping("/{incidentId}/hospital-result")
//    public HospitalIncidentReport submitHospitalReport(
//            @PathVariable Long incidentId,
//            @Valid @RequestBody HospitalIncidentReport report
//    ) {
//        report.setIncidentId(incidentId);
//        HospitalIncidentReport savedReport = reportService.saveReport(report);
//
//        fireIncidentRepository.findById(incidentId).ifPresent(incident -> {
//            incident.setHospitalStatus("Resolved");
//            fireIncidentRepository.save(incident);
//        });
//
//        return savedReport;
//    }
//
//    @GetMapping("/hospital-result/by-hospital/{hospitalStationId}")
//    public List<HospitalIncidentReport> getReportsByHospital(@PathVariable Long hospitalStationId) {
//        return hospitalIncidentReportRepository.findByHospitalStationId(hospitalStationId);
//    }
//}
