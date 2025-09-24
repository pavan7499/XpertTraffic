package com.traffic.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.traffic.model.SoundLevel;
import com.traffic.repository.SoundLevelRepository;

@Service
public class SoundLevelService {

    private final SoundLevelRepository soundLevelRepository;

    // Constructor
    public SoundLevelService(SoundLevelRepository soundLevelRepository) {
        this.soundLevelRepository = soundLevelRepository;
    }

    // Create
    public SoundLevel saveSoundLevel(SoundLevel soundLevel) {
        return soundLevelRepository.save(soundLevel);
    }

    // Read all
    public List<SoundLevel> getAllSoundLevels() {
        return soundLevelRepository.findAll();
    }

    // Read by id
    public Optional<SoundLevel> getSoundLevelById(Long id) {
        return soundLevelRepository.findById(id);
    }

    // Update
    public SoundLevel updateSoundLevel(Long id, SoundLevel updatedSoundLevel) {
        return soundLevelRepository.findById(id).map(level -> {
            level.setAreaName(updatedSoundLevel.getAreaName());
            level.setNoiseLevel(updatedSoundLevel.getNoiseLevel());
            return soundLevelRepository.save(level);
        }).orElse(null);
    }

    // Delete
    public void deleteSoundLevel(Long id) {
        soundLevelRepository.deleteById(id);
    }
}
