//package com.example.fire_incident.Repository;
//
//import com.example.fire_incident.model.FireIncident;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//
//@Repository
//public interface FireIncidentRepository extends JpaRepository<FireIncident, Long> {
//    List<FireIncident> findByFireStatus(String status);
//    List<FireIncident> findByPoliceStatus(String status);
//    List<FireIncident> findByHospitalStatus(String status);
//    List<FireIncident> findByAdminStatus(String status);
//    List<FireIncident> findByCitizenId(Long citizenId);
//
//    List<FireIncident> findByFireStatusAndFireStation_Id(String fireStatus, Long stationId);
//    List<FireIncident> findByPoliceStatusAndPoliceStation_Id(String policeStatus, Long stationId);
//    List<FireIncident> findByHospitalStatusAndHospital_Id(String hospitalStatus, Long stationId);
//
//
//    // Unaweza kuongeza query maalum hapa kama utahitaji filter by status, region, etc.
//}
//
//
//
