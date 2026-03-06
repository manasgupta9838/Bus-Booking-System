package com.example.bookingservice.bookingservice.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bookingservice.bookingservice.Entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {}