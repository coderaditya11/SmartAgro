package com.example.demo.farmer.controller;

import com.example.demo.farmer.entity.Farmer;
import com.example.demo.farmer.repository.FarmerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/farmers")
public class FarmerController {

    @Autowired
    private FarmerRepository farmerRepository;

    @PostMapping
    public Farmer createFarmer(@RequestBody Farmer farmer){
        return farmerRepository.save(farmer);
    }

    @GetMapping
    public List<Farmer> getAllFarmers(){
        return farmerRepository.findAll();
    }
}