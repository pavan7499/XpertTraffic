package com.traffic.controller;

import com.traffic.model.TrafficData;
import com.traffic.repository.TrafficDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/traffic-data")
public class TrafficDataController {

    @Autowired
    private TrafficDataRepository trafficDataRepository;

    // Create
    @PostMapping
    public TrafficData createTrafficData(@RequestBody TrafficData t) {
        return trafficDataRepository.save(t);
    }

    // Read All
    @GetMapping
    public List<TrafficData> getAllTrafficData() {
        return trafficDataRepository.findAll();
    }

    // Read by ID
    @GetMapping("/{id}")
    public ResponseEntity<TrafficData> getTrafficDataById(@PathVariable Integer id) {
        return trafficDataRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<TrafficData> updateTrafficData(@PathVariable Integer id,
                                                         @RequestBody TrafficData updated) {
        if (!trafficDataRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        updated.setId(id);
        TrafficData saved = trafficDataRepository.save(updated);
        return ResponseEntity.ok(saved);
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrafficData(@PathVariable Integer id) {
        if (!trafficDataRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        trafficDataRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
