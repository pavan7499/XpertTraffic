package com.traffic.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.traffic.model.BestTime;
public interface BestTimeRepository extends JpaRepository<BestTime, Integer>{

	Optional<BestTime> findById(Long id);


}
