package com.example.fire_incident.Repository;

import com.example.fire_incident.model.PoliceResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PoliceResultRepository extends JpaRepository<PoliceResult, Long> {
    Optional<PoliceResult> findByIncidentId(Long incidentId);
}
