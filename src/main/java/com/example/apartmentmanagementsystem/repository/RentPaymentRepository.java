package com.example.apartmentmanagementsystem.repository;

import com.example.apartmentmanagementsystem.entity.RentPayment;
import com.example.apartmentmanagementsystem.entity.Tenant;
import com.example.apartmentmanagementsystem.entity.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface RentPaymentRepository extends JpaRepository<RentPayment, Long> {
    List<RentPayment> findByTenant(Tenant tenant);
    List<RentPayment> findByStatus(PaymentStatus status);
    List<RentPayment> findByDueDateBefore(LocalDate date);
}