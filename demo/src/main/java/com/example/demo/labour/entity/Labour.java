package com.example.demo.labour.entity;

import com.example.demo.auth.entity.User;
import jakarta.persistence.*;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Labour {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    private User user;


    private String village;

    private String skill;

    private double dailyWage;

    private Boolean available;

    private Double latitude;

    private Double longitude;
}
