package com.example.demo.weather.dto;


import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WeatherResponse {

    private double temperature;
    private double humidity;
    private double rainfall;

}
