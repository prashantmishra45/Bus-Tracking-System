package com.bustracker.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "complaints")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Complaint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "passenger_id", nullable = false)
    private User passenger;
    // Who filed this complaint. Must be a User with role = PASSENGER.

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bus_id", nullable = false)
    private Bus bus;
    // Which bus the complaint is about.

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "route_id", nullable = false)
    private Route route;
    // Which route this complaint is associated with.
    // Stored at complaint time — for analytics grouping by route.

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IssueType issueType;
    // Category of the complaint. Makes analytics easier —
    // instead of reading free text, you can count by category.

    @Column(length = 500)
    private String description;
    // Optional free text from passenger. Max 500 characters.
    // length = 500 tells Hibernate to create VARCHAR(500) in DB.

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ComplaintStatus status = ComplaintStatus.PENDING;
    // Admin updates this as they review complaints.

    @Column(nullable = false)
    private LocalDateTime createdAt;
    // When was this complaint filed?

    @PrePersist
    // @PrePersist is a Hibernate lifecycle hook.
    // This method runs AUTOMATICALLY just before the entity is
    // saved to the database for the first time.
    // You never call this method yourself — Hibernate calls it.
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
    // This auto-sets createdAt when a complaint is filed.
    // You don't need to set it manually in your service.

    public enum IssueType {
        RASH_DRIVING,     // Driver driving dangerously
        OVERCROWDING,     // Bus was too crowded
        LATE_ARRIVAL,     // Bus arrived much later than scheduled
        BREAKDOWN,        // Bus broke down mid-route
        STAFF_BEHAVIOUR,  // Driver/conductor was rude
        OTHER
    }

    public enum ComplaintStatus {
        PENDING,      // Filed, not yet reviewed
        IN_REVIEW,    // Admin is looking at it
        RESOLVED,     // Action taken
        DISMISSED     // Complaint found invalid
    }
}
