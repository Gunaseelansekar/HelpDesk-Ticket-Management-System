package com.helpdesk.controller;

import com.helpdesk.dto.CreateTicketRequest;
import com.helpdesk.dto.TicketResponse;
import com.helpdesk.service.TicketService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    @GetMapping("/my-tickets")
    public List<TicketResponse> getMyTickets() {

        return ticketService.getMyTickets();
    }

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TicketResponse createTicket(
            @Valid @RequestBody CreateTicketRequest request) {

        return ticketService.createTicket(request);
    }
}