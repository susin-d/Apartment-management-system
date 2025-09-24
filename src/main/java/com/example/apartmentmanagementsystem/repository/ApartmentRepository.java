package com.example.apartmentmanagementsystem.repository;

import com.example.apartmentmanagementsystem.entity.Apartment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ApartmentRepository extends JpaRepository<Apartment, Long> {
    List<Apartment> findByAddress(String address);
    List<Apartment> findByApartmentNumber(String apartmentNumber);
    List<Apartment> findByRentAmountBetween(BigDecimal min, BigDecimal max);
}