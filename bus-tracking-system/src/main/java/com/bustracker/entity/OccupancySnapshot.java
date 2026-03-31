package com.bustracker.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "occupancy_snapshots")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OccupancySnapshot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bus_id", nullable = false)
    private Bus bus;
    // Which bus this snapshot belongs to.

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trip_log_id", nullable = false)
    private TripLog tripLog;
    // Which trip this snapshot is part of.
    // This links occupancy data to a specific trip for analytics.

    @Column(nullable = false)
    private Integer passengerCount;
    // Actual number of passengers at this moment.

    @Column(nullable = false)
    private Double occupancyPercentage;
    // (passengerCount / bus.capacity) * 100
    // e.g. 51 passengers in a 60-seat bus = 85.0%
    // Pre-calculated and stored so analytics queries are fast.
    // We don't want to recalculate this every time dashboard loads.

    @Column(nullable = false)
    private Double latitude;

    @Column(nullable = false)
    private Double longitude;
    // Where was the bus when this snapshot was taken?
    // Useful for heatmaps — "this area always gets overcrowded at 9am"

    @Column(nullable = false)
    private LocalDateTime recordedAt;
    // Exact timestamp of this snapshot.
    // Analytics uses this to build time-based charts.

    @Column(nullable = false)
    private Boolean alertTriggered = false;
    // Was an overcrowd Kafka alert fired for this snapshot?
    // true when occupancyPercentage >= 85.0
    // Stored so we don't fire duplicate alerts for the same event.
}