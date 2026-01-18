package com.curiousproductengineer.ticket;

import com.curiousproductengineer.ticket.application.classification.ai.GeminiLLmClient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TicketIntelligenceServiceApplication {

    static GeminiLLmClient client =  new GeminiLLmClient();
    public static void main(String[] args) {
        String response = client.generate("hello i am abhishek");

        System.out.println(response);
//        SpringApplication.run(TicketIntelligenceServiceApplication.class, args);
    }

}
