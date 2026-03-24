package com.example.demo.organic.controller;

import com.example.demo.organic.entity.OrganicFertilizer;
import com.example.demo.organic.entity.OrganicGuide;
import com.example.demo.organic.entity.PestControl;
import com.example.demo.organic.service.OrganicService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/organic")
public class OrganicController {

    private final OrganicService organicService;

    public OrganicController(OrganicService organicService) {
        this.organicService = organicService;
    }

    @GetMapping("/fertilizers")
    public List<OrganicFertilizer> getFertilizers(@RequestParam String crop) {
        return organicService.getFertilizersByCrop(crop);
    }

    @GetMapping("/pest-control")
    public List<PestControl> getPestControl(@RequestParam String pest) {
        return organicService.getPestSolution(pest);
    }

    @GetMapping("/guides")
    public List<OrganicGuide> getGuides() {
        return organicService.getAllGuides();
    }

}
