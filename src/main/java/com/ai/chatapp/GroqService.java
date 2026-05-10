package com.ai.chatapp;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import java.util.*;

@Service
public class GroqService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String GROQ_URL = "https://api.groq.com/openai/v1/chat/completions";
    private final String apiKey;
    private final List<Map<String, String>> chatHistory = new ArrayList<>();

    public GroqService() {
        Dotenv dotenv = Dotenv.load();
        this.apiKey = dotenv.get("GROQ_API_KEY");
    }

    public String chat(String message) {
        // Add user message to history
        Map<String, String> userMessage = new HashMap<>();
        userMessage.put("role", "user");
        userMessage.put("content", message);
        chatHistory.add(userMessage);

        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        // Build request body
        Map<String, Object> body = new HashMap<>();
        body.put("model", "llama-3.3-70b-versatile");
        body.put("messages", chatHistory);

        // Wrap into HttpEntity
        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        // Send request to Groq
        ResponseEntity<Map> response = restTemplate.postForEntity(
            GROQ_URL, request, Map.class
        );

        // Extract reply
        Map<String, Object> responseBody = response.getBody();
        List<Map<String, Object>> choices = 
            (List<Map<String, Object>>) responseBody.get("choices");
        Map<String, Object> firstChoice = choices.get(0);
        Map<String, Object> assistantMessage = 
            (Map<String, Object>) firstChoice.get("message");
        String reply = assistantMessage.get("content").toString();

        // Save to history
        Map<String, String> assistantHistory = new HashMap<>();
        assistantHistory.put("role", "assistant");
        assistantHistory.put("content", reply);
        chatHistory.add(assistantHistory);

        return reply;
    }

    public void clearHistory() {
        chatHistory.clear();
    }
}