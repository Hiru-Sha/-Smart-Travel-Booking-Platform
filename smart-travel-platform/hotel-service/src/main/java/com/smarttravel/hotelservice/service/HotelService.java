package com.smarttravel.hotelservice.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.smarttravel.hotelservice.entity.Hotel;
import com.smarttravel.hotelservice.repository.HotelRepository;

@Service
public class HotelService {

    private final HotelRepository repo;

    public HotelService(HotelRepository repo) {
        this.repo = repo;
    }

    public Hotel save(Hotel hotel) {
        return repo.save(hotel);
    }

    public List<Hotel> findAll() {
        return repo.findAll();
    }

    public Hotel findById(Long id) {
        return repo.findById(id).orElse(null);
    }
}
