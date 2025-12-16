package com.smarttravel.flightservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smarttravel.flightservice.entity.Flight;

public interface FlightRepository extends JpaRepository<Flight, Long> {
}
