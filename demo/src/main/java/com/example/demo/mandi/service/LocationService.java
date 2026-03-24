package com.example.demo.mandi.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class LocationService {

    private final String WEATHER_API_KEY = "55913ed1ccc68518ba58fa08bacae865";

    public Map<String,String> getLocationDetails(double lat, double lon){

        String url =
                "http://api.openweathermap.org/geo/1.0/reverse?lat="
                        + lat + "&lon=" + lon
                        + "&limit=1&appid=" + WEATHER_API_KEY;

        RestTemplate restTemplate = new RestTemplate();

        List<Map<String,Object>> response =
                restTemplate.getForObject(url, List.class);

        Map<String,Object> location = response.get(0);

        String district = (String) location.get("name");
        String state = (String) location.get("state");

        Map<String,String> result = new HashMap<>();
        result.put("district", district);
        result.put("state", state);

        return result;
    }
}