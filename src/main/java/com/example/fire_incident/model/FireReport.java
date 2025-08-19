//package com.example.fire_incident.model;
//
//import jakarta.persistence.*;
//import java.time.LocalDate;
//
//@Entity
//@Table(name = "fire_reports")
//public class FireReport {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long reportId;
//
////    @Id
////    @GeneratedValue(strategy = GenerationType.IDENTITY)
////    @Column(name = "incident_id")
////    private Long incidentId;
//
//
//    private String status; // Pending, Reported, Completed.
//    private LocalDate incidentDate;
//    private String callTime;
//    private String arrivalTime;
//    private String controlTime;
//    private String departureTime;
//
//    private String region;
//    private String district;
//    private String ward;
//    private String location;
//
//    private String fullName;
//    private String contact;
//    private String incidentType;
//    private String suspectedCause;
//    private String fireClassification;
//
//    private String fireVehicles;
//    private Integer personnelCount;
//    private String equipmentUsed;
//    private String waterSource;
//
//    private String actionsTaken;
//    private Integer injuries;
//    private Integer fatalities;
//    private String hospitalReferral;
//    private String damageDescription;
//    private Double estimatedLoss;
//    private String propertySaved;
//    private String witnessStatement;
//    private String recommendations;
//
//    private String officerSignatureName;
//    private LocalDate signatureDate;
//
//    // Getter & Setter
//    public Long getReportId() { return reportId; }
//    public void setReportId(Long reportId) { this.reportId = reportId; }
//
//    public LocalDate getIncidentDate() { return incidentDate; }
//    public void setIncidentDate(LocalDate incidentDate) { this.incidentDate = incidentDate; }
//
//    public String getCallTime() { return callTime; }
//    public void setCallTime(String callTime) { this.callTime = callTime; }
//
//    public String getArrivalTime() { return arrivalTime; }
//    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
//
//    public String getControlTime() { return controlTime; }
//    public void setControlTime(String controlTime) { this.controlTime = controlTime; }
//
//    public String getDepartureTime() { return departureTime; }
//    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
//
//    public String getRegion() { return region; }
//    public void setRegion(String region) { this.region = region; }
//
//    public String getDistrict() { return district; }
//    public void setDistrict(String district) { this.district = district; }
//
//    public String getWard() { return ward; }
//    public void setWard(String ward) { this.ward = ward; }
//
//    public String getLocation() { return location; }
//    public void setLocation(String location) { this.location = location; }
//
//    public String getFullName() { return fullName; }
//    public void setFullName(String fullName) { this.fullName = fullName; }
//
//    public String getContact() { return contact; }
//    public void setContact(String contact) { this.contact = contact; }
//
//    public String getIncidentType() { return incidentType; }
//    public void setIncidentType(String incidentType) { this.incidentType = incidentType; }
//
//    public String getSuspectedCause() { return suspectedCause; }
//    public void setSuspectedCause(String suspectedCause) { this.suspectedCause = suspectedCause; }
//
//    public String getFireClassification() { return fireClassification; }
//    public void setFireClassification(String fireClassification) { this.fireClassification = fireClassification; }
//
//    public String getFireVehicles() { return fireVehicles; }
//    public void setFireVehicles(String fireVehicles) { this.fireVehicles = fireVehicles; }
//
//    public Integer getPersonnelCount() { return personnelCount; }
//    public void setPersonnelCount(Integer personnelCount) { this.personnelCount = personnelCount; }
//
//    public String getEquipmentUsed() { return equipmentUsed; }
//    public void setEquipmentUsed(String equipmentUsed) { this.equipmentUsed = equipmentUsed; }
//
//    public String getWaterSource() { return waterSource; }
//    public void setWaterSource(String waterSource) { this.waterSource = waterSource; }
//
//    public String getActionsTaken() { return actionsTaken; }
//    public void setActionsTaken(String actionsTaken) { this.actionsTaken = actionsTaken; }
//
//    public Integer getInjuries() { return injuries; }
//    public void setInjuries(Integer injuries) { this.injuries = injuries; }
//
//    public Integer getFatalities() { return fatalities; }
//    public void setFatalities(Integer fatalities) { this.fatalities = fatalities; }
//
//    public String getHospitalReferral() { return hospitalReferral; }
//    public void setHospitalReferral(String hospitalReferral) { this.hospitalReferral = hospitalReferral; }
//
//    public String getDamageDescription() { return damageDescription; }
//    public void setDamageDescription(String damageDescription) { this.damageDescription = damageDescription; }
//
//    public Double getEstimatedLoss() { return estimatedLoss; }
//    public void setEstimatedLoss(Double estimatedLoss) { this.estimatedLoss = estimatedLoss; }
//
//    public String getPropertySaved() { return propertySaved; }
//    public void setPropertySaved(String propertySaved) { this.propertySaved = propertySaved; }
//
//    public String getWitnessStatement() { return witnessStatement; }
//    public void setWitnessStatement(String witnessStatement) { this.witnessStatement = witnessStatement; }
//
//    public String getRecommendations() { return recommendations; }
//    public void setRecommendations(String recommendations) { this.recommendations = recommendations; }
//
//    public String getOfficerSignatureName() { return officerSignatureName; }
//    public void setOfficerSignatureName(String officerSignatureName) { this.officerSignatureName = officerSignatureName; }
//
//    public LocalDate getSignatureDate() { return signatureDate; }
//    public void setSignatureDate(LocalDate signatureDate) { this.signatureDate = signatureDate; }
//
////    public Long getIncidentId() {
////        return incidentId;
////    }
////
////    public void setIncidentId(Long incidentId) {
////        this.incidentId = incidentId;
////    }
//
//    public String getStatus() {
//        return status;
//    }
//
//    public void setStatus(String status) {
//        this.status = status;
//    }
//}




