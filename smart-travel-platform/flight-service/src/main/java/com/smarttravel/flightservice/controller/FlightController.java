package com.smarttravel.flightservice.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.smarttravel.flightservice.entity.Flight;
import com.smarttravel.flightservice.service.FlightService;

@RestController
@RequestMapping("/flights")
public class FlightController {

    private final FlightService service;

    public FlightController(FlightService service) {
        this.service = service;
    }

    @PostMapping
    public Flight createFlight(@RequestBody Flight flight) {
        return service.create(flight);
    }

    @GetMapping
    public List<Flight> getAllFlights() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Flight getFlightById(@PathVariable Long id) {
        return service.getById(id);
    }
}
