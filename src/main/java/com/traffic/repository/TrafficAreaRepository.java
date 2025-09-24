package com.traffic.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.traffic.model.TrafficArea;

public interface TrafficAreaRepository extends JpaRepository<TrafficArea, Long> {
}
