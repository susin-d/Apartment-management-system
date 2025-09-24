package com.example.apartmentmanagement.controller;

import com.example.apartmentmanagement.model.Tenant;
import com.example.apartmentmanagement.service.TenantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tenants")
public class TenantController {

    @Autowired
    private TenantService service;

    @GetMapping
    public List<Tenant> getAllTenants() {
        return service.getAllTenants();
    }

    @GetMapping("/{id}")
    public Tenant getTenantById(@PathVariable Long id) {
        return service.getTenantById(id).orElse(null);
    }

    @PostMapping
    public Tenant createTenant(@RequestBody Tenant tenant) {
        return service.saveTenant(tenant);
    }

    @PutMapping("/{id}")
    public Tenant updateTenant(@PathVariable Long id, @RequestBody Tenant tenant) {
        tenant.setId(id);
        return service.saveTenant(tenant);
    }

    @DeleteMapping("/{id}")
    public void deleteTenant(@PathVariable Long id) {
        service.deleteTenant(id);
    }
}