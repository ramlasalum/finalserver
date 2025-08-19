//package com.example.fire_incident.controller;
//
//import com.example.fire_incident.model.Station;
//
//import com.example.fire_incident.services.StationService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/stations")
//@CrossOrigin(origins = "http://localhost:3000")  // adjust to your React frontend origin
//public class StationController {
//
//    @Autowired
//    private StationService stationService;
//
//    @GetMapping
//    public List<Station> getAllStations() {
//        return stationService.getAllStations();
//    }
//
//    @PostMapping
//    public Station createStation(@RequestBody Station station) {
//        return stationService.saveStation(station);
//    }
//
//    @PutMapping("/{id}")
//    public Station updateStation(@PathVariable Long id, @RequestBody Station stationDetails) {
//        return stationService.updateStation(id, stationDetails);
//    }
//
//    @DeleteMapping("/{id}")
//    public void deleteStation(@PathVariable Long id) {
//        stationService.deleteStation(id);
//    }
//
////    @GetMapping("/reports/station/{id}")
////    public List<Report> getReportsByStation(@PathVariable Long id) {
////        return reportRepository.findByStationId(id);
////    }
//
//}