//new versionnnnnnnnnn





package com.example.fire_incident.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "fire_reports")
public class FireReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reportId;

    private String status; // Pending, Reported, Completed.
    private LocalDate incidentDate;
    private String callTime;
    private String arrivalTime;
    private String controlTime;
    private String departureTime;

    private String region;
    private String district;
    private String ward;
    private String location;

    private String fullName;
    private String contact;
    private String incidentType;
    private String suspectedCause;
    private String fireClassification;

    private String fireVehicles;
    private Integer personnelCount;
    private String equipmentUsed;
    private String waterSource;

    private String actionsTaken;
    private Integer injuries;
    private Integer fatalities;
    private String hospitalReferral;
    private String damageDescription;
    private Double estimatedLoss;
    private String propertySaved;
    private String witnessStatement;
    private String recommendations;

    private String officerSignatureName;
    private LocalDate signatureDate;

    // Reference to FireIncidentReport (ManyToOne relationship)
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "incident_id")  // Foreign key column in fire_reports table

    @ManyToOne
    @JoinColumn(name = "incident_id")
    @JsonBackReference
    private FireIncidentReport fireIncident;

    // Getters and Setters

    public Long getReportId() {
        return reportId;
    }
    public void setReportId(Long reportId) {
        this.reportId = reportId;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getIncidentDate() {
        return incidentDate;
    }
    public void setIncidentDate(LocalDate incidentDate) {
        this.incidentDate = incidentDate;
    }

    public String getCallTime() {
        return callTime;
    }
    public void setCallTime(String callTime) {
        this.callTime = callTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }
    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public String getControlTime() {
        return controlTime;
    }
    public void setControlTime(String controlTime) {
        this.controlTime = controlTime;
    }

    public String getDepartureTime() {
        return departureTime;
    }
    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public String getRegion() {
        return region;
    }
    public void setRegion(String region) {
        this.region = region;
    }

    public String getDistrict() {
        return district;
    }
    public void setDistrict(String district) {
        this.district = district;
    }

    public String getWard() {
        return ward;
    }
    public void setWard(String ward) {
        this.ward = ward;
    }

    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }

    public String getFullName() {
        return fullName;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getContact() {
        return contact;
    }
    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getIncidentType() {
        return incidentType;
    }
    public void setIncidentType(String incidentType) {
        this.incidentType = incidentType;
    }

    public String getSuspectedCause() {
        return suspectedCause;
    }
    public void setSuspectedCause(String suspectedCause) {
        this.suspectedCause = suspectedCause;
    }

    public String getFireClassification() {
        return fireClassification;
    }
    public void setFireClassification(String fireClassification) {
        this.fireClassification = fireClassification;
    }

    public String getFireVehicles() {
        return fireVehicles;
    }
    public void setFireVehicles(String fireVehicles) {
        this.fireVehicles = fireVehicles;
    }

    public Integer getPersonnelCount() {
        return personnelCount;
    }
    public void setPersonnelCount(Integer personnelCount) {
        this.personnelCount = personnelCount;
    }

    public String getEquipmentUsed() {
        return equipmentUsed;
    }
    public void setEquipmentUsed(String equipmentUsed) {
        this.equipmentUsed = equipmentUsed;
    }

    public String getWaterSource() {
        return waterSource;
    }
    public void setWaterSource(String waterSource) {
        this.waterSource = waterSource;
    }

    public String getActionsTaken() {
        return actionsTaken;
    }
    public void setActionsTaken(String actionsTaken) {
        this.actionsTaken = actionsTaken;
    }

    public Integer getInjuries() {
        return injuries;
    }
    public void setInjuries(Integer injuries) {
        this.injuries = injuries;
    }

    public Integer getFatalities() {
        return fatalities;
    }
    public void setFatalities(Integer fatalities) {
        this.fatalities = fatalities;
    }

    public String getHospitalReferral() {
        return hospitalReferral;
    }
    public void setHospitalReferral(String hospitalReferral) {
        this.hospitalReferral = hospitalReferral;
    }

    public String getDamageDescription() {
        return damageDescription;
    }
    public void setDamageDescription(String damageDescription) {
        this.damageDescription = damageDescription;
    }

    public Double getEstimatedLoss() {
        return estimatedLoss;
    }
    public void setEstimatedLoss(Double estimatedLoss) {
        this.estimatedLoss = estimatedLoss;
    }

    public String getPropertySaved() {
        return propertySaved;
    }
    public void setPropertySaved(String propertySaved) {
        this.propertySaved = propertySaved;
    }

    public String getWitnessStatement() {
        return witnessStatement;
    }
    public void setWitnessStatement(String witnessStatement) {
        this.witnessStatement = witnessStatement;
    }

    public String getRecommendations() {
        return recommendations;
    }
    public void setRecommendations(String recommendations) {
        this.recommendations = recommendations;
    }

    public String getOfficerSignatureName() {
        return officerSignatureName;
    }
    public void setOfficerSignatureName(String officerSignatureName) {
        this.officerSignatureName = officerSignatureName;
    }

    public LocalDate getSignatureDate() {
        return signatureDate;
    }
    public void setSignatureDate(LocalDate signatureDate) {
        this.signatureDate = signatureDate;
    }

    public FireIncidentReport getFireIncident() {
        return fireIncident;
    }
    public void setFireIncident(FireIncidentReport fireIncident) {
        this.fireIncident = fireIncident;
    }
}
