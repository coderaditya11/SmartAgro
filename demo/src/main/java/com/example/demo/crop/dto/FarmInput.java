package com.example.demo.crop.dto;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FarmInput {

    private String soilType;
    private double lat;
    private double lon;
    private double ph;
    private String season;

}
