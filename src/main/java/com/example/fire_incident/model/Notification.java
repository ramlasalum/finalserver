//
//package com.example.fire_incident.model;
//import jakarta.persistence.*;
//import java.time.LocalDateTime;
//
//@Entity
//public class Notification {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long notificationId;  // renamed
//
//    private String message;
//    private boolean readStatus = false;
//    private LocalDateTime createdAt = LocalDateTime.now();
//
//    private String senderRole;    // Citizen, Fire, Police, Admin
//    private String recipientRole; // Fire, Police, Admin, Citizen
//    private Long incidentId;      // Reference to FireIncident
//
//    // Getters & Setters
//    public Long getNotificationId() { return notificationId; }
//    public void setNotificationId(Long notificationId) { this.notificationId = notificationId; }
//
//    public String getMessage() { return message; }
//    public void setMessage(String message) { this.message = message; }
//
//    public boolean isReadStatus() { return readStatus; }
//    public void setReadStatus(boolean readStatus) { this.readStatus = readStatus; }
//
//    public LocalDateTime getCreatedAt() { return createdAt; }
//    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
//
//    public String getSenderRole() { return senderRole; }
//    public void setSenderRole(String senderRole) { this.senderRole = senderRole; }
//
//    public String getRecipientRole() { return recipientRole; }
//    public void setRecipientRole(String recipientRole) { this.recipientRole = recipientRole; }
//
//    public Long getIncidentId() { return incidentId; }
//    public void setIncidentId(Long incidentId) { this.incidentId = incidentId; }
//}
//
//
////
////package com.example.fire_incident.model;
////
////import jakarta.persistence.*;
////import java.time.LocalDateTime;
////
////@Entity
////public class Notification {
////
////    @Id
////    @GeneratedValue(strategy = GenerationType.IDENTITY)
////    private Long notificationId;
////
////    private String message;
////    private boolean readStatus = false;
////    private LocalDateTime createdAt = LocalDateTime.now();
////
////    private String senderRole;      // Citizen, fire, police, admin
////    private String recipientRole;   // fire, police, admin, citizen
////    private Long recipientId;       // <<— ID ya mpokeaji (kwa citizen: citizen.getId())
////
////    private Long incidentId;        // Reference to FireIncident
////
////    // Getters & Setters
////    public Long getNotificationId() { return notificationId; }
////    public void setNotificationId(Long notificationId) { this.notificationId = notificationId; }
////
////    public String getMessage() { return message; }
////    public void setMessage(String message) { this.message = message; }
////
////    public boolean isReadStatus() { return readStatus; }
////    public void setReadStatus(boolean readStatus) { this.readStatus = readStatus; }
////
////    public LocalDateTime getCreatedAt() { return createdAt; }
////    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
////
////    public String getSenderRole() { return senderRole; }
////    public void setSenderRole(String senderRole) { this.senderRole = senderRole; }
////
////    public String getRecipientRole() { return recipientRole; }
////    public void setRecipientRole(String recipientRole) { this.recipientRole = recipientRole; }
////
////    public Long getRecipientId() { return recipientId; }
////    public void setRecipientId(Long recipientId) { this.recipientId = recipientId; }
////
////    public Long getIncidentId() { return incidentId; }
////    public void setIncidentId(Long incidentId) { this.incidentId = incidentId; }
////}
