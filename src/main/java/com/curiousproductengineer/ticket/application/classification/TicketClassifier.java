package com.curiousproductengineer.ticket.application.classification;

import com.curiousproductengineer.ticket.domain.model.Ticket;


/// # Ticket Classifier
/// - This is contract for ticket classfiication.
/// - forces every concrete class to follow this contract.
public interface TicketClassifier {
    ClassificationResult classify(Ticket ticket);
}
