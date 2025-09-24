package com.traffic.service;

import com.traffic.model.TrafficTiming;
import com.traffic.repository.TrafficTimingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TrafficTimingService {

    @Autowired
    private TrafficTimingRepository trafficTimingRepository;

    // Save or update a TrafficTiming record
    public TrafficTiming saveTrafficTiming(TrafficTiming trafficTiming) {
        return trafficTimingRepository.save(trafficTiming);
    }

    // Get all TrafficTiming records
    public List<TrafficTiming> getAllTrafficTimings() {
        return trafficTimingRepository.findAll();
    }

    // Get a TrafficTiming by ID
    public Optional<TrafficTiming> getTrafficTimingById(Long id) {
        return trafficTimingRepository.findById(id);
    }

    // Delete a TrafficTiming by ID
    public void deleteTrafficTiming(Long id) {
        trafficTimingRepository.deleteById(id);
    }
}
