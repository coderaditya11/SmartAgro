package com.example.demo.labour.dto;

import lombok.Data;

@Data
public class LabourRegisterRequest {
    private String name;
    private String email;
    private String password;

    private String village;
    private String skill;

    private double dailyWage;

    private Double latitude;
    private Double longitude;
}
