// OpenAIRequest.java
package com.museum.dto.openai;

import java.util.List;

public class OpenAIRequest {
    public String model;
    public List<Message> messages;
    public Integer max_tokens;
    public Double temperature;

    public OpenAIRequest(String model, List<Message> messages, Integer maxTokens, Double temperature) {
        this.model = model;
        this.messages = messages;
        this.max_tokens = maxTokens;
        this.temperature = temperature;
    }

    public static class Message {
        public String role;
        public String content;

        public Message(String role, String content) {
            this.role = role;
            this.content = content;
        }
    }
}