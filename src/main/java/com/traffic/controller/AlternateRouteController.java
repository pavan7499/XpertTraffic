package com.traffic.controller;

import com.traffic.model.AlternateRoute;
import com.traffic.repository.AlternateRouteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alternate-routes")
public class AlternateRouteController {

    @Autowired
    private AlternateRouteRepository alternateRouteRepository;

    // CREATE
    @PostMapping
    public ResponseEntity<AlternateRoute> createAlternateRoute(@RequestBody AlternateRoute r) {
        AlternateRoute saved = alternateRouteRepository.save(r);
        return ResponseEntity.status(201).body(saved);
    }

    // READ ALL
    @GetMapping
    public List<AlternateRoute> getAllAlternateRoutes() {
        return alternateRouteRepository.findAll();
    }

    // READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<AlternateRoute> getAlternateRouteById(@PathVariable Long id) {
        return alternateRouteRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<AlternateRoute> updateAlternateRoute(@PathVariable Long id, @RequestBody AlternateRoute r) {
        if (!alternateRouteRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        r.setId(id); // ensure same ID
        AlternateRoute updated = alternateRouteRepository.save(r);
        return ResponseEntity.ok(updated);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAlternateRoute(@PathVariable Long id) {
        if (!alternateRouteRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        alternateRouteRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

