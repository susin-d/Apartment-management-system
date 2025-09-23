package com.example.apartmentmanagementsystem.repository;

import com.example.apartmentmanagementsystem.entity.Tenant;
import com.example.apartmentmanagementsystem.entity.User;
import com.example.apartmentmanagementsystem.entity.Apartment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface TenantRepository extends JpaRepository<Tenant, Long> {
    Optional<Tenant> findByUser(User user);
    List<Tenant> findByApartment(Apartment apartment);
    List<Tenant> findByLeaseEndDateBefore(LocalDate date);
}