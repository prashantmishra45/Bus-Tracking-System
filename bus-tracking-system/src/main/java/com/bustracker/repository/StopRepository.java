package com.bustracker.repository;

import com.bustracker.entity.Stop;
import com.bustracker.entity.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StopRepository extends JpaRepository<Stop, Long> {

    List<Stop> findByRouteOrderBySequenceOrderAsc(Route route);
    // Generates: SELECT * FROM stops
    //            WHERE route_id = ?
    //            ORDER BY sequence_order ASC
    //
    // "OrderBySequenceOrderAsc" in the method name tells Spring
    // to sort results by the sequenceOrder field in ascending order.
    // This gives us stops in order: stop 1, stop 2, stop 3...
    // Critical for ETA calculation — we need stops in correct order.

    List<Stop> findByRoute_Id(Long routeId);
    // The underscore _ lets you navigate into a related entity's field.
    // "Route_Id" means: go into the Route object, get its id field.
    // Generates: SELECT * FROM stops WHERE route_id = ?
    // Useful when you only have the routeId, not the full Route object.

    void deleteByRoute(Route route);
    // Generates: DELETE FROM stops WHERE route_id = ?
    // Used when admin deletes a route — clean up all its stops too.
}