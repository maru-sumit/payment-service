package com.kmit.ecom.payment.repository;


import com.kmit.ecom.payment.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
