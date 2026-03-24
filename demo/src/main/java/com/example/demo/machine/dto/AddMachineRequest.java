package com.example.demo.machine.dto;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddMachineRequest {
    private String name;
    private String category;
    private String purpose;
    private double capacityPerHour;
    private double rentPricePerHour;
    private String soilTypeSupported;
    private String district;
    private String state;
    private Long ownerId;
}
