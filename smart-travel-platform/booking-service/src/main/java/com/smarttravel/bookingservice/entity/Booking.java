package com.smarttravel.bookingservice.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long flightId;
    private Long hotelId;
    private LocalDate travelDate;
    private double totalAmount;
    private String status;

    public Booking() {}

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public Long getFlightId() { return flightId; }
    public Long getHotelId() { return hotelId; }
    public LocalDate getTravelDate() { return travelDate; }
    public double getTotalAmount() { return totalAmount; }
    public String getStatus() { return status; }

    public void setId(Long id) { this.id = id; }
    public void setUserId(Long userId) { this.userId = userId; }
    public void setFlightId(Long flightId) { this.flightId = flightId; }
    public void setHotelId(Long hotelId) { this.hotelId = hotelId; }
    public void setTravelDate(LocalDate travelDate) { this.travelDate = travelDate; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    public void setStatus(String status) { this.status = status; }
}
