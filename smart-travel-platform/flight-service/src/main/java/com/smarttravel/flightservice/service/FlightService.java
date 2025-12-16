package com.smarttravel.flightservice.service;

import org.springframework.stereotype.Service;
import java.util.List;

import com.smarttravel.flightservice.entity.Flight;
import com.smarttravel.flightservice.repository.FlightRepository;

@Service
public class FlightService {

    private final FlightRepository repo;

    public FlightService(FlightRepository repo) {
        this.repo = repo;
    }

    public Flight create(Flight flight) {
        return repo.save(flight);
    }

    public List<Flight> getAll() {
        return repo.findAll();
    }

    public Flight getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Flight not found"));
    }
}
