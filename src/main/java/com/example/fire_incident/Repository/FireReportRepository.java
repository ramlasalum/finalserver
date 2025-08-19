package com.example.fire_incident.Repository;//package com.example.fire_incident.Repository;
////
////import com.example.fire_incident.model.FireReport;
////import org.springframework.data.jpa.repository.JpaRepository;
////
////import java.util.List;
////
////public interface FireReportRepository extends JpaRepository<FireReport, Long> {
////    List<FireReport> findByStatus(String status);
////}
//
//import com.example.fire_incident.model.FireReport;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import java.util.List;
//
//public interface FireReportRepository extends JpaRepository<FireReport, Long> {
//
//    @Query("SELECT fr FROM FireReport fr WHERE fr.fireIncident.status = :status")
//    List<FireReport> findByFireIncidentStatus(@Param("status") String status);
//
//    List<FireReport> findByStatus(String completed);
//
//}
//


//new versionnnn


import com.example.fire_incident.model.FireReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface FireReportRepository extends JpaRepository<FireReport, Long> {
    List<FireReport> findByStatus(String status);

    List<FireReport> findByFireIncident_IncidentId(Long incidentId);
}