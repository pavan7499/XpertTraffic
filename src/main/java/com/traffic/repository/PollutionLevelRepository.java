package com.traffic.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.traffic.model.PollutionLevel;

public interface PollutionLevelRepository extends JpaRepository<PollutionLevel,Long>{

}
