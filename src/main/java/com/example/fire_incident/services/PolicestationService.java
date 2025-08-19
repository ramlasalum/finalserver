//package com.example.fire_incident.services;
//
//import com.example.fire_incident.Repository.PolicestationRepository;
//import com.example.fire_incident.model.Policestation;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class PolicestationService {
//
//    @Autowired
//    private PolicestationRepository policestationRepository;
//
//    public Policestation create(Policestation policestation) {
//        return policestationRepository.save(policestation);
//    }
//
//    public List<Policestation> getAll() {
//        return policestationRepository.findAll();
//    }
//
//    public Optional<Policestation> getById(Long id) {
//        return policestationRepository.findById(id);
//    }
//
//    public Policestation update(Policestation policestation) {
//        return policestationRepository.save(policestation);
//    }
//
//    public void delete(Long id) {
//        policestationRepository.deleteById(id);
//    }
//}
