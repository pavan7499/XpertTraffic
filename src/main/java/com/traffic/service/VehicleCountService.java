package com.traffic.service;

import com.traffic.model.VehicleCount;
import com.traffic.repository.VehicleCountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleCountService {

    @Autowired
    private VehicleCountRepository vehicleCountRepository;

    // Save or update a VehicleCount record
    public VehicleCount saveVehicleCount(VehicleCount vehicleCount) {
        return vehicleCountRepository.save(vehicleCount);
    }

    // Get all VehicleCount records
    public List<VehicleCount> getAllVehicleCounts() {
        return vehicleCountRepository.findAll();
    }

    // Get a VehicleCount by ID
    public Optional<VehicleCount> getVehicleCountById(Long id) {
        return vehicleCountRepository.findById(id);
    }

    // Delete a VehicleCount by ID
    public void deleteVehicleCount(Long id) {
        vehicleCountRepository.deleteById(id);
    }
}
