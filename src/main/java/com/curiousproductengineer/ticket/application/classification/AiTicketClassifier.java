package com.curiousproductengineer.ticket.application.classification;

import com.curiousproductengineer.ticket.domain.model.Ticket;

///  we need to have the prompt ready before asking to the AI model
public class AiTicketClassifier implements TicketClassifier{

    @Override
    public ClassificationResult classify(Ticket ticket) {
        return null;
    }
}
