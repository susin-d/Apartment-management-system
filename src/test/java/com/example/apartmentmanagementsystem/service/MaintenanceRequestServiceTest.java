package com.example.apartmentmanagementsystem.service;

import com.example.apartmentmanagementsystem.entity.*;
import com.example.apartmentmanagementsystem.repository.MaintenanceRequestRepository;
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
class MaintenanceRequestServiceTest {

    @Mock
    private MaintenanceRequestRepository maintenanceRequestRepository;

    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private MaintenanceRequestService maintenanceRequestService;

    @Test
    void findAll_shouldReturnAllMaintenanceRequests() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        List<MaintenanceRequest> requests = List.of(new MaintenanceRequest(1L, tenant, "Description", Priority.HIGH, RequestStatus.PENDING, LocalDateTime.now(), LocalDateTime.now()));
        when(maintenanceRequestRepository.findAll()).thenReturn(requests);

        List<MaintenanceRequest> result = maintenanceRequestService.findAll();

        assertEquals(requests, result);
        verify(maintenanceRequestRepository).findAll();
    }

    @Test
    void findById_shouldReturnMaintenanceRequest() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        MaintenanceRequest request = new MaintenanceRequest(1L, tenant, "Description", Priority.HIGH, RequestStatus.PENDING, LocalDateTime.now(), LocalDateTime.now());
        when(maintenanceRequestRepository.findById(1L)).thenReturn(Optional.of(request));

        Optional<MaintenanceRequest> result = maintenanceRequestService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals(request, result.get());
        verify(maintenanceRequestRepository).findById(1L);
    }

    @Test
    void findByTenant_shouldReturnMaintenanceRequests() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        List<MaintenanceRequest> requests = List.of(new MaintenanceRequest(1L, tenant, "Description", Priority.HIGH, RequestStatus.PENDING, LocalDateTime.now(), LocalDateTime.now()));
        when(maintenanceRequestRepository.findByTenant(tenant)).thenReturn(requests);

        List<MaintenanceRequest> result = maintenanceRequestService.findByTenant(tenant);

        assertEquals(requests, result);
        verify(maintenanceRequestRepository).findByTenant(tenant);
    }

    @Test
    void findByStatus_shouldReturnMaintenanceRequests() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        List<MaintenanceRequest> requests = List.of(new MaintenanceRequest(1L, tenant, "Description", Priority.HIGH, RequestStatus.PENDING, LocalDateTime.now(), LocalDateTime.now()));
        when(maintenanceRequestRepository.findByStatus(RequestStatus.PENDING)).thenReturn(requests);

        List<MaintenanceRequest> result = maintenanceRequestService.findByStatus(RequestStatus.PENDING);

        assertEquals(requests, result);
        verify(maintenanceRequestRepository).findByStatus(RequestStatus.PENDING);
    }

    @Test
    void findByPriority_shouldReturnMaintenanceRequests() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        List<MaintenanceRequest> requests = List.of(new MaintenanceRequest(1L, tenant, "Description", Priority.HIGH, RequestStatus.PENDING, LocalDateTime.now(), LocalDateTime.now()));
        when(maintenanceRequestRepository.findByPriority(Priority.HIGH)).thenReturn(requests);

        List<MaintenanceRequest> result = maintenanceRequestService.findByPriority(Priority.HIGH);

        assertEquals(requests, result);
        verify(maintenanceRequestRepository).findByPriority(Priority.HIGH);
    }

    @Test
    void save_shouldSaveMaintenanceRequest_whenValid() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        MaintenanceRequest request = new MaintenanceRequest(null, tenant, "Description", Priority.HIGH, RequestStatus.PENDING, null, null);
        when(maintenanceRequestRepository.save(request)).thenReturn(request);

        MaintenanceRequest result = maintenanceRequestService.save(request);

        assertEquals(request, result);
        verify(maintenanceRequestRepository).save(request);
    }

    @Test
    void save_shouldThrowException_whenDescriptionEmpty() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        MaintenanceRequest request = new MaintenanceRequest(null, tenant, "", Priority.HIGH, RequestStatus.PENDING, null, null);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> maintenanceRequestService.save(request));

        assertEquals("Description cannot be empty", exception.getMessage());
        verify(maintenanceRequestRepository, never()).save(any());
    }

    @Test
    void assignRequest_shouldAssignRequestAndSendNotification() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        MaintenanceRequest request = new MaintenanceRequest(1L, tenant, "Description", Priority.HIGH, RequestStatus.PENDING, LocalDateTime.now(), LocalDateTime.now());
        when(maintenanceRequestRepository.findById(1L)).thenReturn(Optional.of(request));
        when(maintenanceRequestRepository.save(request)).thenReturn(request);

        MaintenanceRequest result = maintenanceRequestService.assignRequest(1L);

        assertEquals(RequestStatus.IN_PROGRESS, result.getStatus()); // Assuming ASSIGNED is IN_PROGRESS
        verify(maintenanceRequestRepository).findById(1L);
        verify(maintenanceRequestRepository).save(request);
        verify(notificationService).sendNotificationToUser("user", "Your maintenance request has been assigned.");
    }

    @Test
    void assignRequest_shouldThrowException_whenRequestNotFound() {
        when(maintenanceRequestRepository.findById(1L)).thenReturn(Optional.empty());

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> maintenanceRequestService.assignRequest(1L));

        assertEquals("Request not found", exception.getMessage());
        verify(maintenanceRequestRepository).findById(1L);
        verify(maintenanceRequestRepository, never()).save(any());
        verify(notificationService, never()).sendNotificationToUser(anyString(), anyString());
    }

    @Test
    void deleteById_shouldDelete() {
        maintenanceRequestService.deleteById(1L);

        verify(maintenanceRequestRepository).deleteById(1L);
    }
}