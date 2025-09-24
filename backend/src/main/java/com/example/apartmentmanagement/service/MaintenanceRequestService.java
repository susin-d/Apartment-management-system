package com.example.apartmentmanagement.service;

import com.example.apartmentmanagement.model.MaintenanceRequest;
import com.example.apartmentmanagement.repository.MaintenanceRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MaintenanceRequestService {

    @Autowired
    private MaintenanceRequestRepository repository;

    public List<MaintenanceRequest> getAllMaintenanceRequests() {
        return repository.findAll();
    }

    public Optional<MaintenanceRequest> getMaintenanceRequestById(Long id) {
        return repository.findById(id);
    }

    public MaintenanceRequest saveMaintenanceRequest(MaintenanceRequest maintenanceRequest) {
        return repository.save(maintenanceRequest);
    }

    public void deleteMaintenanceRequest(Long id) {
        repository.deleteById(id);
    }
}