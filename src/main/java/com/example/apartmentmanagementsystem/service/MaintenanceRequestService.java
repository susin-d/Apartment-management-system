package com.example.apartmentmanagementsystem.service;

import com.example.apartmentmanagementsystem.entity.MaintenanceRequest;
import com.example.apartmentmanagementsystem.entity.Tenant;
import com.example.apartmentmanagementsystem.entity.Priority;
import com.example.apartmentmanagementsystem.entity.RequestStatus;
import com.example.apartmentmanagementsystem.repository.MaintenanceRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class MaintenanceRequestService {

    @Autowired
    private MaintenanceRequestRepository maintenanceRequestRepository;

    @Autowired
    private NotificationService notificationService;

    public List<MaintenanceRequest> findAll() {
        return maintenanceRequestRepository.findAll();
    }

    public Optional<MaintenanceRequest> findById(Long id) {
        return maintenanceRequestRepository.findById(id);
    }

    public List<MaintenanceRequest> findByTenant(Tenant tenant) {
        return maintenanceRequestRepository.findByTenant(tenant);
    }

    public List<MaintenanceRequest> findByStatus(RequestStatus status) {
        return maintenanceRequestRepository.findByStatus(status);
    }

    public List<MaintenanceRequest> findByPriority(Priority priority) {
        return maintenanceRequestRepository.findByPriority(priority);
    }

    @Transactional
    public MaintenanceRequest save(MaintenanceRequest request) {
        // Validation: ensure description is not empty
        if (request.getDescription() == null || request.getDescription().trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be empty");
        }
        return maintenanceRequestRepository.save(request);
    }

    @Transactional
    public MaintenanceRequest assignRequest(Long id) {
        MaintenanceRequest request = maintenanceRequestRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Request not found"));
        request.setStatus(RequestStatus.ASSIGNED);
        MaintenanceRequest saved = maintenanceRequestRepository.save(request);
        notificationService.sendNotificationToUser(request.getTenant().getUser().getUsername(),
                "Your maintenance request has been assigned.");
        return saved;
    }

    @Transactional
    public void deleteById(Long id) {
        maintenanceRequestRepository.deleteById(id);
    }
}