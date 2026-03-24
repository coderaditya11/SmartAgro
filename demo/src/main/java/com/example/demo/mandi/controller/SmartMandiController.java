package com.example.demo.mandi.controller;

import com.example.demo.mandi.service.SmartMandiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/mandi")
public class SmartMandiController {

    @Autowired
    private SmartMandiService smartmandiService;

    @GetMapping("/nearby-prices")
    public List<Map<String,Object>> getNearbyPrices(
            @RequestParam double lat,
            @RequestParam double lon){

        return smartmandiService
                .getNearbyMandiPrices(lat,lon);
    }
}