package com.example.demo.machine.entity;

import com.example.demo.auth.entity.User;
import jakarta.persistence.*;
import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Machine {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    private String purpose;
    private double minLandRequired;
    private double capacityPerHour;
    private double rentPricePerHour;
    private double purchasePrice;
    private String soilTypeSupported;
    private String district;
    private String state;
    private boolean available;
    private boolean isUserListed;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;


}
