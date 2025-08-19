package com.example.fire_incident.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "police_results")
public class PoliceResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pResultId;  // Badilisha hapa kutoka id → policeResultId


    private Long incidentId;  // Link na FireIncidentReport
    private String region;
    private String district;
    private String ward;
    private String location;
    private String fullName;
    private String contact;
    private String incidentType;
    private String suspectedCause;
    private String jinaAfisa;
    private String mudaWaKufika;
    private String hatuaZilizochukuliwa;
    private String maelezoUchunguzi;
    private String haliBaadaYaMsaada;

    private LocalDateTime tareheYaKuripoti = LocalDateTime.now();

    // ===== Getters na Setters =====
    public Long getPResultId() { return pResultId; }
    public void setPoliceResultId(Long policeResultId) { this.pResultId = policeResultId; }

    public Long getIncidentId() { return incidentId; }
    public void setIncidentId(Long incidentId) { this.incidentId = incidentId; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }

    public String getWard() { return ward; }
    public void setWard(String ward) { this.ward = ward; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public String getIncidentType() { return incidentType; }
    public void setIncidentType(String incidentType) { this.incidentType = incidentType; }

    public String getSuspectedCause() { return suspectedCause; }
    public void setSuspectedCause(String suspectedCause) { this.suspectedCause = suspectedCause; }

    public String getJinaAfisa() { return jinaAfisa; }
    public void setJinaAfisa(String jinaAfisa) { this.jinaAfisa = jinaAfisa; }

    public String getMudaWaKufika() { return mudaWaKufika; }
    public void setMudaWaKufika(String mudaWaKufika) { this.mudaWaKufika = mudaWaKufika; }

    public String getHatuaZilizochukuliwa() { return hatuaZilizochukuliwa; }
    public void setHatuaZilizochukuliwa(String hatuaZilizochukuliwa) { this.hatuaZilizochukuliwa = hatuaZilizochukuliwa; }

    public String getMaelezoUchunguzi() { return maelezoUchunguzi; }
    public void setMaelezoUchunguzi(String maelezoUchunguzi) { this.maelezoUchunguzi = maelezoUchunguzi; }

    public String getHaliBaadaYaMsaada() { return haliBaadaYaMsaada; }
    public void setHaliBaadaYaMsaada(String haliBaadaYaMsaada) { this.haliBaadaYaMsaada = haliBaadaYaMsaada; }

    public LocalDateTime getTareheYaKuripoti() { return tareheYaKuripoti; }
    public void setTareheYaKuripoti(LocalDateTime tareheYaKuripoti) { this.tareheYaKuripoti = tareheYaKuripoti; }
}
