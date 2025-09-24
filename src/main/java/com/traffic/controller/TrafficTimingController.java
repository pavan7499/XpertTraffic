package com.traffic.controller;

import com.traffic.model.TrafficTiming;
import com.traffic.repository.TrafficTimingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/traffic-timings")
public class TrafficTimingController {

    @Autowired
    private TrafficTimingRepository trafficTimingRepository;

    // Create
    @PostMapping
    public TrafficTiming createTrafficTiming(@RequestBody TrafficTiming t) {
        return trafficTimingRepository.save(t);
    }

    // Read All
    @GetMapping
    public List<TrafficTiming> getAllTrafficTimings() {
        return trafficTimingRepository.findAll();
    }

    // Read by ID
    @GetMapping("/{id}")
    public ResponseEntity<TrafficTiming> getTrafficTimingById(@PathVariable Long id) {
        return trafficTimingRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<TrafficTiming> updateTrafficTiming(@PathVariable Long id,
                                                             @RequestBody TrafficTiming updated) {
        if (!trafficTimingRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        updated.setId(id);
        TrafficTiming saved = trafficTimingRepository.save(updated);
        return ResponseEntity.ok(saved);
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrafficTiming(@PathVariable Long id) {
        if (!trafficTimingRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        trafficTimingRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
