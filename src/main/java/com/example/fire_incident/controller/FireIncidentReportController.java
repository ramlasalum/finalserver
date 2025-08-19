//package com.example.fire_incident.controller;
//
//import com.example.fire_incident.Repository.FireIncidentReportRepository;
//import com.example.fire_incident.model.FireIncidentReport;
//import com.fasterxml.jackson.databind.ObjectMapper;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//import java.util.Map;
//
//
//import java.io.File;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/reports")
//@CrossOrigin(origins = "*") // Allow all frontend sources (React Native, etc.)
//public class FireIncidentController {
//
//    @Autowired
//    private FireIncidentReportRepository reportRepository;
//
//    // Save report without file
//    @PostMapping
//    public FireIncidentReport submitReport(@RequestBody FireIncidentReport report) {
//        return reportRepository.save(report);
//    }
////    status
////@PatchMapping("/{id}/status")
////public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> statusMap) {
////    String status = statusMap.get("status");
////    return reportRepository.findById(id).map(report -> {
////        report.setStatus(status);
////        reportRepository.save(report);
////        return ResponseEntity.ok("Status updated");
////    }).orElse(ResponseEntity.notFound().build());
////}
//// PATCH method ya kubadilisha status
//@Autowired
//private FireIncidentReportRepository fireIncidentReportRepository; // 👈 lazima itangazwe hapa
//
//    @PatchMapping("/{id}/status")
//    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
//        String status = body.get("status");
//        return reportRepository.findById(id).map(incident -> {
//            incident.setStatus(status);
//            reportRepository.save(incident);
//            return ResponseEntity.ok(incident);
//        }).orElse(ResponseEntity.notFound().build());
//    }
//
//
//
//
//
//    // Save report with optional image upload
//    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//    public ResponseEntity<String> uploadReport(
//            @RequestPart("reportData") String reportData,
//            @RequestPart(value = "file", required = false) MultipartFile file) {
//        try {
//            ObjectMapper mapper = new ObjectMapper();
//            FireIncidentReport report = mapper.readValue(reportData, FireIncidentReport.class);
//
//            if (file != null && !file.isEmpty()) {
//                String filename = file.getOriginalFilename();
//
//                // Folder to save uploads inside user's home directory
//                String uploadDir = System.getProperty("user.home") + File.separator + "FireIncidentUploads" + File.separator;
//
//                File dir = new File(uploadDir);
//                if (!dir.exists()) {
//                    dir.mkdirs(); // create folder if it doesn't exist
//                }
//
//                File saveFile = new File(uploadDir + filename);
//                file.transferTo(saveFile);
//
//                report.setImageName(filename);
//                report.setImageUrl("/uploads/" + filename); // frontend can access via http://localhost:4500/uploads/name.jpg
//            }
//
//            reportRepository.save(report);
//            return ResponseEntity.ok("Success");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
//        }
//    }
//
//    // Get all reports
//    @GetMapping
//    public List<FireIncidentReport> getAllReports() {
//        return reportRepository.findAll();
//    }
//
//    // Get report by ID
//    @GetMapping("/{id}")
//    public FireIncidentReport getReportById(@PathVariable Long id) {
//        return reportRepository.findById(id).orElse(null);
//    }
//
//
//}
////package com.example.fire_incident.controller;
////
////import com.example.fire_incident.Repository.FireIncidentReportRepository;
////import com.example.fire_incident.model.FireIncidentReport;
////import com.fasterxml.jackson.databind.ObjectMapper;
////
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.http.HttpStatus;
////import org.springframework.http.MediaType;
////import org.springframework.http.ResponseEntity;
////import org.springframework.web.bind.annotation.*;
////import org.springframework.web.multipart.MultipartFile;
////
////import java.io.File;
////import java.util.List;
////import java.util.Map;
////
////@RestController
////@RequestMapping("/api/reports")
////@CrossOrigin(origins = "*")
////public class FireIncidentReportController {
////
////    @Autowired
////    private FireIncidentReportRepository reportRepository;
////
////    // Save report without file
////    @PostMapping
////    public FireIncidentReport submitReport(@RequestBody FireIncidentReport report) {
////        return reportRepository.save(report);
////    }
////
////    // Update status of report
////    @PatchMapping("/{id}/status")
////    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> statusMap) {
////        String status = statusMap.get("status");
////        return reportRepository.findById(id).map(report -> {
////            report.setStatus(status);
////            reportRepository.save(report);
////            return ResponseEntity.ok("Status updated");
////        }).orElse(ResponseEntity.notFound().build());
////    }
////
////
////
////    // Save report with optional image upload
////    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
////    public ResponseEntity<String> uploadReport(
////            @RequestPart("reportData") String reportData,
////            @RequestPart(value = "file", required = false) MultipartFile file) {
////        try {
////            ObjectMapper mapper = new ObjectMapper();
////            FireIncidentReport report = mapper.readValue(reportData, FireIncidentReport.class);
////
////            if (file != null && !file.isEmpty()) {
////                String filename = file.getOriginalFilename();
////
////                // Folder to save uploads inside user's home directory
////                String uploadDir = System.getProperty("user.home") + File.separator + "FireIncidentUploads" + File.separator;
////
////                File dir = new File(uploadDir);
////                if (!dir.exists()) {
////                    dir.mkdirs(); // create folder if it doesn't exist
////                }
////
////                File saveFile = new File(uploadDir + filename);
////                file.transferTo(saveFile);
////
////                report.setImageName(filename);
////                report.setImageUrl("/uploads/" + filename);
////            }
////
////            reportRepository.save(report);
////            return ResponseEntity.ok("Success");
////
////        } catch (Exception e) {
////            e.printStackTrace();
////            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
////        }
////    }
////
////    // Get all reports
////    @GetMapping
////    public List<FireIncidentReport> getAllReports() {
////        return reportRepository.findAll();
////    }
////
////    // Get report by ID
////    @GetMapping("/{id}")
////    public FireIncidentReport getReportById(@PathVariable Long id) {
////        return reportRepository.findById(id).orElse(null);
////    }
////}




