package ra.edu.ptit_cntt2_it211_session8_ex2.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it211_session8_ex2.model.entity.Flight;
import ra.edu.ptit_cntt2_it211_session8_ex2.model.entity.Ticket;
import ra.edu.ptit_cntt2_it211_session8_ex2.repository.FlightRepository;
import ra.edu.ptit_cntt2_it211_session8_ex2.repository.TicketRepository;
import ra.edu.ptit_cntt2_it211_session8_ex2.service.TicketService;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {

    private final FlightRepository flightRepository;
    private final TicketRepository ticketRepository;

    @Override
    public Ticket bookTicket(String flightNumber, String passengerName) {
        Flight flight = flightRepository.findByFlightNumber(flightNumber);

        if (flight == null) {
            throw new RuntimeException("Không tìm thấy chuyến bay");
        }

        int result = flightRepository.decreaseSeat(flightNumber);

        if (result == 0) {
            throw new RuntimeException("Chuyến bay đã hết vé");
        }

        Ticket ticket = Ticket.builder()
                .passengerName(passengerName)
                .flightId(flight.getId())
                .status("BOOKED")
                .build();

        return ticketRepository.save(ticket);
    }

    @Override
    public void cancelTicket(Long ticketId) {
        if (!ticketRepository.existsById(ticketId)) {
            throw new RuntimeException("Không tìm thấy vé");
        }
        ticketRepository.cancelTicket(ticketId);
    }
}
