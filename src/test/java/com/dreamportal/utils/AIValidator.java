package com.dreamportal.utils;

import com.theokanning.openai.completion.chat.ChatCompletionRequest;
import com.theokanning.openai.completion.chat.ChatMessage;
import com.theokanning.openai.completion.chat.ChatMessageRole;
import com.theokanning.openai.service.OpenAiService;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class AIValidator {
    private OpenAiService service;
    
    public AIValidator(String apiKey) {
        if (apiKey != null && !apiKey.isEmpty()) {
            this.service = new OpenAiService(apiKey, Duration.ofSeconds(30));
        }
    }
    
    public String classifyDream(String dreamName) {
        if (service == null) {
            System.out.println("OpenAI service not initialized, using fallback classification");
            return fallbackClassification(dreamName);
        }
        
        try {
            ChatMessage systemMessage = new ChatMessage(ChatMessageRole.SYSTEM.value(), 
                "You are a dream classifier. Classify dreams as either 'Good' or 'Bad' based on the dream name. Respond with only 'Good' or 'Bad'.");
            
            ChatMessage userMessage = new ChatMessage(ChatMessageRole.USER.value(), 
                "Classify this dream: \"" + dreamName + "\"");
            
            ChatCompletionRequest request = ChatCompletionRequest.builder()
                    .model("gpt-3.5-turbo")
                    .messages(Arrays.asList(systemMessage, userMessage))
                    .maxTokens(10)
                    .temperature(0.0)
                    .build();
            
            String response = service.createChatCompletion(request)
                    .getChoices().get(0).getMessage().getContent().trim();
            
            return response.equals("Good") ? "Good" : "Bad";
            
        } catch (Exception e) {
            System.err.println("AI classification failed: " + e.getMessage());
            return fallbackClassification(dreamName);
        }
    }
    
    private String fallbackClassification(String dreamName) {
        String lowerName = dreamName.toLowerCase();
        
        String[] badKeywords = {"monster", "nightmare", "chase", "lost", "falling", "trapped", 
                               "death", "scary", "failure", "exam", "test"};
        String[] goodKeywords = {"flying", "paradise", "winning", "love", "success", "happy", 
                                "beautiful", "vacation", "meeting", "family", "lottery"};
        
        for (String keyword : badKeywords) {
            if (lowerName.contains(keyword)) {
                return "Bad";
            }
        }
        
        for (String keyword : goodKeywords) {
            if (lowerName.contains(keyword)) {
                return "Good";
            }
        }
        
        return "Bad"; // Default to Bad if uncertain
    }
    
    public boolean validateDreamClassification(String dreamName, String expectedType) {
        String aiClassification = classifyDream(dreamName);
        boolean isCorrect = aiClassification.equals(expectedType);
        
        System.out.printf("Dream: \"%s\" | Expected: %s | AI: %s | Match: %s%n", 
                         dreamName, expectedType, aiClassification, isCorrect);
        
        return isCorrect;
    }
}