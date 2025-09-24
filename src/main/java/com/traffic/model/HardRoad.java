package com.traffic.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class HardRoad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roadName;
    private String roadcondition;

    // Getters & Setters
    public Long getId() {
        return id;
    }
    public void setId(long id2) {
        this.id = id2;
    }

    public String getRoadName() {
        return roadName;
    }
    public void setRoadName(String roadName) {
        this.roadName = roadName;
    }

    public String getRoadcondition() {
        return roadcondition;
    }
    public void setRoadcondition(String condition) {
        this.roadcondition = condition;
    }
}

