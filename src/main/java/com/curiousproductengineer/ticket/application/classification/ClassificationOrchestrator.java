package com.curiousproductengineer.ticket.application.classification;

import com.curiousproductengineer.ticket.domain.model.Ticket;
import org.springframework.stereotype.Service;

@Service
public class ClassificationOrchestrator {

    private final TicketClassifier fallBackClassifier;
    private final TicketClassifier aiTicketClassifier;

    public ClassificationOrchestrator(RuleBasedTicketClassifier classifier, AiTicketClassifier aiClassifier) {
        this.fallBackClassifier = classifier;
        this.aiTicketClassifier = aiClassifier;
    }

    public ClassificationResult classify(Ticket ticket) {
        try {

            return aiTicketClassifier.classify(ticket);
        } catch (Exception e) {
            return fallBackClassifier.classify(ticket);
        }
    }
}
