package com.example.demo.machine.dto;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MachineResponse {

    private String machineName;
    private String category;
    private double capacityPerHour;
    private double hoursRequired;


}
