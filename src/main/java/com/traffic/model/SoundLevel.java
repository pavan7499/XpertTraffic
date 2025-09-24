package com.traffic.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class SoundLevel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String areaName;
    private String noiseLevel;

    // Getters & Setters
    public Long getId() {
        return id;
    }
    public void setId(long id2) {
        this.id = id2;
    }

    public String getAreaName() {
        return areaName;
    }
    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public String getNoiseLevel() {
        return noiseLevel;
    }
    public void setNoiseLevel(String noiseLevel) {
        this.noiseLevel = noiseLevel;
    }
}

