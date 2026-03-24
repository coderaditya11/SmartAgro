package com.example.demo.machine.service;


import com.example.demo.machine.entity.Machine;
import com.example.demo.auth.entity.User;
import com.example.demo.machine.repository.MachineRepository;
import com.example.demo.auth.repository.UserRepository;
import com.example.demo.machine.dto.AddMachineRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MachineService {
    @Autowired
    private MachineRepository machineRepository;

    @Autowired
    private UserRepository userRepository;

    public String addMachineForRent(AddMachineRequest request) {

        User owner = userRepository.findById(request.getOwnerId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Machine machine = new Machine();
        machine.setName(request.getName());
        machine.setCategory(request.getCategory());
        machine.setPurpose(request.getPurpose());
        machine.setCapacityPerHour(request.getCapacityPerHour());
        machine.setRentPricePerHour(request.getRentPricePerHour());
        machine.setSoilTypeSupported(request.getSoilTypeSupported());
        machine.setDistrict(request.getDistrict());
        machine.setState(request.getState());
        machine.setAvailable(true);
        machine.setUserListed(true);
        machine.setOwner(owner);

        machineRepository.save(machine);

        return "Machine added successfully for rent!";
    }
}
