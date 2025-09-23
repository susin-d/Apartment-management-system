package com.example.apartmentmanagementsystem.service;

import com.example.apartmentmanagementsystem.entity.Apartment;
import com.example.apartmentmanagementsystem.entity.Role;
import com.example.apartmentmanagementsystem.entity.Tenant;
import com.example.apartmentmanagementsystem.entity.User;
import com.example.apartmentmanagementsystem.repository.TenantRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TenantServiceTest {

    @Mock
    private TenantRepository tenantRepository;

    @InjectMocks
    private TenantService tenantService;

    @Test
    void findAll_shouldReturnAllTenants() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        List<Tenant> tenants = List.of(
                new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now())
        );
        when(tenantRepository.findAll()).thenReturn(tenants);

        List<Tenant> result = tenantService.findAll();

        assertEquals(tenants, result);
        verify(tenantRepository).findAll();
    }

    @Test
    void findById_shouldReturnTenant() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        when(tenantRepository.findById(1L)).thenReturn(Optional.of(tenant));

        Optional<Tenant> result = tenantService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals(tenant, result.get());
        verify(tenantRepository).findById(1L);
    }

    @Test
    void findByUser_shouldReturnTenant() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        when(tenantRepository.findByUser(user)).thenReturn(Optional.of(tenant));

        Optional<Tenant> result = tenantService.findByUser(user);

        assertTrue(result.isPresent());
        assertEquals(tenant, result.get());
        verify(tenantRepository).findByUser(user);
    }

    @Test
    void findByApartment_shouldReturnTenants() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        List<Tenant> tenants = List.of(new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now()));
        when(tenantRepository.findByApartment(apartment)).thenReturn(tenants);

        List<Tenant> result = tenantService.findByApartment(apartment);

        assertEquals(tenants, result);
        verify(tenantRepository).findByApartment(apartment);
    }

    @Test
    void findByLeaseEndDateBefore_shouldReturnTenants() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        List<Tenant> tenants = List.of(new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now()));
        LocalDate date = LocalDate.now().plusDays(400);
        when(tenantRepository.findByLeaseEndDateBefore(date)).thenReturn(tenants);

        List<Tenant> result = tenantService.findByLeaseEndDateBefore(date);

        assertEquals(tenants, result);
        verify(tenantRepository).findByLeaseEndDateBefore(date);
    }

    @Test
    void save_shouldSaveTenant_whenValid() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(null, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), null, null);
        when(tenantRepository.save(tenant)).thenReturn(tenant);

        Tenant result = tenantService.save(tenant);

        assertEquals(tenant, result);
        verify(tenantRepository).save(tenant);
    }

    @Test
    void save_shouldThrowException_whenLeaseStartAfterEnd() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(null, user, apartment, LocalDate.now().plusDays(10), LocalDate.now(), null, null);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> tenantService.save(tenant));

        assertEquals("Lease start date must be before end date", exception.getMessage());
        verify(tenantRepository, never()).save(any());
    }

    @Test
    void deleteById_shouldDelete() {
        tenantService.deleteById(1L);

        verify(tenantRepository).deleteById(1L);
    }
}