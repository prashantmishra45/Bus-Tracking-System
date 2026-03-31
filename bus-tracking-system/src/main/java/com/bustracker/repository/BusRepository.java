package com.bustracker.repository;

import com.bustracker.entity.Bus;
import com.bustracker.entity.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface BusRepository extends JpaRepository<Bus, Long> {

    Optional<Bus> findByBusNumber(String busNumber);
    // SELECT * FROM buses WHERE bus_number = ?
    // Used to check if a bus already exists before registering it.

    List<Bus> findByRoute(Route route);
    // SELECT * FROM buses WHERE route_id = ?
    // Get all buses currently assigned to a route.
    // Passenger uses this to see which buses are on their route.

    List<Bus> findByStatus(Bus.BusStatus status);
    // SELECT * FROM buses WHERE status = ?
    // e.g. findByStatus(BusStatus.OVERCROWDED) → all overcrowded buses
    // Admin uses this to see all buses needing attention.

    List<Bus> findByRouteAndStatus(Route route, Bus.BusStatus status);
    // SELECT * FROM buses WHERE route_id = ? AND status = ?
    // e.g. all ON_ROUTE buses on Route 1 — for live tracking.

    @Query("SELECT b FROM Bus b WHERE b.route.id = :routeId " +
            "AND b.status = 'ON_ROUTE'")
        // @Query lets you write JPQL (Java Persistence Query Language)
        // when the method name approach becomes too long or complex.
        // JPQL looks like SQL but uses Java CLASS names, not table names.
        // "Bus b" = the Bus entity, not the "buses" table.
        // "b.route.id" = navigate into Bus → Route → id field.
        // :routeId = named parameter, matched to @Param below.

    List<Bus> findActiveBusesByRoute(@Param("routeId") Long routeId);
    // @Param("routeId") binds the method parameter to :routeId in the query.
    // This is the main query for the live passenger tracking screen.
}
