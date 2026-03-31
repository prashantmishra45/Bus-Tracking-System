package com.bustracker.repository;

import com.bustracker.entity.OccupancySnapshot;
import com.bustracker.entity.Bus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OccupancySnapshotRepository
        extends JpaRepository<OccupancySnapshot, Long> {

    List<OccupancySnapshot> findByBusAndRecordedAtBetween(
            Bus bus,
            LocalDateTime from,
            LocalDateTime to
    );
    // All occupancy snapshots for a bus in a time range.
    // Admin analytics: "show occupancy trend for Bus JH01-1234 today"

    List<OccupancySnapshot> findByAlertTriggeredTrue();
    // All snapshots where an overcrowd alert was fired.
    // Admin dashboard: "how many overcrowd events happened today?"

    @Query("SELECT AVG(o.occupancyPercentage) FROM OccupancySnapshot o " +
            "WHERE o.bus.route.id = :routeId " +
            "AND o.recordedAt >= :since")
    Double findAverageOccupancyByRoute(
            @Param("routeId") Long routeId,
            @Param("since") LocalDateTime since
    );
    // AVG() in JPQL = average function.
    // Returns the average occupancy % for all buses on a route
    // since a given time. Used for analytics dashboard chart.
    // Returns Double — could be null if no data, so not double primitive.
}