package com.traffic.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.traffic.model.TrafficData;
import com.traffic.repository.TrafficDataRepository;

@Service
public class TrafficDataService {

    private final TrafficDataRepository trafficDataRepository;

    // Constructor
    public TrafficDataService(TrafficDataRepository trafficDataRepository) {
        this.trafficDataRepository = trafficDataRepository;
    }

    // Create
    public TrafficData saveTrafficData(TrafficData trafficData) {
        return trafficDataRepository.save(trafficData);
    }

    // Read all
    public List<TrafficData> getAllTrafficData() {
        return trafficDataRepository.findAll();
    }

    // Read by id
    public Optional<TrafficData> getTrafficDataById(Integer id) {
        return trafficDataRepository.findById(id);
    }

    // Update
    public TrafficData updateTrafficData(Integer id, TrafficData updatedData) {
        return trafficDataRepository.findById(id).map(data -> {
            data.setAreaName(updatedData.getAreaName());
            data.setVehicleCount(updatedData.getVehicleCount());
            return trafficDataRepository.save(data);
        }).orElse(null);
    }

    // Delete
    public void deleteTrafficData(Integer id) {
        trafficDataRepository.deleteById(id);
    }
}
