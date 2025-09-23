package com.example.apartmentmanagementsystem.repository;

import com.example.apartmentmanagementsystem.entity.Role;
import com.example.apartmentmanagementsystem.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestPropertySource(locations = "classpath:application-test.properties")
class UserRepositoryIntegrationTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void save_shouldPersistUser() {
        User user = new User(null, "testuser", "password", "test@example.com", Role.TENANT, null, null);

        User saved = userRepository.save(user);

        assertNotNull(saved.getId());
        assertEquals("testuser", saved.getUsername());
    }

    @Test
    void findAll_shouldReturnAllUsers() {
        User user1 = new User(null, "user1", "pass1", "email1", Role.TENANT, null, null);
        User user2 = new User(null, "user2", "pass2", "email2", Role.ADMIN, null, null);
        userRepository.save(user1);
        userRepository.save(user2);

        List<User> users = userRepository.findAll();

        assertTrue(users.size() >= 2);
        assertTrue(users.stream().anyMatch(u -> u.getUsername().equals("user1")));
        assertTrue(users.stream().anyMatch(u -> u.getUsername().equals("user2")));
    }

    @Test
    void findById_shouldReturnUser() {
        User user = new User(null, "finduser", "pass", "find@example.com", Role.TENANT, null, null);
        User saved = userRepository.save(user);

        Optional<User> found = userRepository.findById(saved.getId());

        assertTrue(found.isPresent());
        assertEquals(saved.getId(), found.get().getId());
    }

    @Test
    void findByUsername_shouldReturnUser() {
        User user = new User(null, "uniqueuser", "pass", "unique@example.com", Role.TENANT, null, null);
        userRepository.save(user);

        Optional<User> found = userRepository.findByUsername("uniqueuser");

        assertTrue(found.isPresent());
        assertEquals("uniqueuser", found.get().getUsername());
    }

    @Test
    void deleteById_shouldRemoveUser() {
        User user = new User(null, "deleteuser", "pass", "delete@example.com", Role.TENANT, null, null);
        User saved = userRepository.save(user);

        userRepository.deleteById(saved.getId());

        Optional<User> found = userRepository.findById(saved.getId());
        assertFalse(found.isPresent());
    }
}