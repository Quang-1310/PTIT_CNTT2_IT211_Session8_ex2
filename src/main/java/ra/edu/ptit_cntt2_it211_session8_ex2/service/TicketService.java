package ra.edu.ptit_cntt2_it211_session8_ex2.service;

import ra.edu.ptit_cntt2_it211_session8_ex2.model.entity.Ticket;

public interface TicketService {
    Ticket bookTicket(String flightNumber, String passengerName);
    void cancelTicket(Long ticketId);
}
