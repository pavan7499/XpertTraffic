package com.traffic.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.traffic.model.TrafficTiming;

public interface TrafficTimingRepository extends JpaRepository<TrafficTiming, Long>{

}
