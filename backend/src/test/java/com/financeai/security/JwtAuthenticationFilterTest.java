package com.financeai.security;

import com.financeai.entity.Role;
import com.financeai.entity.User;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.io.IOException;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JwtAuthenticationFilterTest {

    @Mock
    private JwtService jwtService;

    @Mock
    private UserDetailsService userDetailsService;

    @Mock
    private FilterChain filterChain;

    @InjectMocks
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    private User user;

    @BeforeEach
    void setUp() {

        SecurityContextHolder.clearContext();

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
    @DisplayName("Should skip authentication when Authorization header is missing")
    void shouldSkipAuthenticationWhenAuthorizationHeaderMissing()
            throws ServletException, IOException {

        MockHttpServletRequest request =
                new MockHttpServletRequest();

        MockHttpServletResponse response =
                new MockHttpServletResponse();

        jwtAuthenticationFilter.doFilterInternal(
                request,
                response,
                filterChain
        );

        verify(filterChain).doFilter(request, response);

        assertNull(
                SecurityContextHolder.getContext().getAuthentication()
        );
    }

    @Test
    @DisplayName("Should authenticate valid JWT")
    void shouldAuthenticateValidJwt()
            throws ServletException, IOException {

        MockHttpServletRequest request =
                new MockHttpServletRequest();

        request.addHeader(
                "Authorization",
                "Bearer valid-jwt-token"
        );

        MockHttpServletResponse response =
                new MockHttpServletResponse();

        when(jwtService.extractUsername("valid-jwt-token"))
                .thenReturn("tarun@gmail.com");

        when(userDetailsService.loadUserByUsername("tarun@gmail.com"))
                .thenReturn(user);

        when(jwtService.isTokenValid("valid-jwt-token", user))
                .thenReturn(true);

        jwtAuthenticationFilter.doFilterInternal(
                request,
                response,
                filterChain
        );

        verify(filterChain)
                .doFilter(request, response);

        assertNotNull(
                SecurityContextHolder.getContext().getAuthentication()
        );
    }

    @Test
    @DisplayName("Should not authenticate invalid JWT")
    void shouldNotAuthenticateInvalidJwt()
            throws ServletException, IOException {

        MockHttpServletRequest request =
                new MockHttpServletRequest();

        request.addHeader(
                "Authorization",
                "Bearer invalid-token"
        );

        MockHttpServletResponse response =
                new MockHttpServletResponse();

        when(jwtService.extractUsername("invalid-token"))
                .thenReturn("tarun@gmail.com");

        when(userDetailsService.loadUserByUsername("tarun@gmail.com"))
                .thenReturn(user);

        when(jwtService.isTokenValid("invalid-token", user))
                .thenReturn(false);

        jwtAuthenticationFilter.doFilterInternal(
                request,
                response,
                filterChain
        );

        verify(filterChain)
                .doFilter(request, response);

        assertNull(
                SecurityContextHolder.getContext().getAuthentication()
        );
    }

}