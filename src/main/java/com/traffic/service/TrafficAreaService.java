package com.traffic.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.traffic.model.TrafficArea;
import com.traffic.repository.TrafficAreaRepository;

@Service
public class TrafficAreaService {

    private final TrafficAreaRepository trafficAreaRepository;

    // Constructor
    public TrafficAreaService(TrafficAreaRepository trafficAreaRepository) {
        this.trafficAreaRepository = trafficAreaRepository;
    }

    // Create
    public TrafficArea saveTrafficArea(TrafficArea trafficArea) {
        return trafficAreaRepository.save(trafficArea);
    }

    // Read all
    public List<TrafficArea> getAllTrafficAreas() {
        return trafficAreaRepository.findAll();
    }

    // Read by id
    public Optional<TrafficArea> getTrafficAreaById(Long id) {
        return trafficAreaRepository.findById(id);
    }

    // Update
    public TrafficArea updateTrafficArea(Long id, TrafficArea updatedArea) {
        return trafficAreaRepository.findById(id).map(area -> {
            area.setAreaName(updatedArea.getAreaName());
            area.setCongestionLevel(updatedArea.getCongestionLevel());
            return trafficAreaRepository.save(area);
        }).orElse(null);
    }

    // Delete
    public void deleteTrafficArea(Long id) {
        trafficAreaRepository.deleteById(id);
    }
}
