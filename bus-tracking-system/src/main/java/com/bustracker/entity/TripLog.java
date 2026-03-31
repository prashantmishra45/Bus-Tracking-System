package com.bustracker.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "trip_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TripLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bus_id", nullable = false)
    private Bus bus;
    // Which bus made this trip.
    // Many trips can be made by the same bus over many days.

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "route_id", nullable = false)
    private Route route;
    // Which route this trip was on.
    // Stored separately because a bus could theoretically
    // switch routes — so we record the route at trip time.

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "driver_id", nullable = false)
    private User driver;
    // Which driver operated this trip.
    // Links to User table where role = DRIVER.

    @Column(nullable = false)
    private LocalDateTime startTime;
    // When did this trip start? e.g. 2026-03-20T08:30:00
    // LocalDateTime = date + time without timezone.
    // Hibernate maps this to TIMESTAMP in PostgreSQL.

    @Column
    private LocalDateTime endTime;
    // When did this trip end? Nullable — trip may still be ongoing.
    // Set when driver marks trip as complete or breakdown.

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TripStatus status = TripStatus.IN_PROGRESS;
    // Current state of this trip.

    public enum TripStatus {
        IN_PROGRESS,  // Trip is currently running
        COMPLETED,    // Trip finished normally
        BREAKDOWN     // Trip ended due to breakdown
    }
}