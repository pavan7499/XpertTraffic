package com.traffic.controller;

import com.traffic.model.BestTime;
import com.traffic.repository.BestTimeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/best-times")
public class BestTimeController {

    @Autowired
    private BestTimeRepository bestTimeRepository;

    //Create
    @PostMapping
    public ResponseEntity<BestTime> createBestTime(@RequestBody BestTime b) {
        BestTime saved = bestTimeRepository.save(b);
        return ResponseEntity.status(201).body(saved);
    }

    //Read all
    @GetMapping
    public List<BestTime> getAllBestTimes() {
        return bestTimeRepository.findAll();
    }

    // Read by ID
    @GetMapping("/{id}")
    public ResponseEntity<BestTime> getBestTime(@PathVariable int id) {
        return bestTimeRepository.findById((long) id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<BestTime> updateBestTime(@PathVariable int id, @RequestBody BestTime b) {
        return bestTimeRepository.findById((long) id)
                .map(existing -> {
                    b.setId(id);
                    BestTime updated = bestTimeRepository.save(b);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    //  Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBestTime(@PathVariable int id) {
        return bestTimeRepository.findById((long) id)
                .map(existing -> {
                    bestTimeRepository.deleteById(id);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}

