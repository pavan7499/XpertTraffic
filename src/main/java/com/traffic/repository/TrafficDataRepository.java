package com.traffic.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.traffic.model.TrafficData;

public interface TrafficDataRepository extends JpaRepository<TrafficData, Integer>{

}
