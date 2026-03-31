package com.bustracker.repository;

import com.bustracker.entity.TripLog;
import com.bustracker.entity.Bus;
import com.bustracker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface TripLogRepository extends JpaRepository<TripLog, Long> {

    Optional<TripLog> findByBusAndStatus(Bus bus, TripLog.TripStatus status);
    // Find the currently active trip for a bus.
    // e.g. findByBusAndStatus(bus, TripStatus.IN_PROGRESS)
    // A bus should only have ONE in-progress trip at a time.
    // Used when driver sends GPS ping — we need the current tripId.

    List<TripLog> findByDriverAndStartTimeBetween(
            User driver,
            LocalDateTime from,
            LocalDateTime to
    );
    // Generates: WHERE driver_id = ?
    //            AND start_time BETWEEN ? AND ?
    // "Between" keyword in method name = BETWEEN in SQL.
    // Used for reports: "show all trips by Driver X this week"

    @Query("SELECT t FROM TripLog t WHERE t.bus.route.id = :routeId " +
            "AND t.status = 'IN_PROGRESS'")
    List<TripLog> findActiveTripsOnRoute(@Param("routeId") Long routeId);
    // Find all trips currently running on a route.
    // Notice t.bus.route.id — we navigate through 3 entities:
    // TripLog → Bus → Route → id
    // This is the power of JPQL — you can navigate relationships
    // without writing complex JOINs.
}