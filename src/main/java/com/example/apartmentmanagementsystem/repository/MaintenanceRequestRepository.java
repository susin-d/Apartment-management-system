package com.example.apartmentmanagementsystem.repository;

import com.example.apartmentmanagementsystem.entity.MaintenanceRequest;
import com.example.apartmentmanagementsystem.entity.Tenant;
import com.example.apartmentmanagementsystem.entity.Priority;
import com.example.apartmentmanagementsystem.entity.RequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MaintenanceRequestRepository extends JpaRepository<MaintenanceRequest, Long> {
    List<MaintenanceRequest> findByTenant(Tenant tenant);
    List<MaintenanceRequest> findByStatus(RequestStatus status);
    List<MaintenanceRequest> findByPriority(Priority priority);
}