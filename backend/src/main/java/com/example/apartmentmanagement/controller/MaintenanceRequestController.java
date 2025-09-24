package com.example.apartmentmanagement.controller;

import com.example.apartmentmanagement.model.MaintenanceRequest;
import com.example.apartmentmanagement.service.MaintenanceRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/maintenance-requests")
public class MaintenanceRequestController {

    @Autowired
    private MaintenanceRequestService service;

    @GetMapping
    public List<MaintenanceRequest> getAllMaintenanceRequests() {
        return service.getAllMaintenanceRequests();
    }

    @GetMapping("/{id}")
    public MaintenanceRequest getMaintenanceRequestById(@PathVariable Long id) {
        return service.getMaintenanceRequestById(id).orElse(null);
    }

    @PostMapping
    public MaintenanceRequest createMaintenanceRequest(@RequestBody MaintenanceRequest maintenanceRequest) {
        return service.saveMaintenanceRequest(maintenanceRequest);
    }

    @PutMapping("/{id}")
    public MaintenanceRequest updateMaintenanceRequest(@PathVariable Long id, @RequestBody MaintenanceRequest maintenanceRequest) {
        maintenanceRequest.setId(id);
        return service.saveMaintenanceRequest(maintenanceRequest);
    }

    @DeleteMapping("/{id}")
    public void deleteMaintenanceRequest(@PathVariable Long id) {
        service.deleteMaintenanceRequest(id);
    }
}