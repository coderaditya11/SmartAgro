package com.example.demo.crop.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "crop_requirements")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Crop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String season;
    private String soilType;
    private double minTemp;
    private double maxTemp;
    private double minRainfall;
    private double maxRainfall;

    private double minPh;
    private double maxPh;

    private double minHumidity;
    private double maxHumidity;

    private int growthDuration;


}
