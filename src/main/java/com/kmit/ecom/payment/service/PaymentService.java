package com.kmit.ecom.payment.service;

import com.kmit.ecom.payment.entity.Payment;
import com.kmit.ecom.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository repository;

    public Payment processPayment(Long orderId, BigDecimal amount) {

        boolean success = new Random().nextBoolean();
        String status = success ? "SUCCESS" : "FAILED";

        Payment payment = Payment.builder()
                .orderId(orderId)
                .amount(amount)
                .status(status)
                .createdAt(LocalDateTime.now())
                .build();

        return repository.save(payment);
    }
}
