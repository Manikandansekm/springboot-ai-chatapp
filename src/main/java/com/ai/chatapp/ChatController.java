package com.ai.chatapp;

import java.util.HashMap;
import java.util.*;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ChatController {
    private final OllamaService ollamaService;

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request)
    {   
        String response = ollamaService.chat(request.getMessage());
        return new ChatResponse(response);
    }    
    
    @GetMapping("/health")
    public Map<String , String> health(){
        Map< String , String> status = new HashMap<>();
        status.put("status","UP");
        status.put("model" , "llama3.2");
        status.put("version" , "1.0.0");
        return status;
    
    }
    @DeleteMapping("chat/history")
    public Map<String , String> clearHistory(){
        ollamaService.clearHistory();
        Map<String , String> response = new HashMap<>();
        response.put("message" , "Chat history cleared successfully");
        return response;
    }
    

}
