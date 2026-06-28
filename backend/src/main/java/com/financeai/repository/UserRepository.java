package com.financeai.repository;

import com.financeai.entity.Role;
import com.financeai.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Find user by email.
     */
    Optional<User> findByEmail(String email);

    /**
     * Check whether email already exists.
     */
    boolean existsByEmail(String email);

    /**
     * Find users by role.
     */
    List<User> findByRole(Role role);

    /**
     * Search users by first name.
     */
    List<User> findByFirstNameContainingIgnoreCase(String firstName);

    /**
     * Search users by last name.
     */
    List<User> findByLastNameContainingIgnoreCase(String lastName);

    /**
     * Search users by full name.
     */
    List<User> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
            String firstName,
            String lastName
    );

    /**
     * Active users.
     */
    List<User> findByEnabledTrue();

    /**
     * Locked users.
     */
    List<User> findByAccountNonLockedFalse();

    /**
     * Paginated users.
     */
    @SuppressWarnings("null")
    Page<User> findAll(Pageable pageable);

}