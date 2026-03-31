package com.bustracker.repository;

import com.bustracker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
    // SELECT * FROM users WHERE email = ?
    // This is the most important method in UserRepository.
    // Spring Security uses this to load a user during login.
    // When someone types their email + password, Spring calls
    // this method to find the user, then checks the password.

    boolean existsByEmail(String email);
    // Used during registration — check if email is already taken
    // before creating a new account.

    List<User> findByRole(User.Role role);
    // SELECT * FROM users WHERE role = ?
    // e.g. findByRole(Role.DRIVER) → all drivers
    // Admin uses this to manage users by role.

    Optional<User> findByEmailAndActiveTrue(String email);
    // SELECT * FROM users WHERE email = ? AND active = true
    // Only find ACTIVE users during login.
    // If admin deactivated a user, they cannot log in.
    // This single method handles both conditions cleanly.
}