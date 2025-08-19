//package com.example.fire_incident.model;
//
//import jakarta.persistence.*;
//import java.time.LocalDateTime;
//
//@Entity
//public class IncidentResult {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String teamLeader;
//    private int firefighterCount;
//    private String identityNumbers;
//    private LocalDateTime arrivalTime;
//    private LocalDateTime returnTime;
//    private String exactAddress;
//    private String incidentNature;
//    private String incidentCause;
//    private String actionsTaken;
//    private String equipmentUsed;
//    private int vehicleCount;
//    private String challenges;
//    private int injuredCount;
//    private int deathCount;
//    private int rescuedCount;
//    private String victimNames;
//    private String damagedProperty;
//    private String lostVehicles;
//    private String damageValue;
//    private String communityFeedback;
//    private String policeFeedback;
//    private String suggestions;
//    private String remarks;
//    private LocalDateTime reportDate;
//
//    @ManyToOne
//    @JoinColumn(name = "incident_id")
//    private FireIncident incident;
//
//    // Getters and Setters
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getTeamLeader() {
//        return teamLeader;
//    }
//
//    public void setTeamLeader(String teamLeader) {
//        this.teamLeader = teamLeader;
//    }
//
//    public int getFirefighterCount() {
//        return firefighterCount;
//    }
//
//    public void setFirefighterCount(int firefighterCount) {
//        this.firefighterCount = firefighterCount;
//    }
//
//    public String getIdentityNumbers() {
//        return identityNumbers;
//    }
//
//    public void setIdentityNumbers(String identityNumbers) {
//        this.identityNumbers = identityNumbers;
//    }
//
//    public LocalDateTime getArrivalTime() {
//        return arrivalTime;
//    }
//
//    public void setArrivalTime(LocalDateTime arrivalTime) {
//        this.arrivalTime = arrivalTime;
//    }
//
//    public LocalDateTime getReturnTime() {
//        return returnTime;
//    }
//
//    public void setReturnTime(LocalDateTime returnTime) {
//        this.returnTime = returnTime;
//    }
//
//    public String getExactAddress() {
//        return exactAddress;
//    }
//
//    public void setExactAddress(String exactAddress) {
//        this.exactAddress = exactAddress;
//    }
//
//    public String getIncidentNature() {
//        return incidentNature;
//    }
//
//    public void setIncidentNature(String incidentNature) {
//        this.incidentNature = incidentNature;
//    }
//
//    public String getIncidentCause() {
//        return incidentCause;
//    }
//
//    public void setIncidentCause(String incidentCause) {
//        this.incidentCause = incidentCause;
//    }
//
//    public String getActionsTaken() {
//        return actionsTaken;
//    }
//
//    public void setActionsTaken(String actionsTaken) {
//        this.actionsTaken = actionsTaken;
//    }
//
//    public String getEquipmentUsed() {
//        return equipmentUsed;
//    }
//
//    public void setEquipmentUsed(String equipmentUsed) {
//        this.equipmentUsed = equipmentUsed;
//    }
//
//    public int getVehicleCount() {
//        return vehicleCount;
//    }
//
//    public void setVehicleCount(int vehicleCount) {
//        this.vehicleCount = vehicleCount;
//    }
//
//    public String getChallenges() {
//        return challenges;
//    }
//
//    public void setChallenges(String challenges) {
//        this.challenges = challenges;
//    }
//
//    public int getInjuredCount() {
//        return injuredCount;
//    }
//
//    public void setInjuredCount(int injuredCount) {
//        this.injuredCount = injuredCount;
//    }
//
//    public int getDeathCount() {
//        return deathCount;
//    }
//
//    public void setDeathCount(int deathCount) {
//        this.deathCount = deathCount;
//    }
//
//    public int getRescuedCount() {
//        return rescuedCount;
//    }
//
//    public void setRescuedCount(int rescuedCount) {
//        this.rescuedCount = rescuedCount;
//    }
//
//    public String getVictimNames() {
//        return victimNames;
//    }
//
//    public void setVictimNames(String victimNames) {
//        this.victimNames = victimNames;
//    }
//
//    public String getDamagedProperty() {
//        return damagedProperty;
//    }
//
//    public void setDamagedProperty(String damagedProperty) {
//        this.damagedProperty = damagedProperty;
//    }
//
//    public String getLostVehicles() {
//        return lostVehicles;
//    }
//
//    public void setLostVehicles(String lostVehicles) {
//        this.lostVehicles = lostVehicles;
//    }
//
//    public String getDamageValue() {
//        return damageValue;
//    }
//
//    public void setDamageValue(String damageValue) {
//        this.damageValue = damageValue;
//    }
//
//    public String getCommunityFeedback() {
//        return communityFeedback;
//    }
//
//    public void setCommunityFeedback(String communityFeedback) {
//        this.communityFeedback = communityFeedback;
//    }
//
//    public String getPoliceFeedback() {
//        return policeFeedback;
//    }
//
//    public void setPoliceFeedback(String policeFeedback) {
//        this.policeFeedback = policeFeedback;
//    }
//
//    public String getSuggestions() {
//        return suggestions;
//    }
//
//    public void setSuggestions(String suggestions) {
//        this.suggestions = suggestions;
//    }
//
//    public String getRemarks() {
//        return remarks;
//    }
//
//    public void setRemarks(String remarks) {
//        this.remarks = remarks;
//    }
//
//    public LocalDateTime getReportDate() {
//        return reportDate;
//    }
//
//    public void setReportDate(LocalDateTime reportDate) {
//        this.reportDate = reportDate;
//    }
//
//    public FireIncident getIncident() {
//        return incident;
//    }
//
//    public void setIncident(FireIncident incident) {
//        this.incident = incident;
//    }
//}
