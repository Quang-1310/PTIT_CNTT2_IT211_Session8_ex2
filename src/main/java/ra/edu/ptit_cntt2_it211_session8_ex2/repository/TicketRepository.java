package ra.edu.ptit_cntt2_it211_session8_ex2.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ra.edu.ptit_cntt2_it211_session8_ex2.model.entity.Ticket;

import java.time.LocalDateTime;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    @Modifying
    @Transactional
    @Query("""
            UPDATE Ticket t
            SET t.status = 'CANCELED'
            WHERE t.id = :ticketId
            """)
    void cancelTicket(@Param("ticketId") Long ticketId);

    @Query("""
            SELECT CASE WHEN COUNT(t) > 0 THEN true ELSE false END
            FROM Ticket t, Flight f
            WHERE t.flightId = f.id
            AND t.id = :ticketId
            AND f.departureTime < :limitTime
            """)
    Boolean isCancelTooLate(@Param("ticketId") Long ticketId,
                                    @Param("limitTime") LocalDateTime limitTime);
}
