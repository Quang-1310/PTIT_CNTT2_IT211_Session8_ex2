package ra.edu.ptit_cntt2_it211_session8_ex2.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import ra.edu.ptit_cntt2_it211_session8_ex2.model.dto.response.ApiDataResponse;
import ra.edu.ptit_cntt2_it211_session8_ex2.model.dto.response.BookTicketRequest;
import ra.edu.ptit_cntt2_it211_session8_ex2.model.entity.Ticket;
import ra.edu.ptit_cntt2_it211_session8_ex2.service.TicketService;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @PostMapping("/book")
    public ResponseEntity<ApiDataResponse<Ticket>> bookTicket(
            @Valid @RequestBody BookTicketRequest request
    ) {

        Ticket ticket = ticketService.bookTicket(
                request.getFlightNumber(),
                request.getPassengerName()
        );

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Đặt vé thành công",
                        ticket,
                        HttpStatus.OK
                ),
                HttpStatus.OK
        );
    }

    @PostMapping("/cancel/{ticketId}")
    public ResponseEntity<ApiDataResponse<?>> cancelTicket(
            @PathVariable Long ticketId
    ) {

        ticketService.cancelTicket(ticketId);

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Hủy vé thành công",
                        null,
                        HttpStatus.OK
                ),
                HttpStatus.OK
        );
    }

}
