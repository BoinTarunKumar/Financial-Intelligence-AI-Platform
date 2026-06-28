package com.financeai.repository;

import com.financeai.entity.Role;
import com.financeai.entity.User;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    private User user;

    @BeforeEach
    void setUp() {

        userRepository.deleteAll();

        user = User.builder()
                .firstName("Tarun")
                .lastName("Kumar")
                .email("tarun@gmail.com")
                .password("encodedPassword")
                .roles(Set.of(Role.ROLE_USER))
                .enabled(true)
                .accountNonExpired(true)
                .accountNonLocked(true)
                .credentialsNonExpired(true)
                .build();

        userRepository.save(user);
    }

    @Test
    @DisplayName("Should save user successfully")
    void shouldSaveUserSuccessfully() {

        User savedUser = userRepository.findByEmail("tarun@gmail.com")
                .orElse(null);

        assertNotNull(savedUser);

        assertEquals("Tarun", savedUser.getFirstName());

        assertEquals("Kumar", savedUser.getLastName());

        assertEquals("tarun@gmail.com", savedUser.getEmail());
    }

    @Test
    @DisplayName("Should find user by email")
    void shouldFindUserByEmail() {

        Optional<User> result =
                userRepository.findByEmail("tarun@gmail.com");

        assertTrue(result.isPresent());

        assertEquals(
                "tarun@gmail.com",
                result.get().getEmail()
        );
    }

    @Test
    @DisplayName("Should return empty when email does not exist")
    void shouldReturnEmptyWhenEmailNotFound() {

        Optional<User> result =
                userRepository.findByEmail("abc@gmail.com");

        assertFalse(result.isPresent());
    }

    @Test
    @DisplayName("Should return true when email exists")
    void shouldReturnTrueWhenEmailExists() {

        boolean exists =
                userRepository.existsByEmail("tarun@gmail.com");

        assertTrue(exists);
    }

    @Test
    @DisplayName("Should return false when email does not exist")
    void shouldReturnFalseWhenEmailDoesNotExist() {

        boolean exists =
                userRepository.existsByEmail("unknown@gmail.com");

        assertFalse(exists);
    }

}