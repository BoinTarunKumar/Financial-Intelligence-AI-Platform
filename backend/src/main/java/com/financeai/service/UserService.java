package com.financeai.service;

import com.financeai.dto.UserResponse;
import com.financeai.entity.User;
import com.financeai.exception.ResourceNotFoundException;
import com.financeai.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;

    /**
     * Get user by id
     */
    @SuppressWarnings("null")
public UserResponse getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id: " + id
                        )
                );

        return mapToResponse(user);
    }

    /**
     * Get user by email
     */
    public UserResponse getUserByEmail(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with email: " + email
                        )
                );

        return mapToResponse(user);
    }

    /**
     * Get all users
     */
    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    /**
     * Get paginated users
     */
    public Page<UserResponse> getAllUsers(Pageable pageable) {

        return userRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    /**
     * Get active users
     */
    public List<UserResponse> getActiveUsers() {

        return userRepository.findByEnabledTrue()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    /**
     * Get locked users
     */
    public List<UserResponse> getLockedUsers() {

        return userRepository.findByAccountNonLockedFalse()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    /**
     * Search users by name
     */
    public List<UserResponse> searchUsers(String keyword) {

        return userRepository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
                        keyword,
                        keyword
                )
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    /**
     * Get users by role
     */
    public List<UserResponse> getUsersByRole(String role) {

        return userRepository.findAll()
                .stream()
                .filter(user -> user.getRole().name().equalsIgnoreCase(role))
                .map(this::mapToResponse)
                .toList();
    }

    /**
     * Count users
     */
    public long countUsers() {
        return userRepository.count();
    }

    /**
     * Mapping
     */
    private UserResponse mapToResponse(User user) {

        return UserResponse.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .role(user.getRole())
                .enabled(user.isEnabled())
                .accountNonLocked(user.isAccountNonLocked())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }

        /**
     * Get current logged-in user
     */
    public UserResponse getCurrentUser(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with email: " + email
                        )
                );

        return mapToResponse(user);
    }

    /**
     * Update user
     */
    @SuppressWarnings("null")
@Transactional
    public UserResponse updateUser(Long id, UserResponse request) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id: " + id
                        )
                );

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEnabled(request.isEnabled());
        user.setAccountNonLocked(request.isAccountNonLocked());

        if (request.getRole() != null) {
            user.setRole(request.getRole());
        }

        User updatedUser = userRepository.save(user);

        return mapToResponse(updatedUser);
    }

    /**
     * Delete user
     */
    @SuppressWarnings("null")
@Transactional
    public void deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id: " + id
                        )
                );

        userRepository.delete(user);
    }
}