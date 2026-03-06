	package com.example.bookingservice.bookingservice.Service;
	

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.bookingservice.bookingservice.Entity.Booking;
import com.example.bookingservice.bookingservice.Repository.BookingRepository;
import com.example.common.dto.BookingEvent;
	@Service
	public class BookingService {
	
	    @Autowired
	    private BookingRepository repo;
	
	    @Autowired
	    private RestTemplate  restTemplate;
	
	    @Autowired
	    private JmsTemplate jmsTemplate;
	
	    public Booking create(Booking booking){
	
	        Integer seats = restTemplate.getForObject(
	            "http://Inventory-Service/inventory/" + booking.getBusNo(),
	            Integer.class
	        );
	
	        if(seats < booking.getNoOfSeats()){
	            throw new RuntimeException("Seats not available");
	        }
	
	        booking.setStatus("PENDING");
	        booking.setLastupdatedate(new Date());
	        Booking saved = repo.save(booking);
	        
	        BookingEvent event = new BookingEvent(
	        	    saved.getBookingId(),
	        	    saved.getBusNo(),
	        	    saved.getNoOfSeats()
	        	);
	
	        jmsTemplate.convertAndSend("BOOKING_CREATED_QUEUE", event);
	
	        return saved;
	    }
	    
	    @JmsListener(destination = "PAYMENT_FAILED_QUEUE")
	    public void failBooking(BookingEvent event){

	        Booking booking = repo.findById(event.getBookingId())
	                              .orElseThrow();

	        booking.setStatus("FAILED");
	        repo.save(booking);
	    }
	    
	    @JmsListener(destination = "INVENTORY_UPDATED_QUEUE")
	    public void confirmBooking(BookingEvent event){

	        Booking booking = repo.findById(event.getBookingId())
	                              .orElseThrow();

	        booking.setStatus("CONFIRMED");

	        repo.save(booking);
	    }
	    
	    public Booking getBookingById(Long id) {
	        return repo.findById(id)
	                .orElseThrow(() -> new RuntimeException("Booking not found"));
	    }
	    
	}