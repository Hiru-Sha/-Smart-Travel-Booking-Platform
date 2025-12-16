package com.smarttravel.bookingservice.controller;

import org.springframework.web.bind.annotation.*;
import com.smarttravel.bookingservice.entity.Booking;
import com.smarttravel.bookingservice.service.BookingService;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @PostMapping
    public Booking create(@RequestBody Booking booking) {
        return service.createBooking(booking);
    }

    @PostMapping("/{id}/confirm")
public String confirmBooking(@PathVariable Long id) {
    return "Booking " + id + " confirmed";
}

}
