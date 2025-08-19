////package com.example.fire_incident.model;
////
////import jakarta.persistence.*;
////import lombok.*;
////
////import java.time.LocalDate;
////
////@Entity
////@Data
////@NoArgsConstructor
////@AllArgsConstructor
////@Builder
////public class HospitalIncidentReport {
////
////    @Id
////    @GeneratedValue(strategy = GenerationType.IDENTITY)
////    private Long id;
////
////    private Long incidentId;
////
////    private Long hospitalStationId;  // <-- changed from reportedByHospital string to Long id
////
////    private String hasVictims; // Yes / No
////
////    private String injuryType;
////
////    private Integer numberOfVictims;
////
////    private String treatmentGiven;
////
////    private String doctorName;
////
////    @Column(length = 1000)
////    private String medicalDescription;
////
////    private LocalDate reportDate;
////
////    public Long getIncidentId() {
////        return incidentId;
////    }
////
////    public void setIncidentId(Long incidentId) {
////        this.incidentId = incidentId;
////    }
////
////
////
////}
//
//package com.example.fire_incident.model;
//
//import jakarta.persistence.*;
//import jakarta.validation.constraints.*;
//import lombok.*;
//
//import java.time.LocalDate;
//
//@Entity
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class HospitalIncidentReport {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @NotNull
//    @Column(nullable = false)
//    private Long incidentId;
//
//    @NotNull
//    @Column(nullable = false)
//    private Long hospitalStationId;
//
//    @NotBlank
//    @Column(nullable = false)
//    private String hasVictims; // "Yes" / "No"
//
//    @NotBlank
//    @Column(nullable = false)
//    private String injuryType;
//
//    @NotNull
//    @Column(nullable = false)
//    private Integer numberOfVictims;
//
//    @NotBlank
//    @Column(nullable = false)
//    private String treatmentGiven;
//
//    @NotBlank
//    @Column(nullable = false)
//    private String doctorName;
//
//    @NotBlank
//    @Column(length = 1000, nullable = false)
//    private String medicalDescription;
//
//    @NotNull
//    @Column(nullable = false)
//    private LocalDate reportDate;
//
//    // Optional custom getter/setter if needed
//    public Long getIncidentId() {
//        return incidentId;
//    }
//
//    public void setIncidentId(Long incidentId) {
//        this.incidentId = incidentId;
//    }
//}
////
////package com.example.fire_incident.model;
////
////import jakarta.persistence.*;
////import jakarta.validation.constraints.*;
////import lombok.*;
////
////import java.time.LocalDate;
////
////@Entity
////@Data
////@NoArgsConstructor
////@AllArgsConstructor
////@Builder
////public class HospitalIncidentReport {
////    @Id
////    @GeneratedValue(strategy = GenerationType.IDENTITY)
////    private Long id;
////
////    @NotNull
////    private Long incidentId;
////
////    @NotNull
////    private Long hospitalStationId;
////
////    @NotBlank
////    private String hasVictims;
////
////    @NotBlank
////    private String injuryType;
////
////    @NotNull
////    private Integer numberOfVictims;
////
////    @NotBlank
////    private String treatmentGiven;
////
////    @NotBlank
////    private String doctorName;
////
////    @Column(length = 1000)
////    @NotBlank
////    private String medicalDescription;
////
////    @NotNull
////    private LocalDate reportDate;
////}
////
