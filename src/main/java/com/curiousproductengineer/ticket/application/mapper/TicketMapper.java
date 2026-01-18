package com.curiousproductengineer.ticket.application.mapper;

import com.curiousproductengineer.ticket.api.response.TicketResponse;
import com.curiousproductengineer.ticket.domain.model.Ticket;

public class TicketMapper{

    public static TicketResponse toTicketResponse(Ticket ticket) {

        return new TicketResponse(ticket.getId(),ticket.getTitle(),
                ticket.getDescription(),
                ticket.getPriority(),
                ticket.getStatus(),
                ticket.getCreatedAt());
    }
}
