package com.example.apartmentmanagementsystem.controller;

import com.example.apartmentmanagementsystem.entity.MaintenanceRequest;
import com.example.apartmentmanagementsystem.service.MaintenanceRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/maintenance-requests")
public class MaintenanceRequestController {

    @Autowired
    private MaintenanceRequestService maintenanceRequestService;

    @GetMapping
    public List<MaintenanceRequest> getAllMaintenanceRequests() {
        return maintenanceRequestService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MaintenanceRequest> getMaintenanceRequestById(@PathVariable Long id) {
        return maintenanceRequestService.findById(id)
                .map(request -> ResponseEntity.ok(request))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public MaintenanceRequest createMaintenanceRequest(@RequestBody MaintenanceRequest request) {
        return maintenanceRequestService.save(request);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MaintenanceRequest> updateMaintenanceRequest(@PathVariable Long id, @RequestBody MaintenanceRequest request) {
        request.setId(id);
        try {
            MaintenanceRequest updatedRequest = maintenanceRequestService.save(request);
            return ResponseEntity.ok(updatedRequest);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaintenanceRequest(@PathVariable Long id) {
        maintenanceRequestService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}