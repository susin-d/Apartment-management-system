package com.example.apartmentmanagementsystem.service;

import com.example.apartmentmanagementsystem.entity.Apartment;
import com.example.apartmentmanagementsystem.repository.ApartmentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ApartmentServiceTest {

    @Mock
    private ApartmentRepository apartmentRepository;

    @InjectMocks
    private ApartmentService apartmentService;

    @Test
    void findAll_shouldReturnAllApartments() {
        List<Apartment> apartments = List.of(
                new Apartment(1L, "Address1", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now()),
                new Apartment(2L, "Address2", "102", 60, BigDecimal.valueOf(1200), LocalDateTime.now(), LocalDateTime.now())
        );
        when(apartmentRepository.findAll()).thenReturn(apartments);

        List<Apartment> result = apartmentService.findAll();

        assertEquals(apartments, result);
        verify(apartmentRepository).findAll();
    }

    @Test
    void findById_shouldReturnApartment() {
        Apartment apartment = new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now());
        when(apartmentRepository.findById(1L)).thenReturn(Optional.of(apartment));

        Optional<Apartment> result = apartmentService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals(apartment, result.get());
        verify(apartmentRepository).findById(1L);
    }

    @Test
    void findByAddress_shouldReturnApartments() {
        List<Apartment> apartments = List.of(new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now()));
        when(apartmentRepository.findByAddress("Address")).thenReturn(apartments);

        List<Apartment> result = apartmentService.findByAddress("Address");

        assertEquals(apartments, result);
        verify(apartmentRepository).findByAddress("Address");
    }

    @Test
    void findByApartmentNumber_shouldReturnApartments() {
        List<Apartment> apartments = List.of(new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now()));
        when(apartmentRepository.findByApartmentNumber("101")).thenReturn(apartments);

        List<Apartment> result = apartmentService.findByApartmentNumber("101");

        assertEquals(apartments, result);
        verify(apartmentRepository).findByApartmentNumber("101");
    }

    @Test
    void findByRentAmountBetween_shouldReturnApartments() {
        List<Apartment> apartments = List.of(new Apartment(1L, "Address", "101", 50, BigDecimal.valueOf(1000), LocalDateTime.now(), LocalDateTime.now()));
        BigDecimal min = BigDecimal.valueOf(500);
        BigDecimal max = BigDecimal.valueOf(1500);
        when(apartmentRepository.findByRentAmountBetween(min, max)).thenReturn(apartments);

        List<Apartment> result = apartmentService.findByRentAmountBetween(min, max);

        assertEquals(apartments, result);
        verify(apartmentRepository).findByRentAmountBetween(min, max);
    }

    @Test
    void save_shouldSaveApartment_whenValid() {
        Apartment apartment = new Apartment(null, "Address", "101", 50, BigDecimal.valueOf(1000), null, null);
        when(apartmentRepository.save(apartment)).thenReturn(apartment);

        Apartment result = apartmentService.save(apartment);

        assertEquals(apartment, result);
        verify(apartmentRepository).save(apartment);
    }

    @Test
    void save_shouldThrowException_whenRentAmountNotPositive() {
        Apartment apartment = new Apartment(null, "Address", "101", 50, BigDecimal.valueOf(-100), null, null);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> apartmentService.save(apartment));

        assertEquals("Rent amount must be positive", exception.getMessage());
        verify(apartmentRepository, never()).save(any());
    }

    @Test
    void deleteById_shouldDelete() {
        apartmentService.deleteById(1L);

        verify(apartmentRepository).deleteById(1L);
    }
}