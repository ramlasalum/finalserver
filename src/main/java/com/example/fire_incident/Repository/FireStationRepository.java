package com.example.fire_incident.Repository;

import com.example.fire_incident.model.FireStation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface FireStationRepository extends JpaRepository<FireStation, Long> {
    Optional<FireStation> findByUsernameAndPassword(String username, String password);

}
