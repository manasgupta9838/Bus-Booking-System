package com.example.paymentservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.paymentservice.Entity.Payment;
import com.example.paymentservice.Repository.PaymentRepository;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentRepository repo;

    @GetMapping("/{bookingId}")
    public List<Payment> getPayment(
            @PathVariable Long bookingId){
        return repo.findByBookingId(bookingId);
    }

    @GetMapping
    public List<Payment> getAll(){
        return repo.findAll();
    }
}