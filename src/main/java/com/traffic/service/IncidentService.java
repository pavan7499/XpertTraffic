package com.traffic.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.traffic.model.Incident;
import com.traffic.repository.IncidentRepository;

@Service
public class IncidentService {

    private final IncidentRepository incidentRepository;

    // Constructor
    public IncidentService(IncidentRepository incidentRepository) {
        this.incidentRepository = incidentRepository;
    }

    // Create
    public Incident saveIncident(Incident incident) {
        return incidentRepository.save(incident);
    }

    // Read all
    public List<Incident> getAllIncidents() {
        return incidentRepository.findAll();
    }

    // Read by id
    public Optional<Incident> getIncidentById(Long id) {
        return incidentRepository.findById(id);
    }

    // Update
    public Incident updateIncident(Long id, Incident updatedIncident) {
        return incidentRepository.findById(id).map(incident -> {
            incident.setIncidentType(updatedIncident.getIncidentType());
            incident.setDescription(updatedIncident.getDescription());
            return incidentRepository.save(incident);
        }).orElse(null);
    }

    // Delete
    public void deleteIncident(Long id) {
        incidentRepository.deleteById(id);
    }
}