//  new vwersionnnnnnnnn





//
//package com.example.fire_incident.controller;
//
//import com.example.fire_incident.Repository.FireIncidentReportRepository;
//import com.example.fire_incident.model.FireIncidentReport;
//;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.Optional;
//
//@RestController
//@RequestMapping("/api/fire-incidents")
//@CrossOrigin(origins = "*")  // Ruhusu requests kutoka frontend (adjust kama unataka security zaidi)
//public class FireIncidentReportController {
//
//    @Autowired
//    private FireIncidentReportRepository repository;
//
//    // Get all reports
//    @GetMapping
//    public List<FireIncidentReport> getAllReports() {
//        return repository.findAll();
//    }
//
//    // Get one report by id
//    @GetMapping("/{id}")
//    public ResponseEntity<FireIncidentReport> getReportById(@PathVariable Long id) {
//        Optional<FireIncidentReport> report = repository.findById(id);
//        return report.map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }
//
//    // Create a new report
//    @PostMapping
//    public FireIncidentReport createReport(@RequestBody FireIncidentReport report) {
//        return repository.save(report);
//    }
//
//    // Update a report
//    @PutMapping("/{id}")
//    public ResponseEntity<FireIncidentReport> updateReport(@PathVariable Long id,
//                                                           @RequestBody FireIncidentReport reportDetails) {
//        Optional<FireIncidentReport> optionalReport = repository.findById(id);
//        if (!optionalReport.isPresent()) {
//            return ResponseEntity.notFound().build();
//        }
//
//        FireIncidentReport report = optionalReport.get();
//        // Update fields (mfano tu, ongeza vingine kama unataka)
//        report.setFullName(reportDetails.getFullName());
//        report.setContact(reportDetails.getContact());
//        report.setRegion(reportDetails.getRegion());
//        report.setDistrict(reportDetails.getDistrict());
//        report.setWard(reportDetails.getWard());
//        report.setShehaName(reportDetails.getShehaName());
//        report.setIncidentType(reportDetails.getIncidentType());
//        report.setNumberOfPeople(reportDetails.getNumberOfPeople());
//        report.setFireCause(reportDetails.getFireCause());
//        report.setIncidentTime(reportDetails.getIncidentTime());
//        report.setDescription(reportDetails.getDescription());
//        report.setImageUrl(reportDetails.getImageUrl());
//        report.setImageName(reportDetails.getImageName());
//        report.setAddress(reportDetails.getAddress());
//        report.setLatitude(reportDetails.getLatitude());
//        report.setLongitude(reportDetails.getLongitude());
//        report.setTrappedPeople(reportDetails.isTrappedPeople());
//        report.setInjuries(reportDetails.isInjuries());
//        report.setExplosion(reportDetails.isExplosion());
//        report.setSpreading(reportDetails.isSpreading());
//        report.setStatus(reportDetails.getStatus());
//
//        FireIncidentReport updatedReport = repository.save(report);
//        return ResponseEntity.ok(updatedReport);
//    }
//
//    // Delete a report
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteReport(@PathVariable Long id) {
//        Optional<FireIncidentReport> optionalReport = repository.findById(id);
//        if (!optionalReport.isPresent()) {
//            return ResponseEntity.notFound().build();
//        }
//        repository.deleteById(id);
//        return ResponseEntity.noContent().build();
//    }
//}






// na kutuma pichaaaaaa




//// BDA
package com.example.fire_incident.controller;

import com.example.fire_incident.Repository.FireIncidentReportRepository;
import com.example.fire_incident.model.FireIncidentReport;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/fire-incidents")
@CrossOrigin(
        origins = "*",
        allowedHeaders = "*",
        methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS}
)
public class FireIncidentReportController {

