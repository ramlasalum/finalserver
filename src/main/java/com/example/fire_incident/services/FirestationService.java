//package com.example.fire_incident.services;
//
//import com.example.fire_incident.Repository.FirestationRepository;
//import com.example.fire_incident.model.Firestation;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class FirestationService {
//
//    @Autowired
//    private FirestationRepository firestationRepository;
//
//    public Firestation create(Firestation firestation) {
//        return firestationRepository.save(firestation);
//    }
//
//    public List<Firestation> getAll() {
//        return firestationRepository.findAll();
//    }
//
//    public Optional<Firestation> getById(Long id) {
//        return firestationRepository.findById(id);
//    }
//
//    public Firestation update(Firestation firestation) {
//        return firestationRepository.save(firestation);
//    }
//
//    public void delete(Long id) {
//        firestationRepository.deleteById(id);
//    }
//}
