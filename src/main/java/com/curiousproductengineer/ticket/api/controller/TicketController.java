package com.curiousproductengineer.ticket.api.controller;

import com.curiousproductengineer.ticket.api.request.CreationalTicketRequest;
import com.curiousproductengineer.ticket.api.response.TicketResponse;
import com.curiousproductengineer.ticket.application.classification.ClassificationResult;
import com.curiousproductengineer.ticket.application.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping
    public ClassificationResult createTicket(@RequestBody @Valid CreationalTicketRequest ticket) {
        return ticketService.create(ticket);
    }

    @GetMapping("/{id}")
    public TicketResponse getTicket(@PathVariable UUID id) {
        return ticketService.getById(id);
    }
}
