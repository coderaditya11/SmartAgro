package com.example.demo.weather.service;

import com.example.demo.weather.dto.WeatherResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class WeatherService {

    private final String API_KEY = "55913ed1ccc68518ba58fa08bacae865";

    public WeatherResponse getWeather(double lat, double lon) {

        String url =
                "https://api.openweathermap.org/data/2.5/weather?lat="
                        + lat + "&lon=" + lon +
                        "&appid=" + API_KEY +
                        "&units=metric";

        RestTemplate restTemplate = new RestTemplate();

        Map<String,Object> response =
                restTemplate.getForObject(url, Map.class);

        Map<String,Object> main =
                (Map<String,Object>) response.get("main");

        double temperature =
                Double.parseDouble(main.get("temp").toString());

        double humidity =
                Double.parseDouble(main.get("humidity").toString());

        double rainfall = 0;

        if(response.containsKey("rain")){

            Map<String,Object> rain =
                    (Map<String,Object>) response.get("rain");

            if(rain.containsKey("1h")){
                rainfall =
                        Double.parseDouble(rain.get("1h").toString());
            }
        }

        return new WeatherResponse(
                temperature,
                humidity,
                rainfall
        );
    }
}