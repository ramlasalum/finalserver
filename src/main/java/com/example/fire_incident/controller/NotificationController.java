//package com.example.fire_incident.controller;
//
//import com.example.fire_incident.model.Notification;
//import com.example.fire_incident.Repository.NotificationRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/notifications")
//@CrossOrigin(origins = "*")
//public class NotificationController {
//
//    @Autowired
//    private NotificationRepository notificationRepository;
//
//    // Admin notifications
//    @GetMapping("/admin")
//    public List<Notification> getAdminNotifications() {
//        return notificationRepository.findByRecipientRole("admin");
//    }
//
//    // Police notifications
//    @GetMapping("/police")
//    public List<Notification> getPoliceNotifications() {
//        return notificationRepository.findByRecipientRole("police");
//    }
//
//    // Fire notifications
//    @GetMapping("/fire")
//    public List<Notification> getFireNotifications() {
//        return notificationRepository.findByRecipientRole("fire");
//    }
//
//    // Citizen notifications (pass citizenId if needed)
//    @GetMapping("/citizen")
//    public List<Notification> getCitizenNotifications() {
//        return notificationRepository.findByRecipientRole("citizen");
//    }
//}
//
//
//
//
////
////package com.example.fire_incident.controller;
////
////import com.example.fire_incident.model.Notification;
////import com.example.fire_incident.Repository.NotificationRepository;
////import com.example.fire_incident.services.NotificationService;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.http.ResponseEntity;
////import org.springframework.web.bind.annotation.*;
////
////import java.util.List;
////
////@RestController
////@RequestMapping("/api/notifications")
////@CrossOrigin(origins = "*")
////public class NotificationController {
////
////    @Autowired
////    private NotificationRepository notificationRepository;
////
////    @GetMapping("/admin")
////    public List<Notification> getAdminNotifications() {
////        return notificationRepository.findByRecipientRole("admin");
////    }
////
////    @GetMapping("/police")
////    public List<Notification> getPoliceNotifications() {
////        return notificationRepository.findByRecipientRole("police");
////    }
////
////    @GetMapping("/fire")
////    public List<Notification> getFireNotifications() {
////        return notificationRepository.findByRecipientRole("fire");
////    }
////
////    // BADALA YA /citizen (ambayo inamrudishia kila citizen),
////    // tumia /citizen/{citizenId} ili kurudisha za citizen mmoja tu.
////    @GetMapping("/citizen/{citizenId}")
////    public List<Notification> getCitizenNotifications(@PathVariable Long citizenId) {
////        return notificationRepository
////                .findByRecipientRoleAndRecipientIdOrderByCreatedAtDesc("citizen", citizenId);
////    }
////    @Autowired
////    private NotificationService notificationService;
////
////    @PostMapping("/incident")
////    public ResponseEntity<?> sendIncidentNotification(@RequestParam Long incidentId,
////                                                      @RequestParam String location) {
////        notificationService.notifyNewIncidentToStations(incidentId, location);
////        return ResponseEntity.ok("Notifications sent!");
////    }
////}
////
