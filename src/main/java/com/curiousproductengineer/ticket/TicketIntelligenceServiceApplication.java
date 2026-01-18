package com.curiousproductengineer.ticket;

import com.curiousproductengineer.ticket.application.classification.ai.GeminiLLmClient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TicketIntelligenceServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(TicketIntelligenceServiceApplication.class, args);
    }

}
