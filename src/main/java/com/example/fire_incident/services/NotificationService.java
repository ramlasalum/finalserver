//package com.example.fire_incident.services;
//
//import com.example.fire_incident.Repository.NotificationRepository;
//import com.example.fire_incident.model.Notification;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//@Service
//public class NotificationService {
//
//    @Autowired
//    private NotificationRepository notificationRepository;
//
//    // Create a single notification
//    public Notification createNotification(String sender, String recipient, String message, Long incidentId) {
//        Notification notification = new Notification();
//        notification.setSenderRole(sender);
//        notification.setRecipientRole(recipient);
//        notification.setMessage(message);
//        notification.setIncidentId(incidentId);
//        return notificationRepository.save(notification);
//    }
//
//    // Automatically notify Fire, Police, Admin when Citizen reports new incident
//    public void notifyNewIncidentToStations(Long incidentId, String location) {
//        String msg = "New fire incident reported at " + location;
//        createNotification("Citizen", "fire", msg, incidentId);
//        createNotification("Citizen", "police", msg, incidentId);
//        createNotification("Citizen", "admin", msg, incidentId);
//    }
//
//    // Automatically notify Citizen when Fire or Police views the incident
//    public void notifyCitizenIncidentReceived(Long incidentId, String station) {
//        String msg = station + " has received your fire report (Incident #" + incidentId + ")";
//        createNotification(station, "citizen", msg, incidentId);
//    }
//}
//
//
//
////
////
////package com.example.fire_incident.services;
////
////import com.example.fire_incident.Repository.FireIncidentReportRepository;
////import com.example.fire_incident.Repository.NotificationRepository;
////import com.example.fire_incident.model.FireIncidentReport;
////import com.example.fire_incident.model.Notification;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.stereotype.Service;
////
////@Service
////public class NotificationService {
////
////    @Autowired
////    private NotificationRepository notificationRepository;
////
////    @Autowired
////    private FireIncidentReportRepository fireIncidentReportRepository;
////
////    // Overload 1: General (kwa Fire/Police/Admin) — hawahitaji recipientId maalum
////    public Notification createNotification(String sender, String recipientRole, String message, Long incidentId) {
////        Notification n = new Notification();
////        n.setSenderRole(sender);
////        n.setRecipientRole(recipientRole);
////        n.setMessage(message);
////        n.setIncidentId(incidentId);
////        return notificationRepository.save(n);
////    }
////
////    // Overload 2: With recipientId (hasa kwa Citizen)
////    public Notification createNotification(String sender, String recipientRole, String message,
////                                           Long incidentId, Long recipientId) {
////        Notification n = new Notification();
////        n.setSenderRole(sender);
////        n.setRecipientRole(recipientRole);
////        n.setRecipientId(recipientId); // Citizen.getId()
////        n.setMessage(message);
////        n.setIncidentId(incidentId);
////        return notificationRepository.save(n);
////    }
////
////    // Citizen anaripoti — tujulishe Fire/Police/Admin
////    public void notifyNewIncidentToStations(Long incidentId, String location) {
////        String msg = "New fire incident reported at " + location;
////        createNotification("citizen", "fire", msg, incidentId);
////        createNotification("citizen", "police", msg, incidentId);
////        createNotification("citizen", "admin", msg, incidentId);
////    }
////
////    // Fire/Police waki-view/acknowledge tukio — mjulishe Citizen husika
////    public void notifyCitizenIncidentReceived(Long incidentId, String station) {
////        FireIncidentReport incident = fireIncidentReportRepository.findById(incidentId)
////                .orElseThrow(() -> new IllegalArgumentException("Incident not found: " + incidentId));
////
////        Long citizenId = (incident.getCitizen() != null) ? incident.getCitizen().getId() : null;
////        if (citizenId != null) {
////            String msg = station + " has received your fire report (Incident #" + incidentId + ")";
////            createNotification(station.toLowerCase(), "citizen", msg, incidentId, citizenId);
////        }
////    }
////
////    // Status imebadilika (In Progress / Resolved) — mjulishe Citizen
////    public void notifyCitizenStatusUpdate(Long incidentId, String status, String byRole) {
////        FireIncidentReport incident = fireIncidentReportRepository.findById(incidentId)
////                .orElseThrow(() -> new IllegalArgumentException("Incident not found: " + incidentId));
////
////        Long citizenId = (incident.getCitizen() != null) ? incident.getCitizen().getId() : null;
////        if (citizenId != null) {
////            String msg = "Your incident (#" + incidentId + ") status changed to " + status + " by " + byRole;
////            createNotification(byRole.toLowerCase(), "citizen", msg, incidentId, citizenId);
////        }
////    }
////}
