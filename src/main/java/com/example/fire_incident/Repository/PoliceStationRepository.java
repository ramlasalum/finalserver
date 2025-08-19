// PoliceStationRepository.java
package com.example.fire_incident.Repository;

import com.example.fire_incident.model.PoliceStation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PoliceStationRepository extends JpaRepository<PoliceStation, Long> {
    Optional<PoliceStation> findByUsernameAndPassword(String username, String password);
}

//
//package com.example.fire_incident.Repository;
//
//import com.example.fire_incident.model.PoliceStation;
//import org.springframework.data.jpa.repository.JpaRepository;
//import java.util.Optional;
//
//public interface PoliceStationRepository extends JpaRepository<PoliceStation, Long> {
//    // Tafuta kwa username pekee
//    Optional<PoliceStation> findByUsername(String username);
//}

