//package com.example.fire_incident.services;
//
//import com.example.fire_incident.Repository.IncidentResponseRepository;
//import com.example.fireincident.model.IncidentResponse;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class IncidentResponseService {
//
//    @Autowired
//    private IncidentResponseRepository repository;
//
//    // Rudisha list ya responses zote
//    public List<IncidentResponse> getAllResponses() {
//        return repository.findAll();
//    }
//
//    // Rudisha list ya responses kulingana na stationId
//    public List<IncidentResponse> getResponsesByStationId(Long stationId) {
//        return repository.findByStationId(stationId);
//    }
//
//    // Rudisha list ya responses kulingana na stationId na status
//    public List<IncidentResponse> getResponsesByStationAndStatus(Long stationId, String status) {
//        return repository.findByStationIdAndStatus(stationId, status);
//    }
//
//    // Rudisha list ya responses kulingana na incidentId
//    public List<IncidentResponse> getResponsesByIncidentId(Long incidentId) {
//        return repository.findByIncidentId(incidentId);
//    }
//
//    // Hifadhi response mpya au update response iliyopo
//    public IncidentResponse saveResponse(IncidentResponse response) {
//        return repository.save(response);
//    }
//}
