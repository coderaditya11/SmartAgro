package com.example.demo.weather.controller;

import com.example.demo.weather.dto.WeatherResponse;
import com.example.demo.weather.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {


    @Autowired
    private WeatherService weatherService;

    @GetMapping("/coordinates")
    public WeatherResponse getWeather(@RequestParam double lat,@RequestParam double lon){

        return weatherService.getWeather(lat,lon);
    }
}
