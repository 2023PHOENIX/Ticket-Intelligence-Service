package com.curiousproductengineer.ticket.api.response;

import com.curiousproductengineer.ticket.domain.model.Priority;
import com.curiousproductengineer.ticket.domain.model.Status;

import java.sql.Timestamp;
import java.util.UUID;

public record TicketResponse(UUID id, String title, String description, Priority priority, Status status, Timestamp createdAt) {
}
