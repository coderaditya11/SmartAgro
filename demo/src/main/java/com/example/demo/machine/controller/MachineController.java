package com.example.demo.machine.controller;

import com.example.demo.machine.service.MachineRecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/machines")
@CrossOrigin(origins = "http://localhost:5173")
public class MachineController {

    @Autowired
    private MachineRecommendationService machineRecommendationService;


    @GetMapping("/recommend")
    public ResponseEntity<?> recommendMachines(
            @RequestParam String purpose,
            @RequestParam double landArea,
            @RequestParam String soilType
    ) {

        return ResponseEntity.ok(
                machineRecommendationService.recommendMachines(
                        purpose, landArea, soilType
                )
        );
    }
}