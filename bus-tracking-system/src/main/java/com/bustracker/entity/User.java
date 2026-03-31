package com.bustracker.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;
    // Used for login. Must be unique — no two users share an email.

    @Column(nullable = false)
    private String password;
    // NEVER store plain text passwords.
    // We will encode this using BCryptPasswordEncoder in Spring Security.
    // e.g. "mypassword123" gets stored as "$2a$10$xyzabc..."
    // BCrypt is a one-way hash — you can never decode it back.

    @Column(nullable = false)
    private String name;
    // Full name of the user. e.g. "Prashant Kumar"

    @Column
    private String phone;
    // Optional phone number. Useful for drivers and passengers.

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;
    // Which type of user is this?
    // One table, three roles — cleaner than three separate tables
    // for a project of this size.

    @Column(nullable = false)
    private Boolean active = true;
    // Soft delete — instead of deleting a user, just set active = false.
    // This preserves historical data (complaints, trip logs).

    // -------------------------------------------------------
    // ROLE ENUM
    // -------------------------------------------------------
    public enum Role {
        PASSENGER,  // Can view buses, file complaints
        DRIVER,     // Can send GPS pings, update occupancy
        ADMIN       // Can manage routes, buses, view analytics
    }
    // Spring Security will read this role and decide what
    // each user is allowed to access.
    // e.g. only ADMIN can call DELETE /api/routes
    // e.g. only DRIVER can call POST /api/driver/ping
}