//package com.example.fire_incident.repository;
//
//import com.example.fire_incident.model.IncidentResponse;
//import org.springframework.data.jpa.repository.JpaRepository;
//import java.util.List;
//
//public interface IncidentResponseRepository extends JpaRepository<IncidentResponse, Long> {
//
//    // Pata responses zote kwa tukio
//    List<IncidentResponse> findByIncidentId(Long incidentId);
//
//    // Pata responses za Fire station
//    List<IncidentResponse> findByFireId(Long fireId);
//
//    // Pata responses za Police station
//    List<IncidentResponse> findByPoliceId(Long policeId);
//
//    // Pata responses za Hospital
//    List<IncidentResponse> findByHospId(Long hospId);
//
//    // Pata response kwa tukio + station type
//    IncidentResponse findByIncidentIdAndStationType(Long incidentId, String stationType);
//}
