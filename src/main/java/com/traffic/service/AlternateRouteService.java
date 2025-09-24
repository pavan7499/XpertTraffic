package com.traffic.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.traffic.model.AlternateRoute;
import com.traffic.repository.AlternateRouteRepository;

@Service
public class AlternateRouteService {

    private final AlternateRouteRepository alternateRouteRepository;

    // Constructor
    public AlternateRouteService(AlternateRouteRepository alternateRouteRepository) {
        this.alternateRouteRepository = alternateRouteRepository;
    }

    // Create
    public AlternateRoute saveAlternateRoute(AlternateRoute route) {
        return alternateRouteRepository.save(route);
    }

    // Read all
    public List<AlternateRoute> getAllAlternateRoutes() {
        return alternateRouteRepository.findAll();
    }

    // Read by id
    public Optional<AlternateRoute> getAlternateRouteById(Long id) {
        return alternateRouteRepository.findById(id);
    }

    // Update
    public AlternateRoute updateAlternateRoute(Long id, AlternateRoute updatedRoute) {
        return alternateRouteRepository.findById(id).map(route -> {
            route.setStartPoint(updatedRoute.getStartPoint());
            route.setEndPoint(updatedRoute.getEndPoint());
            route.setRouteDetails(updatedRoute.getRouteDetails());
            return alternateRouteRepository.save(route);
        }).orElse(null);
    }

    // Delete
    public void deleteAlternateRoute(Long id) {
        alternateRouteRepository.deleteById(id);
    }
}
