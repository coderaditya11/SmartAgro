package com.example.demo.labour.controller;


import com.example.demo.labour.entity.Labour;
import com.example.demo.labour.dto.LabourRequest;
import com.example.demo.labour.dto.LabourResponse;
import com.example.demo.labour.service.LabourService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/labour")
public class LabourController {

    @Autowired
    private  LabourService labourService;

    @PostMapping("/register")
    public Labour registerLabour(@RequestBody Labour labour) {
        return labourService.registerLabour(labour);
    }

    @PostMapping("/search")
    public List<LabourResponse> searchLabours(
            @RequestBody LabourRequest request) {

        return labourService.findLabours(request);
    }

}
