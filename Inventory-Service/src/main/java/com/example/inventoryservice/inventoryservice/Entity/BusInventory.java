package com.example.inventoryservice.inventoryservice.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data

public class BusInventory {

    @Id
    private String busNo;
    private int availableSeats;
}