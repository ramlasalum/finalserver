package com.example.fire_incident.services;


import com.example.fire_incident.Repository.HospitalRepository;
import com.example.fire_incident.model.Hospital;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HospitalService {

    @Autowired
    private HospitalRepository hospitalRepository;

    public Hospital create(Hospital hospital) {
        return hospitalRepository.save(hospital);
    }

    public List<Hospital> getAll() {
        return hospitalRepository.findAll();
    }

    public Optional<Hospital> getById(Long id) {
        return hospitalRepository.findById(id);
    }

    public void delete(Long id) {
        hospitalRepository.deleteById(id);
    }

    public Hospital update(Hospital hospital) {
        return hospitalRepository.save(hospital);
    }
}
