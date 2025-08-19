//package com.example.fire_incident.model;
//
//import jakarta.persistence.*;
//import java.time.LocalDate;
//import java.time.LocalTime;
//
//@Entity
//@Table(name = "fire_responses")
//public class FireResponse {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    // Taarifa za tukio (read-only details)
//    private String fullName;
//    private String contact;
//    private String address;
//    private String incidentType;
//    private String incidentDescription;
//    private LocalDate incidentDate;
//    private LocalTime incidentTime;
//
//    // Taarifa za majibu ya Fire Station
//    private String teamLeader;
//    private String teamMembers;
//    private String actionsTaken;
//    private String challengesFaced;
//    private String damagesObserved;
//    private String recommendations;
//
//    private LocalDate responseDate;
//    private LocalTime responseTime;
//
//    public FireResponse() {}
//
//    // Getters & Setters
//
//    public Long getId() { return id; }
//    public void setId(Long id) { this.id = id; }
//
//    public String getFullName() { return fullName; }
//    public void setFullName(String fullName) { this.fullName = fullName; }
//
//    public String getContact() { return contact; }
//    public void setContact(String contact) { this.contact = contact; }
//
//    public String getAddress() { return address; }
//    public void setAddress(String address) { this.address = address; }
//
//    public String getIncidentType() { return incidentType; }
//    public void setIncidentType(String incidentType) { this.incidentType = incidentType; }
//
//    public String getIncidentDescription() { return incidentDescription; }
//    public void setIncidentDescription(String incidentDescription) { this.incidentDescription = incidentDescription; }
//
//    public LocalDate getIncidentDate() { return incidentDate; }
//    public void setIncidentDate(LocalDate incidentDate) { this.incidentDate = incidentDate; }
//
//    public LocalTime getIncidentTime() { return incidentTime; }
//    public void setIncidentTime(LocalTime incidentTime) { this.incidentTime = incidentTime; }
//
//    public String getTeamLeader() { return teamLeader; }
//    public void setTeamLeader(String teamLeader) { this.teamLeader = teamLeader; }
//
//    public String getTeamMembers() { return teamMembers; }
//    public void setTeamMembers(String teamMembers) { this.teamMembers = teamMembers; }
//
//    public String getActionsTaken() { return actionsTaken; }
//    public void setActionsTaken(String actionsTaken) { this.actionsTaken = actionsTaken; }
//
//    public String getChallengesFaced() { return challengesFaced; }
//    public void setChallengesFaced(String challengesFaced) { this.challengesFaced = challengesFaced; }
//
//    public String getDamagesObserved() { return damagesObserved; }
//    public void setDamagesObserved(String damagesObserved) { this.damagesObserved = damagesObserved; }
//
//    public String getRecommendations() { return recommendations; }
//    public void setRecommendations(String recommendations) { this.recommendations = recommendations; }
//
//    public LocalDate getResponseDate() { return responseDate; }
//    public void setResponseDate(LocalDate responseDate) { this.responseDate = responseDate; }
//
//    public LocalTime getResponseTime() { return responseTime; }
//    public void setResponseTime(LocalTime responseTime) { this.responseTime = responseTime; }
//}
