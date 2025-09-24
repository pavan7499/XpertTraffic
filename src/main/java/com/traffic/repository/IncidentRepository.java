package com.traffic.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.traffic.model.Incident;

public interface IncidentRepository extends JpaRepository<Incident, Long>{

	
	

}
