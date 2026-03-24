package com.example.demo.mandi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class SmartMandiService {

    @Autowired
    private LocationService locationService;

    @Autowired
   private MandiDataProvider mandiDataProvider;

    public List<Map<String,Object>> getNearbyMandiPrices(
            double lat,double lon
    ){
        // Step 1: Get district & state
        Map<String,String> location = locationService.getLocationDetails(lat,lon);

        String district = location.get("district");
        String state = location.get("state");

        // Step 2: Fetch filtered mandi prices
        return mandiDataProvider.fetchMandiPrices(state,district);


    }
}
