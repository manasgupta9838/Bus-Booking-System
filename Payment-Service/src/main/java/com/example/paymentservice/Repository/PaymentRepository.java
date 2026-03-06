package com.example.paymentservice.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.paymentservice.Entity.Payment;



public interface PaymentRepository extends JpaRepository<Payment, Long> {
	
	

    List<Payment> findByBookingId(Long bookingId);
}

