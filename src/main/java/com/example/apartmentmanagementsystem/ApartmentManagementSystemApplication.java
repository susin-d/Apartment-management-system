package com.example.apartmentmanagementsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class ApartmentManagementSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApartmentManagementSystemApplication.class, args);
    }

}