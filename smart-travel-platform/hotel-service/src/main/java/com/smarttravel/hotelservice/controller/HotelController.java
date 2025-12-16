package com.smarttravel.hotelservice.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.smarttravel.hotelservice.entity.Hotel;
import com.smarttravel.hotelservice.service.HotelService;

@RestController
@RequestMapping("/hotels")
public class HotelController {

    private final HotelService service;

    public HotelController(HotelService service) {
        this.service = service;
    }

    @PostMapping
    public Hotel create(@RequestBody Hotel hotel) {
        return service.save(hotel);
    }

    @GetMapping
    public List<Hotel> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Hotel getById(@PathVariable Long id) {
        return service.findById(id);
    }
}
