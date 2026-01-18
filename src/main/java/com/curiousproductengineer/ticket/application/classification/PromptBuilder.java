package com.curiousproductengineer.ticket.application.classification;

import com.curiousproductengineer.ticket.domain.model.Ticket;

public class PromptBuilder {

    public static String build(Ticket ticket) {
        return """
                       You are an AI system that classifies support tickets.
                
                       Allowed categories:
                       - BUG
                       - FEATURE_REQUEST
                       - PAYMENT
                       - ACCOUNT
                       - OTHER
                
                       Allowed priorities:
                       - LOW
                       - MEDIUM
                       - HIGH
                       - CRITICAL
                
                       Return ONLY valid JSON in this format:
                       {
                         "category": "<CATEGORY>",
                         "priority": "<PRIORITY>",
                         "confidence": <number between 0 and 1>
                       }
                
                       Ticket title:
                       %s
                
                       Ticket description:
                       %s 
                
                """.formatted(ticket.getTitle(), ticket.getCategory());
    }
}

