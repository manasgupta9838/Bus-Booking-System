package com.example.inventoryservice.inventoryservice.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.inventoryservice.inventoryservice.Entity.BusInventory;

public interface BusInventoryRepository extends JpaRepository<BusInventory, String> {}