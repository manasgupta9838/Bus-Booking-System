package com.example.inventoryservice.inventoryservice.JMSListener;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

import com.example.common.dto.BookingEvent;
import com.example.inventoryservice.inventoryservice.Entity.BusInventory;
import com.example.inventoryservice.inventoryservice.Repository.BusInventoryRepository;

@Component
public class InventoryListener {

    @Autowired
    private BusInventoryRepository repo;
    
    @Autowired
    private JmsTemplate jmsTemplate;

    @JmsListener(destination = "PAYMENT_SUCCESS_QUEUE")
    public void updateInventory(BookingEvent event){

        BusInventory inv = repo.findById(event.getBusNo())
                               .orElseThrow();

        inv.setAvailableSeats(
            inv.getAvailableSeats() - event.getNoOfSeats()
        );

        repo.save(inv);

        // Send final event
        jmsTemplate.convertAndSend("INVENTORY_UPDATED_QUEUE", event);
    }
 
}