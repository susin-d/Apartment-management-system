package com.example.apartmentmanagement.service;

import com.example.apartmentmanagement.model.Tenant;
import com.example.apartmentmanagement.repository.TenantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TenantService {

    @Autowired
    private TenantRepository repository;

    public List<Tenant> getAllTenants() {
        return repository.findAll();
    }

    public Optional<Tenant> getTenantById(Long id) {
        return repository.findById(id);
    }

    public Tenant saveTenant(Tenant tenant) {
        return repository.save(tenant);
    }

    public void deleteTenant(Long id) {
        repository.deleteById(id);
    }
}