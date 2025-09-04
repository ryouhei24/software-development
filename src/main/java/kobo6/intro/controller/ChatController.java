// ChatController.java - REST エンドポイント
package com.museum.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import com.museum.dto.ChatRequest;
import com.museum.dto.ChatResponse;
import com.museum.service.OpenAIService;

@Path("/api/chat")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ChatController {

    @Inject
    OpenAIService openAIService;

    @POST
    public Response chat(ChatRequest request) {
        try {
            if (request.message == null || request.message.trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity(new ChatResponse("メッセージが空です"))
                        .build();
            }

            String response = openAIService.generateResponse(request);
            return Response.ok(new ChatResponse(response)).build();

        } catch (Exception e) {
            System.err.println("チャット処理エラー: " + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(new ChatResponse("システムエラーが発生しました"))
                    .build();
        }
    }
}