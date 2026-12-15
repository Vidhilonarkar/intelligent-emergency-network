package main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmergencyService {

    @Autowired
    private EmergencyRepository repository;

    // Save emergency
    public Emergency saveEmergency(Emergency emergency) {
        return repository.save(emergency);
    }

    // Get all emergencies
    public List<Emergency> getAllEmergencies() {
        return repository.findAll();
    }

}