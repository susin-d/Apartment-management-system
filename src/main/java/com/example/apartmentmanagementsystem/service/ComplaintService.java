package com.example.apartmentmanagementsystem.service;

import com.example.apartmentmanagementsystem.entity.Complaint;
import com.example.apartmentmanagementsystem.entity.Tenant;
import com.example.apartmentmanagementsystem.entity.ComplaintStatus;
import com.example.apartmentmanagementsystem.repository.ComplaintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository complaintRepository;

    @Autowired
    private NotificationService notificationService;

    public List<Complaint> findAll() {
        return complaintRepository.findAll();
    }

    public Optional<Complaint> findById(Long id) {
        return complaintRepository.findById(id);
    }

    public List<Complaint> findByTenant(Tenant tenant) {
        return complaintRepository.findByTenant(tenant);
    }

    public List<Complaint> findByStatus(ComplaintStatus status) {
        return complaintRepository.findByStatus(status);
    }

    @Transactional
    public Complaint save(Complaint complaint) {
        // Validation: ensure description is not empty
        if (complaint.getDescription() == null || complaint.getDescription().trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be empty");
        }
        return complaintRepository.save(complaint);
    }

    @Transactional
    public void deleteById(Long id) {
        complaintRepository.deleteById(id);
    }

    @Transactional
    public Complaint updateStatus(Long id, ComplaintStatus status) {
        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Complaint not found"));
        complaint.setStatus(status);
        Complaint saved = complaintRepository.save(complaint);
        notificationService.sendNotificationToUser(complaint.getTenant().getUser().getUsername(),
                "Your complaint status has been updated to " + status.name() + ".");
        return saved;
    }
}