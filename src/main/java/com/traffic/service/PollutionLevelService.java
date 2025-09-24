package com.traffic.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.traffic.model.PollutionLevel;
import com.traffic.repository.PollutionLevelRepository;

@Service
public class PollutionLevelService {

    private final PollutionLevelRepository pollutionLevelRepository;

    // Constructor
    public PollutionLevelService(PollutionLevelRepository pollutionLevelRepository) {
        this.pollutionLevelRepository = pollutionLevelRepository;
    }

    // Create
    public PollutionLevel savePollutionLevel(PollutionLevel pollutionLevel) {
        return pollutionLevelRepository.save(pollutionLevel);
    }

    // Read all
    public List<PollutionLevel> getAllPollutionLevels() {
        return pollutionLevelRepository.findAll();
    }

    // Read by id
    public Optional<PollutionLevel> getPollutionLevelById(Long id) {
        return pollutionLevelRepository.findById(id);
    }

    // Update
    public PollutionLevel updatePollutionLevel(Long id, PollutionLevel updatedPollutionLevel) {
        return pollutionLevelRepository.findById(id).map(level -> {
            level.setAreaName(updatedPollutionLevel.getAreaName());
            level.setPollutionIndex(updatedPollutionLevel.getPollutionIndex());
            return pollutionLevelRepository.save(level);
        }).orElse(null);
    }

    // Delete
    public void deletePollutionLevel(Long id) {
        pollutionLevelRepository.deleteById(id);
    }
}