    @Autowired
    private FireIncidentReportRepository repository;

    // ================== Upload report with optional image ==================
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadReport(
            @RequestPart("reportData") String reportData,
            @RequestPart(value = "file", required = false) MultipartFile file) {

        try {
            // Convert JSON string to object
            ObjectMapper mapper = new ObjectMapper();
            FireIncidentReport report = mapper.readValue(reportData, FireIncidentReport.class);

            // If a file is included, save it
            if (file != null && !file.isEmpty()) {
                String filename = System.currentTimeMillis() + "_" + file.getOriginalFilename();

                // Save inside a user folder
                String uploadDir = System.getProperty("user.home") + File.separator + "FireIncidentUploads" + File.separator;
                File dir = new File(uploadDir);
                if (!dir.exists()) {
                    dir.mkdirs();
                }

                Path filePath = Paths.get(uploadDir + filename);
                Files.write(filePath, file.getBytes());

                // Save file info in DB
                report.setImageName(filename);
                report.setImageUrl("/uploads/" + filename); // Will be mapped in WebConfig
            }

            FireIncidentReport savedReport = repository.save(report);
            return ResponseEntity.ok(savedReport);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error: " + e.getMessage());
        }
    }

    // Get all reports
    @GetMapping
    public List<FireIncidentReport> getAllReports() {
        return repository.findAll();
    }

    // Get one report by id
    @GetMapping("/{id}")
    public ResponseEntity<FireIncidentReport> getReportById(@PathVariable Long id) {
        Optional<FireIncidentReport> report = repository.findById(id);
        return report.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Create a new report (JSON only, without file)
    @PostMapping
    public FireIncidentReport createReport(@RequestBody FireIncidentReport report) {
        return repository.save(report);
    }

    // Update a report
    @Autowired
    private FireIncidentReportRepository fireIncidentReportRepository;

    //
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(
            @PathVariable Long incidentId,
            @RequestParam String role,
            @RequestParam String status) {

        FireIncidentReport incident = fireIncidentReportRepository.findById(incidentId)
                .orElseThrow(() -> new RuntimeException("Incident not found"));

        switch (role.toLowerCase()) {
            case "fire":
                incident.setFireStatus(status);
                break;
            case "police":
                incident.setPoliceStatus(status);
                break;
            case "hospital":
                incident.setHospitalStatus(status);
                break;
            default:
                return ResponseEntity.badRequest().body("Invalid role");
        }

        fireIncidentReportRepository.save(incident);
        return ResponseEntity.ok(incident);
    }

    // Delete a report
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteReport(@PathVariable Long id) {
        try {
            FireIncidentReport incident = repository.findById(id)
                    .orElse(null);

            if (incident == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Incident with ID " + id + " not found");
            }

            // Ruhusu kufuta tu kama bado iko Pending
            if (incident.getFireStatus() != null &&
                    !incident.getFireStatus().equalsIgnoreCase("Pending")) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Only Pending incidents can be deleted. Current status: " + incident.getFireStatus());
            }

            // Kwanza futa records zinazohusiana kama zipo (ili kuepuka FK constraint)
            // mfano: fireReportsRepository.deleteByIncidentId(id);

            repository.deleteById(id);

            return ResponseEntity.ok("Pending incident deleted successfully!");

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error deleting incident: " + e.getMessage());
        }
    }





}




    // Update status
//    @PutMapping("/{id}/status")
//    public ResponseEntity<?> updateStatus(
//            @PathVariable("id") Long incidentId,   // fix
//            @RequestParam String role,
//            @RequestParam String status) {
//
//        FireIncidentReport incident = fireIncidentReportRepository.findById(incidentId)
//                .orElseThrow(() -> new RuntimeException("Incident not found"));
//
//        switch (role.toLowerCase()) {
//            case "fire":
//                incident.setFireStatus(status);
//                break;
//            case "police":
//                incident.setPoliceStatus(status);
//                break;
//            case "hospital":
//                incident.setHospitalStatus(status);
//                break;
//            default:
//                return ResponseEntity.badRequest().body("Invalid role");
//        }
//
//        fireIncidentReportRepository.save(incident);
//        return ResponseEntity.ok(incident);
//    }
//
//    // Delete an incident
//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> deleteIncident(@PathVariable("id") Long id) {
//        return fireIncidentReportRepository.findById(id).map(incident -> {
//            fireIncidentReportRepository.delete(incident);
//            return ResponseEntity.ok().build();
//        }).orElse(ResponseEntity.notFound().build());
//    }


    //YAKURUDISHA MATUKIO YA USER ALIYELOGIN


