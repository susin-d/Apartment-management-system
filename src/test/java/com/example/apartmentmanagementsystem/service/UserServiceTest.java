package com.example.apartmentmanagementsystem.service;

import com.example.apartmentmanagementsystem.entity.Role;
import com.example.apartmentmanagementsystem.entity.User;
import com.example.apartmentmanagementsystem.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void findAll_shouldReturnAllUsers() {
        List<User> users = List.of(
                new User(1L, "user1", "pass1", "email1", Role.TENANT, LocalDateTime.now(), LocalDateTime.now()),
                new User(2L, "user2", "pass2", "email2", Role.ADMIN, LocalDateTime.now(), LocalDateTime.now())
        );
        when(userRepository.findAll()).thenReturn(users);

        List<User> result = userService.findAll();

        assertEquals(users, result);
        verify(userRepository).findAll();
    }

    @Test
    void findById_shouldReturnUser() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        Optional<User> result = userService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals(user, result.get());
        verify(userRepository).findById(1L);
    }

    @Test
    void findByUsername_shouldReturnUser() {
        User user = new User(1L, "user", "pass", "email", Role.TENANT, LocalDateTime.now(), LocalDateTime.now());
        when(userRepository.findByUsername("user")).thenReturn(Optional.of(user));

        Optional<User> result = userService.findByUsername("user");

        assertTrue(result.isPresent());
        assertEquals(user, result.get());
        verify(userRepository).findByUsername("user");
    }

    @Test
    void save_shouldSaveUser_whenValid() {
        User user = new User(null, "user", "pass", "email", Role.TENANT, null, null);
        when(userRepository.findByUsername("user")).thenReturn(Optional.empty());
        when(userRepository.save(user)).thenReturn(user);

        User result = userService.save(user);

        assertEquals(user, result);
        verify(userRepository).findByUsername("user");
        verify(userRepository).save(user);
    }

    @Test
    void save_shouldThrowException_whenUsernameExists() {
        User user = new User(null, "user", "pass", "email", Role.TENANT, null, null);
        when(userRepository.findByUsername("user")).thenReturn(Optional.of(new User()));

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> userService.save(user));

        assertEquals("Username already exists", exception.getMessage());
        verify(userRepository).findByUsername("user");
        verify(userRepository, never()).save(any());
    }

    @Test
    void deleteById_shouldDelete() {
        userService.deleteById(1L);

        verify(userRepository).deleteById(1L);
    }
}