package com.example.apartmentmanagement.service;

import com.example.apartmentmanagement.model.Complaint;
import com.example.apartmentmanagement.repository.ComplaintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository repository;

    public List<Complaint> getAllComplaints() {
        return repository.findAll();
    }

    public Optional<Complaint> getComplaintById(Long id) {
        return repository.findById(id);
    }

    public Complaint saveComplaint(Complaint complaint) {
        return repository.save(complaint);
    }

    public void deleteComplaint(Long id) {
        repository.deleteById(id);
    }
}