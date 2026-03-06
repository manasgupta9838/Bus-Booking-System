package com.example.adminservice.adminservice.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class BusRoute {
    @Id
    private String busNo;
    private String source;
    private String destination;
    private double price;
    private int totalSeats;
}