//    @GetMapping("/incidents/user/{username}")
//    public List<FireIncidentReport> getUserIncidents(@PathVariable String username) {
//        return fireIncidentReportRepository.findByCitizenUsername(username);
//    }









































////UPDATED
//package com.example.fire_incident.controller;
//
//import com.example.fire_incident.Repository.FireIncidentReportRepository;
//import com.example.fire_incident.model.FireIncidentReport;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.File;
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.nio.file.Paths;
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;
//
//@RestController
//@RequestMapping("/api/fire-incidents")
//@CrossOrigin(origins = "*") // Ruhusu requests kutoka frontend (React, n.k.)
//public class FireIncidentReportController {
//
//    @Autowired
//    private FireIncidentReportRepository repository;
//
//    // =================================================================
//    // Endpoint 1: Ku-upload Ripoti Mpya na Picha (Multipart)
//    // =================================================================
//    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//    public ResponseEntity<?> uploadReport(
//            @RequestPart("reportData") String reportData,
//            @RequestPart(value = "file", required = false) MultipartFile file) {
//
//        try {
//            ObjectMapper mapper = new ObjectMapper();
//            FireIncidentReport report = mapper.readValue(reportData, FireIncidentReport.class);
//
//            if (file != null && !file.isEmpty()) {
//                String filename = System.currentTimeMillis() + "_" + file.getOriginalFilename();
//                String uploadDir = System.getProperty("user.home") + File.separator + "FireIncidentUploads" + File.separator;
//                File dir = new File(uploadDir);
//                if (!dir.exists()) {
//                    dir.mkdirs();
//                }
//
//                Path filePath = Paths.get(uploadDir + filename);
//                Files.write(filePath, file.getBytes());
//
//                report.setImageName(filename);
//                report.setImageUrl("/uploads/" + filename);
//            }
//
//            FireIncidentReport savedReport = repository.save(report);
//            return ResponseEntity.ok(savedReport);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body("Error: " + e.getMessage());
//        }
//    }
//
//    // =================================================================
//    // Endpoint 2: Kubadilisha Status ya Tukio (PATCH)
//    // =================================================================
//    @PatchMapping("/{id}/status")
//    public ResponseEntity<?> updateStatus(
//            @PathVariable Long id,
//            @RequestBody Map<String, String> statusUpdate) {
//
//        Optional<FireIncidentReport> incidentOptional = repository.findById(id);
//
//        if (incidentOptional.isEmpty()) {
//            return ResponseEntity.notFound().build();
//        }
//
//        FireIncidentReport incident = incidentOptional.get();
//        String role = statusUpdate.get("role");
//        String newStatus = statusUpdate.get("status");
//
//        if (role == null || newStatus == null) {
//            return ResponseEntity.badRequest().body("Role and status are required.");
//        }
//
//        switch (role.toLowerCase()) {
//            case "fire":
//                incident.setFireStatus(newStatus);
//                break;
//            case "police":
//                incident.setPoliceStatus(newStatus);
//                break;
//            case "hospital":
//                incident.setHospitalStatus(newStatus);
//                break;
//            default:
//                return ResponseEntity.badRequest().body("Invalid role provided.");
//        }
//
//        repository.save(incident);
//        return ResponseEntity.ok(incident);
//    }
//
//    // =================================================================
//    // Endpoint 3: Kupata Ripoti Zote (GET)
//    // =================================================================
//    @GetMapping
//    public List<FireIncidentReport> getAllReports() {
//        return repository.findAll();
//    }
//
//    // =================================================================
//    // Endpoint 4: Kupata Ripoti Moja kwa ID (GET)
//    // =================================================================
//    @GetMapping("/{id}")
//    public ResponseEntity<FireIncidentReport> getReportById(@PathVariable Long id) {
//        Optional<FireIncidentReport> report = repository.findById(id);
//        return report.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
//    }
//
//    // =================================================================
//    // Endpoint 5: Kufuta Ripoti (DELETE)
//    // =================================================================
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteReport(@PathVariable Long id) {
//        Optional<FireIncidentReport> optionalReport = repository.findById(id);
//        if (!optionalReport.isPresent()) {
//            return ResponseEntity.notFound().build();
//        }
//        repository.deleteById(id);
//        return ResponseEntity.noContent().build();
//    }
//}
