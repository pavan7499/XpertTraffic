package com.traffic.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class BestTime {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String areaName;
    private String bestTravelTime;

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

    public String getBestTravelTime() {
        return bestTravelTime;
    }
    public void setBestTravelTime(String bestTravelTime) {
        this.bestTravelTime = bestTravelTime;
    }
}

