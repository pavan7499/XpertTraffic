package com.traffic.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.traffic.model.Incident;
import com.traffic.repository.IncidentRepository;

import java.util.List;

@RestController
@RequestMapping("/incidents")
public class IncidentController {

    @Autowired
    private IncidentRepository incidentRepository;

    // ✅ Report new incident
    @PostMapping("/report")
    public Incident reportIncident(@RequestBody Incident incident) {
        return incidentRepository.save(incident);
    }

    // ✅ Get all incidents
    @GetMapping
    public List<Incident> getAllIncidents() {
        return incidentRepository.findAll();
    }
}
