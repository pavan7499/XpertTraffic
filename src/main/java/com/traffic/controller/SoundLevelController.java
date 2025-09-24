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

import com.traffic.model.SoundLevel;
import com.traffic.repository.SoundLevelRepository;

@RestController
@RequestMapping("/sound-levels")
public class SoundLevelController {

    @Autowired
    private SoundLevelRepository soundLevelRepository;

    // ✅ Create
    @PostMapping
    public SoundLevel createSoundLevel(@RequestBody SoundLevel s) {
        return soundLevelRepository.save(s);
    }

    // ✅ Read All
    @GetMapping
    public List<SoundLevel> getAllSoundLevels() {
        return soundLevelRepository.findAll();
    }

    // ✅ Read by ID
    @GetMapping("/{id}")
    public SoundLevel getSoundLevelById(@PathVariable int id) {
        return soundLevelRepository.findById((long) id).orElse(null);
    }

    // ✅ Update
    @PutMapping("/{id}")
    public SoundLevel updateSoundLevel(@PathVariable int id, @RequestBody SoundLevel updated) {
        updated.setId(id);
        return soundLevelRepository.save(updated);
    }

    // ✅ Delete
    @DeleteMapping("/{id}")
    public void deleteSoundLevel(@PathVariable int id) {
        soundLevelRepository.deleteById((long) id);
    }
}
