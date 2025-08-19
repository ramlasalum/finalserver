package com.example.fire_incident.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
public class FireIncidentReport {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;

    @ManyToOne
    @JoinColumn(name = "citizen_id") // hii ni column kwenye fire_incident_report table
    private Citizen citizen;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "incident_id") // jina kwenye DB
    private Long incidentId;

    private String fullName;
    private String contact;
    private String region;
    private String district;
    private String ward; // or shehia
    private String shehaName;
    private String incidentType;
    private String numberOfPeople;
    private String fireCause;
    private String incidentTime;
    private String description;
    private String imageUrl;
    private String imageName;
    private String address;

    @Column(name = "fire_status")
    private String fireStatus = "Pending";

    @Column(name = "police_status")
    private String policeStatus = "Pending";

    @Column(name = "hospital_status")
    private String hospitalStatus = "Pending";

    @OneToMany(mappedBy = "fireIncident")
    @JsonManagedReference
    private List<FireReport> reports;

    private double latitude;
    private double longitude;

    private boolean trappedPeople;
    private boolean injuries;
    private boolean explosion;
    private boolean spreading;

    @Column(name = "stage")
    private String stage = "Awaiting Approval";

    private LocalDateTime submittedAt;


    @PrePersist
    protected void onCreate() {
        submittedAt = LocalDateTime.now();
    }


    public Long getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(Long incidentId) {
        this.incidentId = incidentId;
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

    public String getShehaName() {
        return shehaName;
    }

    public void setShehaName(String shehaName) {
        this.shehaName = shehaName;
    }

    public String getIncidentType() {
        return incidentType;
    }

    public void setIncidentType(String incidentType) {
        this.incidentType = incidentType;
    }

    public String getNumberOfPeople() {
        return numberOfPeople;
    }

    public void setNumberOfPeople(String numberOfPeople) {
        this.numberOfPeople = numberOfPeople;
    }

    public String getFireCause() {
        return fireCause;
    }

    public void setFireCause(String fireCause) {
        this.fireCause = fireCause;
    }

    public String getIncidentTime() {
        return incidentTime;
    }

    public void setIncidentTime(String incidentTime) {
        this.incidentTime = incidentTime;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getImageName() {
        return imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }



    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public boolean isTrappedPeople() {
        return trappedPeople;
    }

    public void setTrappedPeople(boolean trappedPeople) {
        this.trappedPeople = trappedPeople;
    }

    public boolean isInjuries() {
        return injuries;
    }

    public void setInjuries(boolean injuries) {
        this.injuries = injuries;
    }

    public boolean isExplosion() {
        return explosion;
    }

    public void setExplosion(boolean explosion) {
        this.explosion = explosion;
    }

    public boolean isSpreading() {
        return spreading;
    }

    public void setSpreading(boolean spreading) {
        this.spreading = spreading;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(LocalDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

    public String getStage() {
        return stage;
    }

    public void setStage(String stage) {
        this.stage = stage;
    }
// STATUS TOFAUTI KWA EOTE
    public String getFireStatus() { return fireStatus; }
    public void setFireStatus(String fireStatus) { this.fireStatus = fireStatus; }

    public String getPoliceStatus() { return policeStatus; }
    public void setPoliceStatus(String policeStatus) { this.policeStatus = policeStatus; }

    public String getHospitalStatus() { return hospitalStatus; }
    public void setHospitalStatus(String hospitalStatus) { this.hospitalStatus = hospitalStatus; }

    // Getter na Setter
    public Citizen getCitizen() {
        return citizen;
    }

    public void setCitizen(Citizen citizen) {
        this.citizen = citizen;
    }

}

//
//package com.example.fire_incident.model;
//
//import jakarta.persistence.*;
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name = "fire_incident_report")
//public class FireIncidentReport {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "incident_id")
//    private Long incidentId;
//
//    private String fullName;
//    private String contact;
//    private String region;
//    private String address;
//    private String incidentType;
//    private String status; // e.g. "Pending", "Resolved"
//    private LocalDateTime submittedAt;
//    private String imageName;
//    private String imageUrl;
//
//    public FireIncidentReport() {
//        this.status = "Pending";
//        this.submittedAt = LocalDateTime.now();
//    }
//
//    // Getters and setters below
//
//    public Long getIncidentId() {
//        return incidentId;
//    }
//
//    public void setIncidentId(Long incidentId) {
//        this.incidentId = incidentId;
//    }
//
//    public String getFullName() {
//        return fullName;
//    }
//
//    public void setFullName(String fullName) {
//        this.fullName = fullName;
//    }
//
//    public String getContact() {
//        return contact;
//    }
//
//    public void setContact(String contact) {
//        this.contact = contact;
//    }
//
//    public String getRegion() {
//        return region;
//    }
//
//    public void setRegion(String region) {
//        this.region = region;
//    }
//
//    public String getAddress() {
//        return address;
//    }
//
//    public void setAddress(String address) {
//        this.address = address;
//    }
//
//    public String getIncidentType() {
//        return incidentType;
//    }
//
//    public void setIncidentType(String incidentType) {
//        this.incidentType = incidentType;
//    }
//
//    public String getStatus() {
//        return status;
//    }
//
//    public void setStatus(String status) {
//        this.status = status;
//    }
//
//    public LocalDateTime getSubmittedAt() {
//        return submittedAt;
//    }
//
//    public void setSubmittedAt(LocalDateTime submittedAt) {
//        this.submittedAt = submittedAt;
//    }
//
//    public String getImageName() {
//        return imageName;
//    }
//
//    public void setImageName(String imageName) {
//        this.imageName = imageName;
//    }
//
//    public String getImageUrl() {
//        return imageUrl;
//    }
//
//    public void setImageUrl(String imageUrl) {
//        this.imageUrl = imageUrl;
//    }
//}
