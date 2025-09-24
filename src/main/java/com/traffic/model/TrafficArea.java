package com.traffic.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class TrafficArea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;   // Always Long for JPA IDs

    private String areaName;
    private String congestionLevel;

    // ===== Getters & Setters =====
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getAreaName() {
        return areaName;
    }
    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public String getCongestionLevel() {
        return congestionLevel;
    }
    public void setCongestionLevel(String congestionLevel) {
        this.congestionLevel = congestionLevel;
    }
}
