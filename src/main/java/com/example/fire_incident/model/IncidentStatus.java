//package com.example.fire_incident.model;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "incident_status")
//public class IncidentStatus {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @ManyToOne
//    @JoinColumn(name = "incident_id")
//    private FireIncidentReport incident;
//
//    @ManyToOne
//    @JoinColumn(name = "fire_station_id")
//    private FireStation fireStation;
//
//    @ManyToOne
//    @JoinColumn(name = "police_station_id")
//    private PoliceStation policeStation;
//
//    @ManyToOne
//    @JoinColumn(name = "hospital_id")
//    private Hospital hospital;
//
//    private String status = "PENDING"; // PENDING, ACCEPTED, DECLINED
//
//    // --------------------- CONSTRUCTORS ---------------------
//    public IncidentStatus() {}
//
//    // --------------------- GETTERS ---------------------
//    public Long getId() {
//        return id;
//    }
//
//    public FireIncidentReport getIncident() {
//        return incident;
//    }
//
//    public FireStation getFireStation() {
//        return fireStation;
//    }
//
//    public PoliceStation getPoliceStation() {
//        return policeStation;
//    }
//
//    public Hospital getHospital() {
//        return hospital;
//    }
//
//    public String getStatus() {
//        return status;
//    }
//
//    // --------------------- SETTERS ---------------------
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public void setIncident(FireIncidentReport incident) {
//        this.incident = incident;
//    }
//
//    public void setFireStation(FireStation fireStation) {
//        this.fireStation = fireStation;
//    }
//
//    public void setPoliceStation(PoliceStation policeStation) {
//        this.policeStation = policeStation;
//    }
//
//    public void setHospital(Hospital hospital) {
//        this.hospital = hospital;
//    }
//
//    public void setStatus(String status) {
//        this.status = status;
//    }
//
//    // --------------------- UTILITY METHODS ---------------------
//    // Pata aina ya station (FIRE, POLICE, HOSPITAL)
//    public String getStationType() {
//        if (fireStation != null) return "FIRE";
//        if (policeStation != null) return "POLICE";
//        if (hospital != null) return "HOSPITAL";
//        return null;
//    }
//
//    // Pata ID ya station (kwa kutumia fireId/policeId/hospId)
//    public Long getStationId() {
//        if (fireStation != null) return fireStation.getFireId();
//        if (policeStation != null) return policeStation.getPoliceId();
//        if (hospital != null) return hospital.getHospId();
//        return null;
//    }
//}