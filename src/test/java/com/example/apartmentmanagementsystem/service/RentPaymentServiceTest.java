package com.example.apartmentmanagementsystem.service;

import com.example.apartmentmanagementsystem.entity.*;
import com.example.apartmentmanagementsystem.repository.RentPaymentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RentPaymentServiceTest {

    @Mock
    private RentPaymentRepository rentPaymentRepository;

    @InjectMocks
    private RentPaymentService rentPaymentService;

    @Test
    void findAll_shouldReturnAllRentPayments() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        List<RentPayment> payments = List.of(
                new RentPayment(1L, tenant, BigDecimal.valueOf(1000), LocalDate.now(), LocalDate.now().plusDays(30), PaymentStatus.PAID, LocalDateTime.now(), LocalDateTime.now())
        );
        when(rentPaymentRepository.findAll()).thenReturn(payments);

        List<RentPayment> result = rentPaymentService.findAll();

        assertEquals(payments, result);
        verify(rentPaymentRepository).findAll();
    }

    @Test
    void findById_shouldReturnRentPayment() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        RentPayment payment = new RentPayment(1L, tenant, BigDecimal.valueOf(1000), LocalDate.now(), LocalDate.now().plusDays(30), PaymentStatus.PAID, LocalDateTime.now(), LocalDateTime.now());
        when(rentPaymentRepository.findById(1L)).thenReturn(Optional.of(payment));

        Optional<RentPayment> result = rentPaymentService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals(payment, result.get());
        verify(rentPaymentRepository).findById(1L);
    }

    @Test
    void findByTenant_shouldReturnRentPayments() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        List<RentPayment> payments = List.of(new RentPayment(1L, tenant, BigDecimal.valueOf(1000), LocalDate.now(), LocalDate.now().plusDays(30), PaymentStatus.PAID, LocalDateTime.now(), LocalDateTime.now()));
        when(rentPaymentRepository.findByTenant(tenant)).thenReturn(payments);

        List<RentPayment> result = rentPaymentService.findByTenant(tenant);

        assertEquals(payments, result);
        verify(rentPaymentRepository).findByTenant(tenant);
    }

    @Test
    void findByStatus_shouldReturnRentPayments() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        List<RentPayment> payments = List.of(new RentPayment(1L, tenant, BigDecimal.valueOf(1000), LocalDate.now(), LocalDate.now().plusDays(30), PaymentStatus.PAID, LocalDateTime.now(), LocalDateTime.now()));
        when(rentPaymentRepository.findByStatus(PaymentStatus.PAID)).thenReturn(payments);

        List<RentPayment> result = rentPaymentService.findByStatus(PaymentStatus.PAID);

        assertEquals(payments, result);
        verify(rentPaymentRepository).findByStatus(PaymentStatus.PAID);
    }

    @Test
    void findByDueDateBefore_shouldReturnRentPayments() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        List<RentPayment> payments = List.of(new RentPayment(1L, tenant, BigDecimal.valueOf(1000), LocalDate.now(), LocalDate.now().plusDays(30), PaymentStatus.PAID, LocalDateTime.now(), LocalDateTime.now()));
        LocalDate date = LocalDate.now().plusDays(40);
        when(rentPaymentRepository.findByDueDateBefore(date)).thenReturn(payments);

        List<RentPayment> result = rentPaymentService.findByDueDateBefore(date);

        assertEquals(payments, result);
        verify(rentPaymentRepository).findByDueDateBefore(date);
    }

    @Test
    void getOverduePayments_shouldReturnOverduePayments() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        LocalDate now = LocalDate.now();
        List<RentPayment> payments = List.of(
                new RentPayment(1L, tenant, BigDecimal.valueOf(1000), now.minusDays(10), now.minusDays(5), PaymentStatus.PENDING, LocalDateTime.now(), LocalDateTime.now()),
                new RentPayment(2L, tenant, BigDecimal.valueOf(1000), now.minusDays(10), now.minusDays(5), PaymentStatus.PAID, LocalDateTime.now(), LocalDateTime.now())
        );
        when(rentPaymentRepository.findByDueDateBefore(now)).thenReturn(payments);

        try (MockedStatic<LocalDate> mockedLocalDate = mockStatic(LocalDate.class)) {
            mockedLocalDate.when(LocalDate::now).thenReturn(now);

            List<RentPayment> result = rentPaymentService.getOverduePayments();

            assertEquals(1, result.size());
            assertEquals(PaymentStatus.PENDING, result.get(0).getStatus());
            verify(rentPaymentRepository).findByDueDateBefore(now);
        }
    }

    @Test
    void save_shouldSaveRentPayment_whenValid() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        RentPayment payment = new RentPayment(null, tenant, BigDecimal.valueOf(1000), LocalDate.now(), LocalDate.now().plusDays(30), PaymentStatus.PENDING, null, null);
        when(rentPaymentRepository.save(payment)).thenReturn(payment);

        RentPayment result = rentPaymentService.save(payment);

        assertEquals(payment, result);
        verify(rentPaymentRepository).save(payment);
    }

    @Test
    void save_shouldThrowException_whenAmountNotPositive() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        Tenant tenant = new Tenant(1L, user, apartment, LocalDate.now(), LocalDate.now().plusDays(365), LocalDate.now(), LocalDate.now());
        RentPayment payment = new RentPayment(null, tenant, BigDecimal.valueOf(-100), LocalDate.now(), LocalDate.now().plusDays(30), PaymentStatus.PENDING, null, null);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> rentPaymentService.save(payment));

        assertEquals("Amount must be positive", exception.getMessage());
        verify(rentPaymentRepository, never()).save(any());
    }

    @Test
    void deleteById_shouldDelete() {
        rentPaymentService.deleteById(1L);

        verify(rentPaymentRepository).deleteById(1L);
    }
}