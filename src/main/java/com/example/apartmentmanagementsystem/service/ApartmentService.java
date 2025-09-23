package com.example.apartmentmanagementsystem.service;

import com.example.apartmentmanagementsystem.entity.Apartment;
import com.example.apartmentmanagementsystem.repository.ApartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ApartmentService {

    @Autowired
    private ApartmentRepository apartmentRepository;

    public List<Apartment> findAll() {
        return apartmentRepository.findAll();
    }

    public Optional<Apartment> findById(Long id) {
        return apartmentRepository.findById(id);
    }

    public List<Apartment> findByAddress(String address) {
        return apartmentRepository.findByAddress(address);
    }

    public List<Apartment> findByApartmentNumber(String apartmentNumber) {
        return apartmentRepository.findByApartmentNumber(apartmentNumber);
    }

    public List<Apartment> findByRentAmountBetween(BigDecimal min, BigDecimal max) {
        return apartmentRepository.findByRentAmountBetween(min, max);
    }

    @Transactional
    public Apartment save(Apartment apartment) {
        // Validation: ensure rentAmount is positive
        if (apartment.getRentAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Rent amount must be positive");
        }
        return apartmentRepository.save(apartment);
    }

    @Transactional
    public void deleteById(Long id) {
        apartmentRepository.deleteById(id);
    }
}