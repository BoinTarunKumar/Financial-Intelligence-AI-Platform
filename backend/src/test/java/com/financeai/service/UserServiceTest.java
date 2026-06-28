package com.financeai.service;

import com.financeai.dto.UserResponse;
import com.financeai.entity.Role;
import com.financeai.entity.User;
import com.financeai.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User user;

    @BeforeEach
    void setUp() {

        user = User.builder()
                .id(1L)
                .firstName("Tarun")
                .lastName("Kumar")
                .email("tarun@gmail.com")
                .password("encodedPassword")
                .roles(Set.of(Role.ROLE_ADMIN))
                .enabled(true)
                .build();
    }

    @Test
    @DisplayName("Should return all users")
    void shouldReturnAllUsers() {

        when(userRepository.findAll())
                .thenReturn(List.of(user));

        List<UserResponse> users = userService.getAllUsers();

        assertNotNull(users);

        assertEquals(1, users.size());

        assertEquals("Tarun", users.get(0).getFirstName());

        assertEquals("Kumar", users.get(0).getLastName());

        assertEquals("tarun@gmail.com", users.get(0).getEmail());

        verify(userRepository).findAll();
    }

    @Test
    @DisplayName("Should return user by id")
    void shouldReturnUserById() {

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        UserResponse response = userService.getUserById(1L);

        assertNotNull(response);

        assertEquals(1L, response.getId());

        assertEquals("Tarun", response.getFirstName());

        assertEquals("Kumar", response.getLastName());

        assertEquals("tarun@gmail.com", response.getEmail());

        verify(userRepository).findById(1L);
    }

    @Test
    @DisplayName("Should throw exception when user not found")
    void shouldThrowExceptionWhenUserNotFound() {

        when(userRepository.findById(100L))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> userService.getUserById(100L)
        );

        assertEquals("User not found", exception.getMessage());

        verify(userRepository).findById(100L);
    }

    @Test
    @DisplayName("Should delete user successfully")
    void shouldDeleteUserSuccessfully() {

        when(userRepository.existsById(1L))
                .thenReturn(true);

        doNothing().when(userRepository).deleteById(1L);

        userService.deleteUser(1L);

        verify(userRepository).deleteById(1L);
    }

    @Test
    @DisplayName("Should throw exception when deleting non-existing user")
    void shouldThrowExceptionWhenDeletingUserNotFound() {

        when(userRepository.existsById(50L))
                .thenReturn(false);

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> userService.deleteUser(50L)
        );

        assertEquals("User not found", exception.getMessage());

        verify(userRepository, never()).deleteById(anyLong());
    }

}