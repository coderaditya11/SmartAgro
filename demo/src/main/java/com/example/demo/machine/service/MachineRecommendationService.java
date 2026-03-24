package com.example.demo.machine.service;

import com.example.demo.machine.entity.Machine;
import com.example.demo.machine.repository.MachineRepository;
import com.example.demo.machine.dto.MachineResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.cache.annotation.Cacheable;  // ✅ CORRECT

import java.util.ArrayList;
import java.util.List;

@Service
public class MachineRecommendationService {


    @Autowired
    private MachineRepository machineRepository;

//    public List<MachineResponse> recommendMachines(
//            String purpose,
//            double landArea,
//            String soilType
//    ) {
//
//
//        List<Machine> machines =
//                machineRepository.findByPurposeAndSoilTypeSupported(
//                        purpose, soilType);
//
//        List<MachineResponse> responseList = new ArrayList<>();
//
//        for (Machine machine : machines) {
//
//            if (landArea >= machine.getMinLandRequired()) {
//
//                double hoursRequired =
//                        landArea / machine.getCapacityPerHour();
//
//                MachineResponse response = new MachineResponse();
//                response.setMachineName(machine.getName());
//                response.setCategory(machine.getCategory());
//                response.setHoursRequired(hoursRequired);
//                response.setCapacityPerHour(machine.getCapacityPerHour());
//
//                responseList.add(response);
//            }
//        }
//
//        return responseList;
//    }





        @Cacheable(
                value = "machineRecommendations",
                key = "#purpose + '_' + #soilType + '_' + T(java.lang.Math).round(#landArea)"
        )
        public List<MachineResponse> recommendMachines(
                String purpose,
                double landArea,
                String soilType
        ) {

            System.out.println("🔥 Executing DB + logic...");

            List<Machine> machines =
                    machineRepository.findByPurposeAndSoilTypeSupported(
                            purpose, soilType);

            List<MachineResponse> responseList = new ArrayList<>();

            for (Machine machine : machines) {

                if (landArea >= machine.getMinLandRequired()) {

                    double hoursRequired =
                            landArea / machine.getCapacityPerHour();

                    MachineResponse response = new MachineResponse();
                    response.setMachineName(machine.getName());
                    response.setCategory(machine.getCategory());
                    response.setHoursRequired(hoursRequired);
                    response.setCapacityPerHour(machine.getCapacityPerHour());

                    responseList.add(response);
                }
            }

            return responseList;
        }
    }

