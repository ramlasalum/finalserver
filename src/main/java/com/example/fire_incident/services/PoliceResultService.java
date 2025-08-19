//package com.example.fire_incident.services;
//
////import com.example.fire_incident.Repository.FireIncidentRepository;
//import com.example.fire_incident.Repository.PoliceResultRepository;
////import com.example.fire_incident.model.FireIncident;
//import com.example.fire_incident.model.PoliceResult;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional; // Import hii ni muhimu
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class PoliceResultService {
//
//    @Autowired
//    private PoliceResultRepository policeResultRepository;
////    @Autowired
//////    private FireIncidentRepository fireIncidentRepository;
////
////    @Transactional
////    public PoliceResult savePoliceResult(PoliceResult result) {
////        // Tunahifadhi ripoti kwanza
////        PoliceResult savedResult = policeResultRepository.save(result);
////
////        // Kisha tunapata tukio na kubadilisha status
////        Optional<FireIncident> incidentOptional = fireIncidentRepository.findById(result.getIncidentId());
////        if (incidentOptional.isPresent()) {
////            FireIncident incident = incidentOptional.get();
////            incident.setStatus("Resolved");
//////
//////            // HII NDIO SEHEMU MPYA: Inabadilisha status ya kituo cha polisi kuwa Resolved
//////            incident.setPoliceStatus("Resolved");
////
////            fireIncidentRepository.save(incident);
////        }
////        return savedResult;
////    }
//
//    public Optional<PoliceResult> getResultByIncidentId(Long incidentId) {
//        return policeResultRepository.findByIncidentId(incidentId).stream().findFirst();
//    }
//
//    public List<PoliceResult> getResultsByPoliceStationId(Long policeStationId) {
//        return policeResultRepository.findByPoliceStationId(policeStationId);
//    }
//
//    public List<PoliceResult> getAllResults() {
//        return policeResultRepository.findAll();
//    }
//}