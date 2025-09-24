package com.traffic.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.traffic.model.VehicleCount;

public interface VehicleCountRepository extends JpaRepository<VehicleCount, Long>{

}
