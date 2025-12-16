package com.smarttravel.bookingservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smarttravel.bookingservice.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
