package com.example.apartmentmanagementsystem.controller;

import com.example.apartmentmanagementsystem.entity.RentPayment;
import com.example.apartmentmanagementsystem.service.RentPaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rent-payments")
public class RentPaymentController {

    @Autowired
    private RentPaymentService rentPaymentService;

    @GetMapping
    public List<RentPayment> getAllRentPayments() {
        return rentPaymentService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RentPayment> getRentPaymentById(@PathVariable Long id) {
        return rentPaymentService.findById(id)
                .map(payment -> ResponseEntity.ok(payment))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public RentPayment createRentPayment(@RequestBody RentPayment payment) {
        return rentPaymentService.save(payment);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RentPayment> updateRentPayment(@PathVariable Long id, @RequestBody RentPayment payment) {
        payment.setId(id);
        try {
            RentPayment updatedPayment = rentPaymentService.save(payment);
            return ResponseEntity.ok(updatedPayment);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRentPayment(@PathVariable Long id) {
        rentPaymentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}