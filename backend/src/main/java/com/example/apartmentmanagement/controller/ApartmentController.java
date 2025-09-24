package com.example.apartmentmanagement.controller;

import com.example.apartmentmanagement.model.Apartment;
import com.example.apartmentmanagement.service.ApartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/apartments")
public class ApartmentController {

    @Autowired
    private ApartmentService service;

    @GetMapping
    public List<Apartment> getAllApartments() {
        return service.getAllApartments();
    }

    @GetMapping("/{id}")
    public Apartment getApartmentById(@PathVariable Long id) {
        return service.getApartmentById(id).orElse(null);
    }

    @PostMapping
    public Apartment createApartment(@RequestBody Apartment apartment) {
        return service.saveApartment(apartment);
    }

    @PutMapping("/{id}")
    public Apartment updateApartment(@PathVariable Long id, @RequestBody Apartment apartment) {
        apartment.setId(id);
        return service.saveApartment(apartment);
    }

    @DeleteMapping("/{id}")
    public void deleteApartment(@PathVariable Long id) {
        service.deleteApartment(id);
    }
}