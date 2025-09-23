package com.example.apartmentmanagementsystem.service;

import com.example.apartmentmanagementsystem.entity.RentPayment;
import com.example.apartmentmanagementsystem.entity.Tenant;
import com.example.apartmentmanagementsystem.entity.PaymentStatus;
import com.example.apartmentmanagementsystem.repository.RentPaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class RentPaymentService {

    @Autowired
    private RentPaymentRepository rentPaymentRepository;

    public List<RentPayment> findAll() {
        return rentPaymentRepository.findAll();
    }

    public Optional<RentPayment> findById(Long id) {
        return rentPaymentRepository.findById(id);
    }

    public List<RentPayment> findByTenant(Tenant tenant) {
        return rentPaymentRepository.findByTenant(tenant);
    }

    public List<RentPayment> findByStatus(PaymentStatus status) {
        return rentPaymentRepository.findByStatus(status);
    }

    public List<RentPayment> findByDueDateBefore(LocalDate date) {
        return rentPaymentRepository.findByDueDateBefore(date);
    }

    public List<RentPayment> getOverduePayments() {
        return rentPaymentRepository.findByDueDateBefore(LocalDate.now())
                .stream()
                .filter(payment -> payment.getStatus() != PaymentStatus.PAID)
                .toList();
    }

    @Transactional
    public RentPayment save(RentPayment payment) {
        // Validation: ensure amount is positive
        if (payment.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        return rentPaymentRepository.save(payment);
    }

    @Transactional
    public void deleteById(Long id) {
        rentPaymentRepository.deleteById(id);
    }
}