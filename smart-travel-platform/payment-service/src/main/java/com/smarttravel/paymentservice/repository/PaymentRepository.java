package com.smarttravel.paymentservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smarttravel.paymentservice.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
