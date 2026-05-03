package com.ai.chatapp;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

import java.util.*;

@Service
public class OllamaService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String OLLAMA_URL = "http://localhost:11434/api/chat";

    private final List<Map<String , String>> chatHistory = new ArrayList<>();

public String chat(String message) {
    // Add user message to chat history
    Map<String , String> userMessage = new HashMap<>();
    userMessage.put("role" ,"user");
    userMessage.put("content" , message);
    chatHistory.add(userMessage);

    //set headers
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);

    // Create request body
    Map <String , Object> body = new HashMap<>();
    body.put("model" , "llama3.2");
    body.put("messages" , chatHistory);
    body.put("stream" , false);

    //wrap body and headers in HttpEntity
    HttpEntity<Map<String , Object>> request = new HttpEntity<>(body, headers);

    //send request to ollama and get response
    ResponseEntity<Map> response = restTemplate.postForEntity(OLLAMA_URL, request, Map.class);

    // Extract assistant's response
    Map<String, Object> responseBody = response.getBody();
    Map<String , Object> assistantMessage = (Map<String , Object>) responseBody.get("message");
    String reply = assistantMessage.get("content").toString();

    //save assistant response to chat history
    Map <String , String> assistantHistory = new HashMap<>();
    assistantHistory.put("role" , "assistant");
    assistantHistory.put("content" , reply);
    chatHistory.add(assistantHistory);

    //return assistant's reply
    return reply;
    }

    // Optional: method to clear chat history
    public void clearHistory(){
        chatHistory.clear();
    }
}