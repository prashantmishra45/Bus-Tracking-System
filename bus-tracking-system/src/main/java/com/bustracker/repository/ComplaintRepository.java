package com.bustracker.repository;

import com.bustracker.entity.Complaint;
import com.bustracker.entity.Bus;
import com.bustracker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

    List<Complaint> findByPassenger(User passenger);
    // All complaints filed by a specific passenger.
    // Passenger portal: "my complaints" screen.

    List<Complaint> findByBus(Bus bus);
    // All complaints about a specific bus.
    // Admin: "this bus has 12 complaints this month"

    List<Complaint> findByStatus(Complaint.ComplaintStatus status);
    // All complaints with a given status.
    // Admin: filter complaints by PENDING, IN_REVIEW etc.

    List<Complaint> findByIssueType(Complaint.IssueType issueType);
    // Admin analytics: "how many RASH_DRIVING complaints this month?"

    @Query("SELECT c.issueType, COUNT(c) FROM Complaint c " +
            "WHERE c.route.id = :routeId " +
            "GROUP BY c.issueType " +
            "ORDER BY COUNT(c) DESC")
    List<Object[]> findComplaintSummaryByRoute(@Param("routeId") Long routeId);
    // This is the most complex query we've written so far.
    // GROUP BY groups all complaints by issue type.
    // COUNT(c) counts how many complaints per type.
    // ORDER BY COUNT DESC = most complained issue first.
    // Returns List<Object[]> because result has 2 columns:
    //   Object[0] = IssueType enum value
    //   Object[1] = Long count
    // e.g. [[RASH_DRIVING, 8], [OVERCROWDING, 5], [LATE_ARRIVAL, 3]]
    // This powers the "complaint breakdown" pie chart in admin dashboard.

    Long countByBusAndStatus(Bus bus, Complaint.ComplaintStatus status);
    // COUNT of complaints for a bus with a specific status.
    // e.g. "Bus JH01-1234 has 5 PENDING complaints"
}

