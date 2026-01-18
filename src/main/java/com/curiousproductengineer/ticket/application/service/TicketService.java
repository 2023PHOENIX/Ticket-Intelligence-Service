package com.curiousproductengineer.ticket.application.service;

import com.curiousproductengineer.ticket.api.request.CreationalTicketRequest;
import com.curiousproductengineer.ticket.api.response.TicketResponse;
import com.curiousproductengineer.ticket.application.mapper.TicketMapper;
import com.curiousproductengineer.ticket.domain.model.Ticket;
import com.curiousproductengineer.ticket.domain.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }
    @Transactional
    public TicketResponse create(CreationalTicketRequest creationalTicketRequest) {

        Ticket ticket = Ticket.createNew(creationalTicketRequest.title(), creationalTicketRequest.description());
        Ticket persistedTicket = ticketRepository.save(ticket);

        return TicketMapper.toTicketResponse(persistedTicket);
    }

    @Transactional(readOnly = true)
    public TicketResponse getById(UUID id) {

        Ticket ticket = ticketRepository.findById(UUID.fromString(String.valueOf(id))).orElseThrow(() -> new RuntimeException("Ticket not found"));
        return TicketMapper.toTicketResponse(ticket);
    }

}
