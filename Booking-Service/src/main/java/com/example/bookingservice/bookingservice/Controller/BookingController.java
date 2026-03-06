package com.example.bookingservice.bookingservice.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bookingservice.bookingservice.Entity.Booking;
import com.example.bookingservice.bookingservice.Service.BookingService;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService service;

    @PostMapping
    public Booking create(@RequestBody Booking booking){
        return service.create(booking);
    }
    
    @GetMapping("/{id}")
    public Booking getStatus(@PathVariable Long id) {
        return service.getBookingById(id);
    }
}