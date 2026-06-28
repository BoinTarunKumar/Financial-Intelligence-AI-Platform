package com.financeai.util;

import com.financeai.entity.Role;
import com.financeai.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class JwtUtilTest {

    private JwtUtil jwtUtil;

    private User user;

    @BeforeEach
    void setUp() {

        jwtUtil = new JwtUtil();

        ReflectionTestUtils.setField(
                jwtUtil,
                "secretKey",
                "mySecretKeymySecretKeymySecretKeymySecretKey"
        );

        ReflectionTestUtils.setField(
                jwtUtil,
                "jwtExpiration",
                3600000L
        );

        ReflectionTestUtils.setField(
                jwtUtil,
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
    @DisplayName("Should generate JWT token")
    void shouldGenerateJwtToken() {

        String token = jwtUtil.generateToken(user);

        assertNotNull(token);
        assertFalse(token.isBlank());
    }

    @Test
    @DisplayName("Should generate refresh token")
    void shouldGenerateRefreshToken() {

        String token = jwtUtil.generateRefreshToken(user);

        assertNotNull(token);
        assertFalse(token.isBlank());
    }

    @Test
    @DisplayName("Should extract username")
    void shouldExtractUsername() {

        String token = jwtUtil.generateToken(user);

        String username = jwtUtil.extractUsername(token);

        assertEquals("tarun@gmail.com", username);
    }

    @Test
    @DisplayName("Should validate token")
    void shouldValidateToken() {

        String token = jwtUtil.generateToken(user);

        assertTrue(
                jwtUtil.isTokenValid(token, user)
        );
    }

    @Test
    @DisplayName("Should reject token for another user")
    void shouldRejectTokenForAnotherUser() {

        User anotherUser = User.builder()
                .email("another@gmail.com")
                .password("password")
                .roles(Set.of(Role.ROLE_USER))
                .build();

        String token = jwtUtil.generateToken(user);

        assertFalse(
                jwtUtil.isTokenValid(token, anotherUser)
        );
    }

}