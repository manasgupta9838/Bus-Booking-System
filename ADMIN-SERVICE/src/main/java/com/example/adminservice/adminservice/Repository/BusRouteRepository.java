package com.example.adminservice.adminservice.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.adminservice.adminservice.Entity.BusRoute;

public interface BusRouteRepository extends JpaRepository<BusRoute, String> {}