package com.example.paymentservice.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

import com.example.common.dto.BookingEvent;
import com.example.paymentservice.Entity.Payment;
import com.example.paymentservice.Repository.PaymentRepository;


@Component
public class PaymentListener {

    @Autowired
    private PaymentRepository repo;

    @Autowired
    private JmsTemplate jmsTemplate;

    @JmsListener(destination = "BOOKING_CREATED_QUEUE")
    public void processPayment(BookingEvent event){

        boolean success = true; // simulate

        if(success){
            jmsTemplate.convertAndSend("PAYMENT_SUCCESS_QUEUE", event);
        } else {
            jmsTemplate.convertAndSend("PAYMENT_FAILED_QUEUE", event);
        }
    }
}