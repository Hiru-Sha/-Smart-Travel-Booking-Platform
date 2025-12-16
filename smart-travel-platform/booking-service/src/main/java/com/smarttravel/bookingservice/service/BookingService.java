package com.smarttravel.bookingservice.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import com.smarttravel.bookingservice.client.FlightClient;
import com.smarttravel.bookingservice.client.HotelClient;
import com.smarttravel.bookingservice.entity.Booking;
import com.smarttravel.bookingservice.repository.BookingRepository;

@Service
public class BookingService {

    private final BookingRepository repo;
    private final FlightClient flightClient;
    private final HotelClient hotelClient;
    private final WebClient webClient;

    public BookingService(
        BookingRepository repo,
        FlightClient flightClient,
        HotelClient hotelClient,
        WebClient webClient
    ) {
        this.repo = repo;
        this.flightClient = flightClient;
        this.hotelClient = hotelClient;
        this.webClient = webClient;
    }

    public Booking createBooking(Booking booking) {

        // Validate user
        webClient.get()
            .uri("http://localhost:8081/users/" + booking.getUserId())
            .retrieve()
            .bodyToMono(Object.class)
            .block();

        // Check flight
        flightClient.getFlight(booking.getFlightId());

        // Check hotel
        hotelClient.getHotel(booking.getHotelId());

        // Set status and total amount
        booking.setStatus("CONFIRMED");
        booking.setTotalAmount(10000);

        return repo.save(booking);
    }
}
