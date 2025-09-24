package com.example.apartmentmanagementsystem.service;

import com.example.apartmentmanagementsystem.entity.*;
import com.example.apartmentmanagementsystem.repository.ComplaintRepository;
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
class ComplaintServiceTest {

    @Mock
    private ComplaintRepository complaintRepository;

    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private ComplaintService complaintService;

    @Test
    void findAll_shouldReturnAllComplaints() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        List<Complaint> complaints = List.of(new Complaint(1L, tenant, "Description", ComplaintStatus.OPEN, LocalDateTime.now(), LocalDateTime.now()));
        when(complaintRepository.findAll()).thenReturn(complaints);

        List<Complaint> result = complaintService.findAll();

        assertEquals(complaints, result);
        verify(complaintRepository).findAll();
    }

    @Test
    void findById_shouldReturnComplaint() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        Complaint complaint = new Complaint(1L, tenant, "Description", ComplaintStatus.OPEN, LocalDateTime.now(), LocalDateTime.now());
        when(complaintRepository.findById(1L)).thenReturn(Optional.of(complaint));

        Optional<Complaint> result = complaintService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals(complaint, result.get());
        verify(complaintRepository).findById(1L);
    }

    @Test
    void findByTenant_shouldReturnComplaints() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        List<Complaint> complaints = List.of(new Complaint(1L, tenant, "Description", ComplaintStatus.OPEN, LocalDateTime.now(), LocalDateTime.now()));
        when(complaintRepository.findByTenant(tenant)).thenReturn(complaints);

        List<Complaint> result = complaintService.findByTenant(tenant);

        assertEquals(complaints, result);
        verify(complaintRepository).findByTenant(tenant);
    }

    @Test
    void findByStatus_shouldReturnComplaints() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        List<Complaint> complaints = List.of(new Complaint(1L, tenant, "Description", ComplaintStatus.OPEN, LocalDateTime.now(), LocalDateTime.now()));
        when(complaintRepository.findByStatus(ComplaintStatus.OPEN)).thenReturn(complaints);

        List<Complaint> result = complaintService.findByStatus(ComplaintStatus.OPEN);

        assertEquals(complaints, result);
        verify(complaintRepository).findByStatus(ComplaintStatus.OPEN);
    }

    @Test
    void save_shouldSaveComplaint_whenValid() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        Complaint complaint = new Complaint(null, tenant, "Description", ComplaintStatus.OPEN, null, null);
        when(complaintRepository.save(complaint)).thenReturn(complaint);

        Complaint result = complaintService.save(complaint);

        assertEquals(complaint, result);
        verify(complaintRepository).save(complaint);
    }

    @Test
    void save_shouldThrowException_whenDescriptionEmpty() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        Complaint complaint = new Complaint(null, tenant, "", ComplaintStatus.OPEN, null, null);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> complaintService.save(complaint));

        assertEquals("Description cannot be empty", exception.getMessage());
        verify(complaintRepository, never()).save(any());
    }

    @Test
    void deleteById_shouldDelete() {
        complaintService.deleteById(1L);

        verify(complaintRepository).deleteById(1L);
    }

    @Test
    void updateStatus_shouldUpdateStatusAndSendNotification() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        Complaint complaint = new Complaint(1L, tenant, "Description", ComplaintStatus.OPEN, LocalDateTime.now(), LocalDateTime.now());
        when(complaintRepository.findById(1L)).thenReturn(Optional.of(complaint));
        when(complaintRepository.save(complaint)).thenReturn(complaint);

        Complaint result = complaintService.updateStatus(1L, ComplaintStatus.CLOSED);

        assertEquals(ComplaintStatus.CLOSED, result.getStatus());
        verify(complaintRepository).findById(1L);
        verify(complaintRepository).save(complaint);
        verify(notificationService).sendNotificationToUser("user", "Your complaint status has been updated to CLOSED.");
    }

    @Test
    void updateStatus_shouldThrowException_whenComplaintNotFound() {
        when(complaintRepository.findById(1L)).thenReturn(Optional.empty());

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> complaintService.updateStatus(1L, ComplaintStatus.CLOSED));

        assertEquals("Complaint not found", exception.getMessage());
        verify(complaintRepository).findById(1L);
        verify(complaintRepository, never()).save(any());
        verify(notificationService, never()).sendNotificationToUser(anyString(), anyString());
    }
}