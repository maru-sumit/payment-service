package com.kmit.ecom.payment.controller;


import com.kmit.ecom.payment.entity.Payment;
import com.kmit.ecom.payment.service.PaymentService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService service;

    @PostMapping
    public ResponseEntity<Payment> pay(@RequestBody PaymentRequest request) {
        return ResponseEntity.ok(
                service.processPayment(request.getOrderId(), request.getAmount())
        );
    }

    @Data
    static class PaymentRequest {
        private Long orderId;
        private BigDecimal amount;
    }
}
