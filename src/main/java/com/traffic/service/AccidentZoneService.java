package com.traffic.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.traffic.model.AccidentZone;
import com.traffic.repository.AccidentZoneRepository;

@Service
public class AccidentZoneService {

    private final AccidentZoneRepository accidentZoneRepository;

    public AccidentZoneService(AccidentZoneRepository accidentZoneRepository) {
        this.accidentZoneRepository = accidentZoneRepository;
    }

    public AccidentZone saveAccidentZone(AccidentZone accidentZone) {
        return accidentZoneRepository.save(accidentZone);
    }

    public List<AccidentZone> getAllAccidentZones() {
        return accidentZoneRepository.findAll();
    }

    public Optional<AccidentZone> getAccidentZoneById(Long id) {
        return accidentZoneRepository.findById(id);
    }

    public AccidentZone updateAccidentZone(Long id, AccidentZone updatedZone) {
        return accidentZoneRepository.findById(id).map(zone -> {
            zone.setDescription(updatedZone.getDescription());
            zone.setZoneType(updatedZone.getZoneType());
            return accidentZoneRepository.save(zone);
        }).orElse(null);
    }

    public void deleteAccidentZone(Long id) {
        accidentZoneRepository.deleteById(id);
    }
}
