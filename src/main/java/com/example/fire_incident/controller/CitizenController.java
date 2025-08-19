package com.example.fire_incident.controller;

import com.example.fire_incident.Repository.CitizenRepository;
import com.example.fire_incident.model.Citizen;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/citizens")

public class CitizenController {

    @Autowired
    private CitizenRepository citizenRepository;



    // 🔹 Get all citizens
    @GetMapping
    public List<Citizen> getAllCitizens() {
        return citizenRepository.findAll();
    }

    // 🔹 Get citizen by ID
    @GetMapping("/{id}")
    public Citizen getCitizenById(@PathVariable Long id) {
        return citizenRepository.findById(id).orElse(null);
    }

    // 🔹 Create new citizen


    @PostMapping
    public Citizen createCitizen(@RequestBody Citizen citizen) {
        citizen.setStatus("Active");
        citizen.setRole("Citizen"); // 👈 Ensure this line exists
        return citizenRepository.save(citizen);
    }


    // 🔹 Update citizen
    @PutMapping("/{id}")
    public Citizen updateCitizen(@PathVariable Long id, @RequestBody Citizen updatedCitizen) {
        Optional<Citizen> optionalCitizen = citizenRepository.findById(id);
        if (optionalCitizen.isPresent()) {
            Citizen citizen = optionalCitizen.get();
            citizen.setName(updatedCitizen.getName());
            citizen.setEmail(updatedCitizen.getEmail());
            citizen.setPhone(updatedCitizen.getPhone());
            citizen.setAddress(updatedCitizen.getAddress());
            citizen.setUsername(updatedCitizen.getUsername());
            citizen.setPassword(updatedCitizen.getPassword());
            return citizenRepository.save(citizen);
        } else {
            return null;
        }
    }



    // 🔹 Delete citizen
    @DeleteMapping("/{id}")
    public void deleteCitizen(@PathVariable Long id) {
        citizenRepository.deleteById(id);
    }

    // 🔹 Suspend or Activate citizen
    @PatchMapping("/{id}/suspend")
    public Citizen suspendCitizen(@PathVariable Long id, @RequestBody StatusRequest statusRequest) {
        Optional<Citizen> optionalCitizen = citizenRepository.findById(id);
        if (optionalCitizen.isPresent()) {
            Citizen citizen = optionalCitizen.get();
            citizen.setStatus(statusRequest.getStatus());
            return citizenRepository.save(citizen);
        } else {
            return null;
        }
    }

    // Inner class for receiving status
    public static class StatusRequest {
        private String status;
        public String getStatus() {
            return status;
        }
        public void setStatus(String status) {
            this.status = status;
        }
    }
}

