//package com.example.fire_incident.controller;
//
//import com.example.fire_incident.Repository.FireResponseRepository;
//import com.example.fire_incident.model.FireResponse;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@CrossOrigin(origins = "*")
//@RequestMapping("/api/fire-responses")
//public class FireResponseController {
//
//    @Autowired
//    private FireResponseRepository fireResponseRepository;
//
//    // Save FireResponse report
//    @PostMapping
//    public FireResponse saveResponse(@RequestBody FireResponse fireResponse) {
//        return fireResponseRepository.save(fireResponse);
//    }
//
//    // Get all FireResponses (History)
//    @GetMapping
//    public List<FireResponse> getAllResponses() {
//        return fireResponseRepository.findAll();
//    }
//
//    // Get single FireResponse by ID
//    @GetMapping("/{id}")
//    public FireResponse getResponseById(@PathVariable Long id) {
//        return fireResponseRepository.findById(id).orElse(null);
//    }
//}
