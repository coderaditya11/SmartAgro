package com.example.demo.mandi.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class MockMandiDataService implements MandiDataProvider {
    @Override
    public List<Map<String, Object>> fetchMandiPrices(String state, String district) {
        List<Map<String,Object>> prices = new ArrayList<>();

        Map<String,Object> wheat = new HashMap<>();
        wheat.put("state", state);
        wheat.put("district", district);
        wheat.put("market", district + " Mandi");
        wheat.put("commodity", "Wheat");
        wheat.put("modal_price", "2300");

        Map<String,Object> rice = new HashMap<>();
        rice.put("state", state);
        rice.put("district", district);
        rice.put("market", district + " Mandi");
        rice.put("commodity", "Rice");
        rice.put("modal_price", "2100");

        Map<String,Object> maize = new HashMap<>();
        maize.put("state", state);
        maize.put("district", district);
        maize.put("market", district + " Mandi");
        maize.put("commodity", "Maize");
        maize.put("modal_price", "1800");

        prices.add(wheat);
        prices.add(rice);
        prices.add(maize);

        return prices;
    }
}
