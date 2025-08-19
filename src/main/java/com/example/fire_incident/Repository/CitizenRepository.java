//package com.example.fire_incident.Repository;
//
//import com.example.fire_incident.model.Citizen;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//
//public interface CitizenRepository extends JpaRepository<Citizen, Long> {
//}


package com.example.fire_incident.Repository;

import com.example.fire_incident.model.Citizen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CitizenRepository extends JpaRepository<Citizen, Long> {
    boolean existsByEmail(String email);
}
