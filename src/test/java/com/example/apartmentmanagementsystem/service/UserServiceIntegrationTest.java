package com.example.apartmentmanagementsystem.service;

import com.example.apartmentmanagementsystem.entity.Role;
import com.example.apartmentmanagementsystem.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestPropertySource(locations = "classpath:application-test.properties")
class UserServiceIntegrationTest {

    @Autowired
    private UserService userService;

    @Test
    void save_shouldPersistUser_whenValid() {
        User user = new User(null, "intuser", "password", "int@example.com", Role.TENANT, null, null);

        User saved = userService.save(user);

        assertNotNull(saved.getId());
        assertEquals("intuser", saved.getUsername());
    }

    @Test
    void save_shouldThrowException_whenUsernameExists() {
        User user1 = new User(null, "dupuser", "pass1", "dup1@example.com", Role.TENANT, null, null);
        userService.save(user1);

        User user2 = new User(null, "dupuser", "pass2", "dup2@example.com", Role.ADMIN, null, null);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> userService.save(user2));

        assertEquals("Username already exists", exception.getMessage());
    }

    @Test
    void findAll_shouldReturnAllUsers() {
        List<User> users = userService.findAll();

        assertNotNull(users);
        // Assuming at least the users saved in previous tests
    }

    @Test
    void findById_shouldReturnUser() {
        User user = new User(null, "findint", "pass", "findint@example.com", Role.TENANT, null, null);
        User saved = userService.save(user);

        Optional<User> found = userService.findById(saved.getId());

        assertTrue(found.isPresent());
        assertEquals(saved.getId(), found.get().getId());
    }

    @Test
    void findByUsername_shouldReturnUser() {
        User user = new User(null, "uniqueint", "pass", "uniqueint@example.com", Role.TENANT, null, null);
        userService.save(user);

        Optional<User> found = userService.findByUsername("uniqueint");

        assertTrue(found.isPresent());
        assertEquals("uniqueint", found.get().getUsername());
    }

    @Test
    void deleteById_shouldRemoveUser() {
        User user = new User(null, "delint", "pass", "delint@example.com", Role.TENANT, null, null);
        User saved = userService.save(user);

        userService.deleteById(saved.getId());

        Optional<User> found = userService.findById(saved.getId());
        assertFalse(found.isPresent());
    }
}