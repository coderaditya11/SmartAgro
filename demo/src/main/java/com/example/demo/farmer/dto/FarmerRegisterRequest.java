package com.example.demo.farmer.dto;

import lombok.Data;

@Data
public class FarmerRegisterRequest {


    private String name;
    private String email;
    private String password;

    private String village;
    private String district;

    private double landArea;
    private String soilType;
    private String irrigationType;

}
