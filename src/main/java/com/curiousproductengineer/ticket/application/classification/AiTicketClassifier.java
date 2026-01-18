package com.curiousproductengineer.ticket.application.classification;

import com.curiousproductengineer.ticket.application.classification.ai.JsonExtractor;
import com.curiousproductengineer.ticket.application.classification.ai.LlmClient;
import com.curiousproductengineer.ticket.domain.model.Category;
import com.curiousproductengineer.ticket.domain.model.Priority;
import com.curiousproductengineer.ticket.domain.model.Ticket;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;


///  we need to have the prompt ready before asking to the AI model
@Component
@Slf4j
public class AiTicketClassifier implements TicketClassifier {

    private final LlmClient llmClient;
    private final ObjectMapper objectMapper;

    AiTicketClassifier(LlmClient llmClient) {
        this.llmClient = llmClient;
        this.objectMapper = new ObjectMapper();
    }


    @Override
    public ClassificationResult classify(Ticket ticket) {
        try {

            String prompt = PromptBuilder.build(ticket);

            long start = System.currentTimeMillis();
            String rawResponse = llmClient.generate(prompt);
            log.info("Raw response time: {}", System.currentTimeMillis() - start);
            log.atInfo().log("Response {}", rawResponse);
            // comment: harden the response
            String jsonOnly = JsonExtractor.extract(rawResponse);

            log.atInfo().log("JSON Only: {}", jsonOnly);

            Map parsed = objectMapper.readValue(jsonOnly, Map.class);

            Category category = Category.valueOf(parsed.get("category").toString());
            Priority priority = Priority.valueOf(parsed.get("priority").toString());
            double confidence = Double.parseDouble(parsed.get("confidence").toString());

            if (!ConfidencePolicy.isConfident(confidence)) {
                throw new IllegalStateException("LLM is not confident");
            }
            return new ClassificationResult(category, priority, confidence, true);
        } catch (Exception e) {
            log.warn("Ai classification rejected fallback.: reason {}", e.getMessage());
            throw new RuntimeException("Ai classification rejected {}");
        }
    }
}
