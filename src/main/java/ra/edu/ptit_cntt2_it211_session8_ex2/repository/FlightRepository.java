package ra.edu.ptit_cntt2_it211_session8_ex2.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ra.edu.ptit_cntt2_it211_session8_ex2.model.entity.Flight;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {

    Flight findByFlightNumber(String flightNumber);

    @Modifying
    @Transactional
    @Query("""
            UPDATE Flight f
            SET f.availableSeats = f.availableSeats - 1
            WHERE f.flightNumber = :flightNumber
            AND f.availableSeats > 0
            """)
    int decreaseSeat(@Param("flightNumber") String flightNumber);
}
