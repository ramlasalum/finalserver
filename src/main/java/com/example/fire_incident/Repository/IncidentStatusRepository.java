//package com.example.fire_incident.Repository;
//
//import com.example.fire_incident.model.IncidentStatus;
//import org.springframework.data.jpa.repository.JpaRepository;
//import java.util.List;
//
//public interface IncidentStatusRepository extends JpaRepository<IncidentStatus, Long> {
//
//    // 1. Pata status kwa FireStation (kwa fireId)
//    List<IncidentStatus> findByFireStation_FireId(Long fireId);  // Note: Underscore (_)
//
//    // 2. Pata status kwa PoliceStation (kwa policeId)
//    List<IncidentStatus> findByPoliceStation_PoliceId(Long policeId);
//
//    // 3. Pata status kwa Hospital (kwa hospId)
//    List<IncidentStatus> findByHospital_HospId(Long hospId);
//
//    // 4. Pata status zote za tukio (kwa incidentId)
//    List<IncidentStatus> findByIncident_IncidentId(Long incidentId);
//
//}