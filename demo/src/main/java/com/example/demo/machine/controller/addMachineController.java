package com.example.demo.machine.controller;

import com.example.demo.machine.dto.AddMachineRequest;
import com.example.demo.machine.service.MachineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class addMachineController {

    @Autowired
    private MachineService machineService;

    @PostMapping("/machines/add")
    public ResponseEntity<?> addMachine(
            @RequestBody AddMachineRequest request) {


        return ResponseEntity.ok(
                machineService.addMachineForRent(request)
        );
    }

}
