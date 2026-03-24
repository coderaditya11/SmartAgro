package com.example.demo.crop.controller;

import com.example.demo.crop.dto.CropResult;
import com.example.demo.crop.dto.FarmInput;
import com.example.demo.crop.service.CropRecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/crops")
@CrossOrigin(origins = "http://localhost:5173")   // ADD THIS

public class CropController {


    @Autowired
    private CropRecommendationService cropService;

    @PostMapping("/recommend")
    public List<CropResult> recommend(@RequestBody FarmInput input) {

        return cropService.recommendCrops(input);
    }
}
