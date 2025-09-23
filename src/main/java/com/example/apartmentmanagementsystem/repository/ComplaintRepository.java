package com.example.apartmentmanagementsystem.repository;

import com.example.apartmentmanagementsystem.entity.Complaint;
import com.example.apartmentmanagementsystem.entity.Tenant;
import com.example.apartmentmanagementsystem.entity.ComplaintStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    List<Complaint> findByTenant(Tenant tenant);
    List<Complaint> findByStatus(ComplaintStatus status);
}