//////package com.example.fire_incident.services;
//////
//////import com.example.fire_incident.Repository.FireIncidentRepository;
//////import com.example.fire_incident.model.FireIncident;
//////import org.springframework.beans.factory.annotation.Autowired;
//////import org.springframework.stereotype.Service;
//////
//////import java.util.List;
//////import java.util.Optional;
//////
//////@Service
//////public class FireIncidentService {
//////
//////    @Autowired
//////    private FireIncidentRepository fireIncidentRepository;
//////
//////    public FireIncident createIncident(FireIncident incident) {
//////        return fireIncidentRepository.save(incident);
//////    }
//////
//////    public List<FireIncident> getAllIncidents() {
//////        return fireIncidentRepository.findAll();
//////    }
//////
//////    public Optional<FireIncident> getIncidentById(Long id) {
//////        return fireIncidentRepository.findById(id);
//////    }
//////
//////    public void deleteIncident(Long id) {
//////        fireIncidentRepository.deleteById(id);
//////    }
//////
//////    public FireIncident updateIncident(FireIncident incident) {
//////        return fireIncidentRepository.save(incident);
//////    }
//////}
////
////
//////package com.example.fire_incident.services;
//////
//////import com.example.fire_incident.Repository.FireIncidentRepository;
//////import com.example.fire_incident.model.FireIncident;
//////
//////import org.springframework.stereotype.Service;
//////
//////import java.util.List;
//////
//////@Service
//////public class FireIncidentService {
//////
//////    private final FireIncidentRepository repository;
//////
//////    public FireIncidentService(FireIncidentRepository repository) {
//////        this.repository = repository;
//////    }
//////
//////    public FireIncident saveIncident(FireIncident incident) {
//////        return repository.save(incident);
//////    }
//////
//////    public List<FireIncident> getAllIncidents() {
//////        return repository.findAll();
//////    }
//////
//////    public FireIncident getIncidentById(Long id) {
//////        return repository.findById(id).orElse(null);
//////    }
//////
//////    public void deleteIncident(Long id) {
//////        repository.deleteById(id);
//////    }
//////}
////
////
//////newone
////
////package com.example.fire_incident.services;
////
////import com.example.fire_incident.Repository.FireIncidentRepository;
////import com.example.fire_incident.model.FireIncident;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.stereotype.Service;
////
////import java.time.LocalDateTime;
////import java.util.List;
////
////@Service
////public class FireIncidentService {
////
////    @Autowired
////    private FireIncidentRepository repository;
////
////    public FireIncident submitIncident(FireIncident incident) {
////        incident.setTimeReported(LocalDateTime.now());
////        return repository.save(incident);
////    }
////
////    public List<FireIncident> getAllIncidents() {
////        return repository.findAll();
////    }
////
////    public List<FireIncident> getUserIncidents(String contact) {
////        return repository.findByContact(contact);
////    }
////}
//
//package com.example.fire_incident.services;
//
//import com.example.fire_incident.Repository.FireIncidentRepository;
//
//import com.example.fire_incident.model.FireIncident;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class FireIncidentService {
//
//    @Autowired
//    private FireIncidentRepository repo;
//
//    public List<FireIncident> getAllIncidents() {
//        return repo.findAll();
//    }
//
//    public FireIncident getIncidentById(Long id) {
//        return repo.findById(id).orElse(null);
//    }
//
//    public FireIncident updateIncidentStatus(Long id, String newStatus) {
//        Optional<FireIncident> optionalIncident = repo.findById(id);
//        if (optionalIncident.isPresent()) {
//            FireIncident incident = optionalIncident.get();
//            incident.setStatus(newStatus);
//            return repo.save(incident);
//        } else {
//            throw new RuntimeException("Incident not found");
//        }
//    }
//
//    public void deleteIncident(Long id) {
//        repo.deleteById(id);
//    }
//}
