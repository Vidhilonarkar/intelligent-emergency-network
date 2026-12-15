package main.controller;

import main.Emergency;
import main.EmergencyService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/emergency")
@CrossOrigin("*")
public class EmergencyController {

    @Autowired
    private EmergencyService emergencyService;

    // Save emergency
    @PostMapping
    public Emergency saveEmergency(@RequestBody Emergency emergency) {
        return emergencyService.saveEmergency(emergency);
    }

    // Get all emergencies
    @GetMapping
    public List<Emergency> getAllEmergencies() {
        return emergencyService.getAllEmergencies();
    }
}