package com.traffic.controller;

import com.traffic.model.TrafficArea;
import com.traffic.repository.TrafficAreaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/traffic-areas")
public class TrafficAreaController {

    @Autowired
    private TrafficAreaRepository trafficAreaRepository;

    // Create
    @PostMapping
    public TrafficArea createTrafficArea(@RequestBody TrafficArea t) {
        return trafficAreaRepository.save(t);
    }

    // Read All
    @GetMapping
    public List<TrafficArea> getAllTrafficAreas() {
        return trafficAreaRepository.findAll();
    }

    // Read by ID
    @GetMapping("/{id}")
    public ResponseEntity<TrafficArea> getTrafficAreaById(@PathVariable Long id) {
        return trafficAreaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<TrafficArea> updateTrafficArea(@PathVariable Long id, @RequestBody TrafficArea updated) {
        if (!trafficAreaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        updated.setId(id);
        TrafficArea saved = trafficAreaRepository.save(updated);
        return ResponseEntity.ok(saved);
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrafficArea(@PathVariable Long id) {
        return trafficAreaRepository.findById(id)
                .map(existing -> {
                    trafficAreaRepository.deleteById(id);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
