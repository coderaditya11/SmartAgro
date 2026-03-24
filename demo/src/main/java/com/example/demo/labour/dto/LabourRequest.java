package com.example.demo.labour.dto;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LabourRequest {

    private String skill;
    private int workersNeeded;
    private double landSize;
    private String purpose;
    private String village;
}
