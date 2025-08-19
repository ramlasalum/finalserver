//package com.example.fire_incident.services;
//
//import com.example.fire_incident.model.Station;
//import com.example.fire_incident.repository.StationRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class StationService {
//
//    @Autowired
//    private StationRepository stationRepository;
//
//    public List<Station> getAllStations() {
//        return stationRepository.findAll();
//    }
//
//    public Optional<Station> getStationById(Long id) {
//        return stationRepository.findById(id);
//    }
//
//    public Station saveStation(Station station) {
//        // Here you might want to hash password before saving (important for security)
//        return stationRepository.save(station);
//    }
//
//    public Station updateStation(Long id, Station stationDetails) {
//        Station station = stationRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Station not found with id " + id));
//
//        station.setName(stationDetails.getName());
//        station.setUsername(stationDetails.getUsername());
//        // Optionally check if password is non-empty before updating
//        if (stationDetails.getPassword() != null && !stationDetails.getPassword().isEmpty()) {
//            station.setPassword(stationDetails.getPassword());
//        }
//        station.setRole(stationDetails.getRole());
//        station.setLocation(stationDetails.getLocation());
//
//        return stationRepository.save(station);
//    }
//
//    public void deleteStation(Long id) {
//        stationRepository.deleteById(id);
//    }
//}
