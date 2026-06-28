package com.financeai.service;

import com.financeai.dto.LoginRequest;
import com.financeai.dto.LoginResponse;
import com.financeai.dto.RegisterRequest;
import com.financeai.entity.Role;
import com.financeai.entity.User;
import com.financeai.exception.UnauthorizedException;
import com.financeai.repository.UserRepository;
import com.financeai.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtTokenProvider jwtTokenProvider;

    private final Map<String, Date> tokenBlacklist = new ConcurrentHashMap<>();
    /**
     * Register New User
     */
    @SuppressWarnings("null")
    public LoginResponse register(RegisterRequest request) {

        log.info("Registering user with email : {}", request.getEmail());

        if (userRepository.existsByEmail(request.getEmail())) {

            throw new IllegalArgumentException(
                    "Email already exists."
            );

        }

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(
                        passwordEncoder.encode(request.getPassword())
                )
                .role(Role.ROLE_USER)
                .enabled(true)
                .accountNonLocked(true)
                .build();

        User savedUser = userRepository.save(user);

        String token = jwtTokenProvider.generateToken(savedUser.getEmail());

        log.info("User registered successfully : {}", savedUser.getEmail());

        return LoginResponse.builder()
                .token(token)
                .tokenType("Bearer")
                .userId(savedUser.getId())
                .firstName(savedUser.getFirstName())
                .lastName(savedUser.getLastName())
                .email(savedUser.getEmail())
                .role(savedUser.getRole())
                .build();

    }

    /**
     * Login User
     */
    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {

        log.info("Login request for {}", request.getEmail());

        Authentication authentication = authenticate(
                request.getEmail(),
                request.getPassword()
        );

        User user = findUserByEmail(request.getEmail());

        String token =
                jwtTokenProvider.generateToken(authentication);

        log.info("Login successful : {}", user.getEmail());

        return mapToLoginResponse(user, token);

    }

    /**
     * Authenticate Credentials
     */
    private Authentication authenticate(String email,
                                        String password) {

        try {

            return authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            email,
                            password
                    )
            );

        } catch (BadCredentialsException ex) {

            throw new UnauthorizedException(
                    "Invalid email or password."
            );

        } catch (DisabledException ex) {

            throw new UnauthorizedException(
                    "User account is disabled."
            );

        }

    }


    /**
     * Convert User to LoginResponse
     */
    private LoginResponse mapToLoginResponse(User user,
                                             String token) {

        return LoginResponse.builder()
                .token(token)
                .tokenType("Bearer")
                .userId(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .role(user.getRole())
                .build();

    }

    /* ===========================
       JWT HELPER METHODS
       =========================== */

    @SuppressWarnings("unused")
    public String generateToken(String email) {

        User user = findUserByEmail(email);

        return jwtTokenProvider.generateToken(email);
    }

    public boolean validateToken(String token) {

        if (isTokenBlacklisted(token)) {
            return false;
        }

        return jwtTokenProvider.validateToken(token);
    }

    public String extractEmail(String token) {
        return jwtTokenProvider.getUsernameFromToken(token);
    }

    public Date getTokenExpiry(String token) {
        return jwtTokenProvider.getExpirationDate(token);
    }

    /* ===========================
       USER CONTEXT METHODS
       =========================== */

    public User getCurrentUser() {

        Object principal =
                SecurityContextHolder.getContext()
                        .getAuthentication()
                        .getPrincipal();

        String email;

        if (principal instanceof org.springframework.security.core.userdetails.UserDetails userDetails) {
            email = userDetails.getUsername();
        } else {
            email = principal.toString();
        }

        return findUserByEmail(email);
    }

    public Long getCurrentUserId() {
        return getCurrentUser().getId();
    }

    public String getCurrentUserEmail() {
        return getCurrentUser().getEmail();
    }

    public boolean isAuthenticated() {
        return SecurityContextHolder.getContext()
                .getAuthentication() != null;
    }

    /* ===========================
       LOGOUT METHODS
       =========================== */

    public void logout(String token) {

        if (token != null && jwtTokenProvider.validateToken(token)) {

            Date expiry = jwtTokenProvider.getExpirationDate(token);

            tokenBlacklist.put(token, expiry);

            SecurityContextHolder.clearContext();

            log.info("User logged out successfully");

        }

    }

    private boolean isTokenBlacklisted(String token) {
        return tokenBlacklist.containsKey(token);
    }

    /* ===========================
       REFRESH TOKEN (BASIC)
       =========================== */

    public String refreshToken(String token) {

        if (!validateToken(token)) {
            throw new RuntimeException("Invalid token");
        }

        String email = extractEmail(token);

        return jwtTokenProvider.generateToken(email);
    }

    /* ===========================
       USER LOOKUP
       =========================== */

    @SuppressWarnings("null")
    public User findUserById(Long id) {

        return userRepository.findById(id)
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "User not found with id : " + id
                        ));
    }

    public User findUserByEmail(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "User not found with email : " + email
                        ));
    }

}