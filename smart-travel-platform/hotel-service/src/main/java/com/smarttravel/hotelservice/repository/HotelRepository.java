package com.smarttravel.hotelservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smarttravel.hotelservice.entity.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
}
