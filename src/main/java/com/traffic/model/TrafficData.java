package com.traffic.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class TrafficData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String areaName;
    private int vehicleCount;

    // Getters & Setters
    public Integer getId() {
        return id;
    }
    public void setId(Integer id2) {
        this.id = id2;
    }

    public String getAreaName() {
        return areaName;
    }
    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public int getVehicleCount() {
        return vehicleCount;
    }
    public void setVehicleCount(int vehicleCount) {
        this.vehicleCount = vehicleCount;
    }
}
