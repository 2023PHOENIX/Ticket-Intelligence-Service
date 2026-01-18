package com.curiousproductengineer.ticket.application.classification.ai;

import com.curiousproductengineer.ticket.config.GeminiConfig;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class GeminiLLmClient implements LlmClient {

    private final Client client;

    public GeminiLLmClient(Client client){
        this.client = client;
    }

    @Override
    public String generate(String prompt) {
        log.atInfo().log("Invoking the Gemini LLM model");
        try {
            GenerateContentResponse response = client.models.generateContent(
                    "gemini-2.5-flash",
                    prompt,
                    null
            );
            if (response == null || response.text() == null) {
                throw new IllegalStateException("Empty Gemini response");
            }
            return response.text();
        } catch (Exception e) {
            log.atError().log("Failed to generate Gemini-2.0-flash. {}", e.getMessage());
            throw new RuntimeException("LLM invocation failed",e);
        }
    }
}
