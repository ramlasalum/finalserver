package com.example.fire_incident.services;

import com.example.fire_incident.Repository.CitizenRepository;
import com.example.fire_incident.model.Citizen;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CitizenService {

    @Autowired
    private CitizenRepository citizenRepository;

    public List<Citizen> getAllCitizens() {
        return citizenRepository.findAll();
    }

    public Citizen getCitizenById(Long id) {
        return citizenRepository.findById(id).orElse(null);
    }

    public Citizen addCitizen(Citizen citizen) {
        return citizenRepository.save(citizen);
    }

    public void deleteCitizen(Long id) {
        citizenRepository.deleteById(id);
    }

    public Citizen createCitizen(Citizen citizen) {
        return citizenRepository.save(citizen); // Return the saved entity

    }


}

