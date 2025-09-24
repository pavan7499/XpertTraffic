package com.traffic.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


import com.traffic.model.HardRoad;
import com.traffic.repository.HardRoadRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hard-roads")
public class HardRoadController {

    @Autowired
    private HardRoadRepository hardRoadRepository;

    // ✅ Create
    @PostMapping
    public ResponseEntity<HardRoad> createHardRoad(@RequestBody HardRoad r) {
        HardRoad saved = hardRoadRepository.save(r);
        return ResponseEntity.status(201).body(saved);
    }

    // ✅ Read all
    @GetMapping
    public List<HardRoad> getAllHardRoads() {
        return hardRoadRepository.findAll();
    }

    // ✅ Read by ID
    @GetMapping("/{id}")
    public ResponseEntity<HardRoad> getHardRoad(@PathVariable int id) {
        return hardRoadRepository.findById((long) id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Update
    @PutMapping("/{id}")
    public ResponseEntity<HardRoad> updateHardRoad(@PathVariable int id, @RequestBody HardRoad r) {
        return hardRoadRepository.findById((long) id)
                .map(existing -> {
                    r.setId(id);
                    HardRoad updated = hardRoadRepository.save(r);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHardRoad(@PathVariable int id) {
        return hardRoadRepository.findById((long) id)
                .map(existing -> {
                    hardRoadRepository.deleteById((long) id);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}

