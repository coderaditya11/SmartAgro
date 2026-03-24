package com.example.demo.labour.dto;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LabourResponse {
    private Long id;
    private String name;
    private String skill;
    private double dailyWage;
    private boolean available;
}
