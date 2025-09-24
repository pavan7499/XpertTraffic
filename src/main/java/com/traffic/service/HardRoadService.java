package com.traffic.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.traffic.model.HardRoad;
import com.traffic.repository.HardRoadRepository;

@Service
public class HardRoadService {

    private final HardRoadRepository hardRoadRepository;

    // Constructor
    public HardRoadService(HardRoadRepository hardRoadRepository) {
        this.hardRoadRepository = hardRoadRepository;
    }

    // Create
    public HardRoad saveHardRoad(HardRoad hardRoad) {
        return hardRoadRepository.save(hardRoad);
    }

    // Read all
    public List<HardRoad> getAllHardRoads() {
        return hardRoadRepository.findAll();
    }

    // Read by id
    public Optional<HardRoad> getHardRoadById(Long id) {
        return hardRoadRepository.findById(id);
    }

    // Update
    public HardRoad updateHardRoad(Long id, HardRoad updatedRoad) {
        return hardRoadRepository.findById(id).map(road -> {
            road.setRoadName(updatedRoad.getRoadName());
            road.setRoadcondition(updatedRoad.getRoadcondition());
            return hardRoadRepository.save(road);
        }).orElse(null);
    }

    // Delete
    public void deleteHardRoad(Long id) {
        hardRoadRepository.deleteById(id);
    }
}
