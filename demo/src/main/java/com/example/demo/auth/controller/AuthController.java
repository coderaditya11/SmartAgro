package com.example.demo.auth.controller;

import com.example.demo.auth.dto.AuthRequest;
import com.example.demo.auth.dto.AuthResponse;
import com.example.demo.auth.service.AuthService;
import com.example.demo.farmer.dto.FarmerRegisterRequest;
import com.example.demo.labour.dto.LabourRegisterRequest;
import com.example.demo.security.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthService authService;

    // REGISTER FARMER
    @PostMapping("/register/farmer")
    public ResponseEntity<?> registerFarmer(
            @RequestBody FarmerRegisterRequest request){

        return ResponseEntity.ok(authService.registerFarmer(request));
    }

    // REGISTER LABOUR
    @PostMapping("/register/labour")
    public ResponseEntity<?> registerLabour(
            @RequestBody LabourRegisterRequest request){

        return ResponseEntity.ok(authService.registerLabour(request));
    }

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword())
        );

        String token = jwtUtil.generateToken(request.getEmail());

        return ResponseEntity.ok(new AuthResponse(token));
    }
}