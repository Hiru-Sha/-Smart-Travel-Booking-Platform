package com.smarttravel.paymentservice.service;

import org.springframework.stereotype.Service;
import java.time.LocalDate;

import com.smarttravel.paymentservice.dto.PaymentRequest;
import com.smarttravel.paymentservice.entity.Payment;
import com.smarttravel.paymentservice.repository.PaymentRepository;

@Service
public class PaymentService {

    private final PaymentRepository repo;

    public PaymentService(PaymentRepository repo) {
        this.repo = repo;
    }

    public Payment processPayment(PaymentRequest request) {
        Payment payment = new Payment();
        payment.setBookingId(request.getBookingId());
        payment.setAmount(request.getAmount());
        payment.setStatus("SUCCESS");
        payment.setPaymentDate(LocalDate.now());

        return repo.save(payment);
    }

    public Iterable<Payment> getAllPayments() {
        return repo.findAll();
    }
}
