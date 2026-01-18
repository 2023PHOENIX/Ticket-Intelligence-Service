package com.curiousproductengineer.ticket.application.classification;

import com.curiousproductengineer.ticket.domain.model.Ticket;
import org.springframework.stereotype.Service;

@Service
public class ClassificationOrchestrator {

    private TicketClassifier fallBackClassifier;

    public ClassificationOrchestrator(RuleBasedTicketClassifier classifier) {
        this.fallBackClassifier = classifier;
    }

    public ClassificationResult classify(Ticket ticket){
        return fallBackClassifier.classify(ticket);
    }
}
