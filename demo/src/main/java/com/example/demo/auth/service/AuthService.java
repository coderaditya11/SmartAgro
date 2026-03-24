package com.example.demo.auth.service;

import com.example.demo.auth.entity.Role;
import com.example.demo.auth.entity.User;
import com.example.demo.auth.repository.UserRepository;
import com.example.demo.farmer.dto.FarmerRegisterRequest;
import com.example.demo.farmer.entity.Farmer;
import com.example.demo.farmer.repository.FarmerRepository;
import com.example.demo.labour.dto.LabourRegisterRequest;
import com.example.demo.labour.entity.Labour;
import com.example.demo.labour.repository.LabourRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FarmerRepository farmerRepository;

    @Autowired
    private LabourRepository labourRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // REGISTER FARMER
    public Farmer registerFarmer(FarmerRegisterRequest request){

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.FARMER)
                .enabled(true)
                .build();

        userRepository.save(user);

        Farmer farmer = Farmer.builder()
                .user(user)
                .village(request.getVillage())
                .district(request.getDistrict())
                .landArea(request.getLandArea())
                .soilType(request.getSoilType())
                .irrigationType(request.getIrrigationType())
                .build();

        return farmerRepository.save(farmer);
    }

    // REGISTER LABOUR
    public Labour registerLabour(LabourRegisterRequest request){

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.LABOUR)
                .enabled(true)
                .build();

        userRepository.save(user);

        Labour labour = Labour.builder()
                .user(user)
                .village(request.getVillage())
                .skill(request.getSkill())
                .dailyWage(request.getDailyWage())
                .available(true)
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .build();

        return labourRepository.save(labour);
    }
}