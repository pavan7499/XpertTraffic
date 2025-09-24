package com.traffic.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.traffic.model.BestTime;
import com.traffic.repository.BestTimeRepository;

@Service
public class BestTimeService {

    private final BestTimeRepository bestTimeRepository;

    // Constructor
    public BestTimeService(BestTimeRepository bestTimeRepository) {
        this.bestTimeRepository = bestTimeRepository;
    }

    // Create
    public BestTime saveBestTime(BestTime bestTime) {
        return bestTimeRepository.save(bestTime);
    }

    // Read all
    public List<BestTime> getAllBestTimes() {
        return bestTimeRepository.findAll();
    }

    // Read by id
    public Optional<BestTime> getBestTimeById(Long id) {
        return bestTimeRepository.findById(id);
    }

    // Update
    public BestTime updateBestTime(Integer id, BestTime updatedBestTime) {
        return bestTimeRepository.findById(id).map(bestTime -> {
            bestTime.setAreaName(updatedBestTime.getAreaName());
            bestTime.setBestTravelTime(updatedBestTime.getBestTravelTime());
            return bestTimeRepository.save(bestTime);
        }).orElse(null);
    }

    // Delete
    public void deleteBestTime(Integer id) {
        bestTimeRepository.deleteById(id);
    }
}
