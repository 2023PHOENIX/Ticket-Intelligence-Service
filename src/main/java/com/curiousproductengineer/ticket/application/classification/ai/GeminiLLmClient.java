package com.curiousproductengineer.ticket.application.classification.ai;

import com.curiousproductengineer.ticket.config.GeminiConfig;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class GeminiLLmClient implements LlmClient {
    private final Client client = new GeminiConfig().getClient();
    Logger logger = LoggerFactory.getLogger(GeminiLLmClient.class);

    @Override
    public String generate(String prompt) {
        logger.info("Generating Gemini LLM Client");
        try {
            GenerateContentResponse response = client.models.generateContent(
                    "gemini-2.5-flash",
                    prompt,
                    null
            );
            logger.info("Gemini-1.5-flash response: {}", response);
            return response.text();
        } catch (Exception e) {
            logger.error("Failed to generate Gemini-2.0-flash.", e);
            return "Unable to analyze ticket at the time.";
        }
    }
}
