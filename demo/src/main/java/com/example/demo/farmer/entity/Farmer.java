package com.example.demo.farmer.entity;

import com.example.demo.auth.entity.User;
import jakarta.persistence.*;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Farmer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    private User user;

    private  String village;
    private String district;

    private double landArea;
    private String soilType;
    private String irrigationType;
}
