package com.bustracker.repository;

import com.bustracker.entity.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
// Tells Spring: "this is a Repository bean — manage it."
// Spring will automatically create an implementation of this
// interface at runtime. You never write the actual DB code.

public interface RouteRepository extends JpaRepository<Route, Long> {
// interface — not a class. You define WHAT you want, Spring does HOW.
// JpaRepository<Route, Long> means:
//   Route = which Entity this repository manages
//   Long  = the data type of the primary key (our id field)
//
// By extending JpaRepository you get these FREE methods instantly:
//   save(route)          → INSERT or UPDATE
//   findById(id)         → SELECT WHERE id = ?
//   findAll()            → SELECT * FROM routes
//   deleteById(id)       → DELETE WHERE id = ?
//   existsById(id)       → SELECT COUNT WHERE id = ?
//   count()              → SELECT COUNT(*) FROM routes
// You don't write any of these — they just work.

    Optional<Route> findByName(String name);
    // Spring reads the method name "findByName" and generates:
    // SELECT * FROM routes WHERE name = ?
    // Optional means: might return a Route, might return empty.
    // Always use Optional for single results — never return null.

    List<Route> findByActiveTrue();
    // Generates: SELECT * FROM routes WHERE active = true
    // Used to show only currently running routes to passengers.

    boolean existsByName(String name);
    // Generates: SELECT COUNT(*) FROM routes WHERE name = ?
    // Returns true if a route with that name already exists.
    // Used before creating a new route to prevent duplicates.
}
