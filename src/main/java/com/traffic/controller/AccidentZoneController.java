package com.traffic.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.traffic.model.AccidentZone;
import com.traffic.repository.AccidentZoneRepository;

@RestController
@RequestMapping("/accident-zones")
public class AccidentZoneController {

    @Autowired
    private AccidentZoneRepository accidentZoneRepository;

    @PostMapping
    public AccidentZone createAccidentZone(@RequestBody AccidentZone a) {
        return accidentZoneRepository.save(a);
    }

    @GetMapping
    public List<AccidentZone> getAllAccidentZones() {
        return accidentZoneRepository.findAll();
    }

    @GetMapping("/{id}")
    public AccidentZone getAccidentZoneById(@PathVariable Long id) {
        return accidentZoneRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public AccidentZone updateAccidentZone(@PathVariable Long id, @RequestBody AccidentZone updated) {
        updated.setId(id);
        return accidentZoneRepository.save(updated);
    }

    @DeleteMapping("/{id}")
    public void deleteAccidentZone(@PathVariable Long id) {
        accidentZoneRepository.deleteById(id);
    }
}

