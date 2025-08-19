////package com.example.fire_incident.Repository;
////
////import com.example.fire_incident.model.FireIncidentReport;
////
////import org.springframework.data.jpa.repository.JpaRepository;
////
//////public interface FireIncidentReportRepository extends JpaRepository<FireIncidentReport, Long> {
//////}
////
////public interface FireIncidentReportRepository extends JpaRepository<FireIncidentReport, Long> {
////}
////
//
//package com.example.fire_incident.Repository;
//
//import com.example.fire_incident.model.FireIncidentReport;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//@Repository
//public interface FireIncidentReportRepository extends JpaRepository<FireIncidentReport, Long> {
//}
//



// new versionnnnnnnnn


package com.example.fire_incident.Repository;

import com.example.fire_incident.model.FireIncidentReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FireIncidentReportRepository extends JpaRepository<FireIncidentReport, Long> {
    List<FireIncidentReport> findByCitizenUsername(String username);

}



