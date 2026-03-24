package com.example.demo.organic.service;

import com.example.demo.organic.entity.OrganicFertilizer;
import com.example.demo.organic.entity.OrganicGuide;
import com.example.demo.organic.entity.PestControl;
import com.example.demo.organic.repository.FertiliserRepository;
import com.example.demo.organic.repository.GuideRepository;
import com.example.demo.organic.repository.PestControlRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrganicService {


    private final FertiliserRepository fertilizerRepository;
    private final PestControlRepository pestControlRepository;
    private final GuideRepository guideRepository;

    public OrganicService(FertiliserRepository fertilizerRepository,
                          PestControlRepository pestControlRepository,
                          GuideRepository guideRepository) {

        this.fertilizerRepository = fertilizerRepository;
        this.pestControlRepository = pestControlRepository;
        this.guideRepository = guideRepository;
    }

    public List<OrganicFertilizer> getFertilizersByCrop(String crop) {
        return fertilizerRepository.findByCropIgnoreCase(crop);
    }

    public List<PestControl> getPestSolution(String pest) {
        return pestControlRepository.findByPestNameIgnoreCase(pest);
    }

    public List<OrganicGuide> getAllGuides() {
        return guideRepository.findAll();
    }
}

