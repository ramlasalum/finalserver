// HospitalRepository.java
package com.example.fire_incident.Repository;

import com.example.fire_incident.model.Hospital;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface HospitalRepository extends JpaRepository<Hospital, Long> {
    Optional<Hospital> findByUsernameAndPassword(String username, String password);
}
