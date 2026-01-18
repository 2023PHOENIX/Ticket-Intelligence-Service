package com.curiousproductengineer.ticket.application.service;

import com.curiousproductengineer.ticket.api.request.CreationalTicketRequest;
import com.curiousproductengineer.ticket.api.response.TicketResponse;
import com.curiousproductengineer.ticket.application.classification.ClassificationOrchestrator;
import com.curiousproductengineer.ticket.application.classification.ClassificationResult;
import com.curiousproductengineer.ticket.application.mapper.TicketMapper;
import com.curiousproductengineer.ticket.domain.model.Ticket;
import com.curiousproductengineer.ticket.domain.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;
    private final ClassificationOrchestrator classificationOrchestrator;

    @Transactional
    public ClassificationResult create(CreationalTicketRequest creationalTicketRequest) {
        Ticket ticket = Ticket.createNew(creationalTicketRequest.title(), creationalTicketRequest.description());
        Ticket persistedTicket = ticketRepository.save(ticket);
        return classificationOrchestrator.classify(persistedTicket);
    }

    @Transactional(readOnly = true)
    public TicketResponse getById(UUID id) {

        Ticket ticket = ticketRepository.findById(UUID.fromString(String.valueOf(id))).orElseThrow(() -> new RuntimeException("Ticket not found"));
        return TicketMapper.toTicketResponse(ticket);
    }

}
