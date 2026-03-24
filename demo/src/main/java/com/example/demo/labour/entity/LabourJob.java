package com.example.demo.labour.entity;

import com.example.demo.farmer.entity.Farmer;
import jakarta.persistence.*;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class LabourJob {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Farmer farmerId;

    private String village;

    private String skill;

    private int workersNeeded;

    private double wagePerDay;

    private String purpose;

    private boolean active = true;
}
