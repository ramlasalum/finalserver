//package com.example.fire_incident.model;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "incident_response")
//public class IncidentResponse {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    // Tukio husika
//    private Long incidentId;
//
//    // Station-specific IDs (nullable, station itatumia id yake tu)
//    private Long fireId;
//    private Long policeId;
//    private Long hospId;
//
//    // Station type (FIRE, POLICE, HOSPITAL)
//    private String stationType;
//
//    // Status ya tukio kwa station ile ile (PENDING, APPROVED, RESOLVED)
//    private String status = "PENDING";
//
//    // Report ya station husika
//    @Column(columnDefinition = "TEXT")
//    private String reportText;
//
//    // --------------------- CONSTRUCTORS ---------------------
//    public IncidentResponse() {}
//
//    public IncidentResponse(Long incidentId, Long fireId, Long policeId, Long hospId, String stationType) {
//        this.incidentId = incidentId;
//        this.fireId = fireId;
//        this.policeId = policeId;
//        this.hospId = hospId;
//        this.stationType = stationType;
//        this.status = "PENDING";
//    }
//
//    // --------------------- GETTERS ---------------------
//    public Long getId() {
//        return id;
//    }
//
//    public Long getIncidentId() {
//        return incidentId;
//    }
//
//    public Long getFireId() {
//        return fireId;
//    }
//
//    public Long getPoliceId() {
//        return policeId;
//    }
//
//    public Long getHospId() {
//        return hospId;
//    }
//
//    public String getStationType() {
//        return stationType;
//    }
//
//    public String getStatus() {
//        return status;
//    }
//
//    public String getReportText() {
//        return reportText;
//    }
//
//    // --------------------- SETTERS ---------------------
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public void setIncidentId(Long incidentId) {
//        this.incidentId = incidentId;
//    }
//
//    public void setFireId(Long fireId) {
//        this.fireId = fireId;
//    }
//
//    public void setPoliceId(Long policeId) {
//        this.policeId = policeId;
//    }
//
//    public void setHospId(Long hospId) {
//        this.hospId = hospId;
//    }
//
//    public void setStationType(String stationType) {
//        this.stationType = stationType;
//    }
//
//    public void setStatus(String status) {
//        this.status = status;
//    }
//
//    public void setReportText(String reportText) {
//        this.reportText = reportText;
//    }
//
//    // --------------------- UTILITY METHODS ---------------------
//    public Long getStationId() {
//        if ("FIRE".equalsIgnoreCase(stationType)) return fireId;
//        if ("POLICE".equalsIgnoreCase(stationType)) return policeId;
//        if ("HOSPITAL".equalsIgnoreCase(stationType)) return hospId;
//        return null;
//    }
//}
