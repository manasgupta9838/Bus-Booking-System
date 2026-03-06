package com.example.adminservice.adminservice.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.adminservice.adminservice.Entity.BusRoute;
import com.example.adminservice.adminservice.Repository.BusRouteRepository;


@RestController
@RequestMapping("/admin/routes")
public class AdminController {

    @Autowired
    private BusRouteRepository repo;

    @PostMapping("/save")
    public BusRoute add(@RequestBody BusRoute route){
        return repo.save(route);
    }

    @GetMapping("/{busNo}")
    public BusRoute get(@PathVariable String busNo){
        return repo.findById(busNo).orElseThrow();
    }
}