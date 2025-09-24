package com.example.apartmentmanagement.service;

import com.example.apartmentmanagement.model.Apartment;
import com.example.apartmentmanagement.repository.ApartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ApartmentService {

    @Autowired
    private ApartmentRepository repository;

    public List<Apartment> getAllApartments() {
        return repository.findAll();
    }

    public Optional<Apartment> getApartmentById(Long id) {
        return repository.findById(id);
    }

    public Apartment saveApartment(Apartment apartment) {
        return repository.save(apartment);
    }

    public void deleteApartment(Long id) {
        repository.deleteById(id);
    }
}