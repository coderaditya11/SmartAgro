package com.example.demo.labour.service;

import com.example.demo.labour.entity.Labour;
import com.example.demo.labour.dto.LabourRequest;
import com.example.demo.labour.dto.LabourResponse;
import com.example.demo.labour.repository.LabourRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LabourService {

    @Autowired
    private LabourRepository labourRepository;

    public Labour registerLabour(Labour labour){

        labour.setAvailable(true);


        return labourRepository.save(labour);
    }

    public List<LabourResponse> findLabours(LabourRequest request){

        List<Labour> labours = labourRepository.findBySkillAndAvailableTrue(request.getSkill());

        List<LabourResponse> responses = new ArrayList<>();

        for(Labour labour : labours){
            responses.add(new LabourResponse(
                    labour.getId(),
                    labour.getUser().getName(),
                    labour.getSkill(),
                    labour.getDailyWage(),
                    labour.getAvailable()
            ));
        }
        return  responses;
    }



}
