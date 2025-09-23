package com.example.apartmentmanagementsystem.service;

import com.example.apartmentmanagementsystem.entity.Tenant;
import com.example.apartmentmanagementsystem.entity.User;
import com.example.apartmentmanagementsystem.entity.Apartment;
import com.example.apartmentmanagementsystem.repository.TenantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class TenantService {

    @Autowired
    private TenantRepository tenantRepository;

    public List<Tenant> findAll() {
        return tenantRepository.findAll();
    }

    public Optional<Tenant> findById(Long id) {
        return tenantRepository.findById(id);
    }

    public Optional<Tenant> findByUser(User user) {
        return tenantRepository.findByUser(user);
    }

    public List<Tenant> findByApartment(Apartment apartment) {
        return tenantRepository.findByApartment(apartment);
    }

    public List<Tenant> findByLeaseEndDateBefore(LocalDate date) {
        return tenantRepository.findByLeaseEndDateBefore(date);
    }

    @Transactional
    public Tenant save(Tenant tenant) {
        // Validation: ensure lease start is before end
        if (tenant.getLeaseStartDate().isAfter(tenant.getLeaseEndDate())) {
            throw new IllegalArgumentException("Lease start date must be before end date");
        }
        return tenantRepository.save(tenant);
    }

    @Transactional
    public void deleteById(Long id) {
        tenantRepository.deleteById(id);
    }
}