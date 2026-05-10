package com.ai.chatapp;

import java.util.*;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ChatController {

    private final GroqService groqService;

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request) {
        String reply = groqService.chat(request.getMessage());
        return new ChatResponse(reply);
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> status = new HashMap<>();
        status.put("status", "UP");
        status.put("model", "llama-3.3-70b-versatile");   
        status.put("version", "1.0.0");
        return status;
    }

    @DeleteMapping("/chat/history")
    public Map<String, String> clearHistory() {
        groqService.clearHistory();
        Map<String, String> response = new HashMap<>();
        response.put("message", "Chat history cleared successfully");
        return response;
    }
}