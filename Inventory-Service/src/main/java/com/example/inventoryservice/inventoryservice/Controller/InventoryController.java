package com.example.inventoryservice.inventoryservice.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.inventoryservice.inventoryservice.Entity.BusInventory;
import com.example.inventoryservice.inventoryservice.Repository.BusInventoryRepository;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private BusInventoryRepository repo;

    @PostMapping
    public BusInventory add(@RequestBody BusInventory inv){
        return repo.save(inv);
    }

    @GetMapping("/{busNo}")
    public Integer getSeats(@PathVariable String busNo){
        return repo.findById(busNo)
                   .map(BusInventory::getAvailableSeats)
                   .orElse(0);
    }
}