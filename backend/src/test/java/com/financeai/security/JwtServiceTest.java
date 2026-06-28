package com.financeai.security;

import com.financeai.entity.Role;
import com.financeai.entity.User;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.test.util.ReflectionTestUtils;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {

    private JwtService jwtService;

    private User user;

    @BeforeEach
    void setUp() {

        jwtService = new JwtService();

        ReflectionTestUtils.setField(
                jwtService,
                "secretKey",
                "mySecretKeymySecretKeymySecretKeymySecretKey"
        );

        ReflectionTestUtils.setField(
                jwtService,
                "jwtExpiration",
                3600000L
        );

        ReflectionTestUtils.setField(
                jwtService,
                "refreshExpiration",
                86400000L
        );

        user = User.builder()
                .id(1L)
                .firstName("Tarun")
                .lastName("Kumar")
                .email("tarun@gmail.com")
                .password("password")
                .roles(Set.of(Role.ROLE_USER))
                .enabled(true)
                .accountNonExpired(true)
                .accountNonLocked(true)
                .credentialsNonExpired(true)
                .build();
    }

    @Test
    @DisplayName("Should generate access token")
    void shouldGenerateAccessToken() {

        String token = jwtService.generateToken(user);

        assertNotNull(token);

        assertFalse(token.isBlank());
    }

    @Test
    @DisplayName("Should generate refresh token")
    void shouldGenerateRefreshToken() {

        String token = jwtService.generateRefreshToken(user);

        assertNotNull(token);

        assertFalse(token.isBlank());
    }

    @Test
    @DisplayName("Should extract username from token")
    void shouldExtractUsername() {

        String token = jwtService.generateToken(user);

        String username =
                jwtService.extractUsername(token);

        assertEquals(
                "tarun@gmail.com",
                username
        );
    }

    @Test
    @DisplayName("Should validate generated token")
    void shouldValidateToken() {

        String token =
                jwtService.generateToken(user);

        assertTrue(
                jwtService.isTokenValid(token, user)
        );
    }

    @Test
    @DisplayName("Should invalidate token for different user")
    void shouldInvalidateToken() {

        User anotherUser = User.builder()
                .email("another@gmail.com")
                .password("password")
                .roles(Set.of(Role.ROLE_USER))
                .build();

        String token =
                jwtService.generateToken(user);

        assertFalse(
                jwtService.isTokenValid(token, anotherUser)
        );
    }

}