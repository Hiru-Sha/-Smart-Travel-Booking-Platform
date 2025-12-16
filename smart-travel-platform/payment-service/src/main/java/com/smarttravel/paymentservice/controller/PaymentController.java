package com.smarttravel.paymentservice.controller;

import org.springframework.web.bind.annotation.*;
import com.smarttravel.paymentservice.dto.PaymentRequest;
import com.smarttravel.paymentservice.entity.Payment;
import com.smarttravel.paymentservice.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping
    public Payment makePayment(@RequestBody PaymentRequest request) {
        return service.processPayment(request);
    }

    @GetMapping
    public Iterable<Payment> getAllPayments() {
        return service.getAllPayments();
    }
}
