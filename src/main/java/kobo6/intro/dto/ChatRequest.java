// ChatRequest.java - リクエストDTO
package com.museum.dto;

import java.util.List;

public class ChatRequest {
    public String message;
    public String userType;
    public List<Message> conversationHistory;

    public static class Message {
        public int id;
        public String text;
        public String sender;
    }
}