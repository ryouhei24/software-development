// OpenAIClient.java - REST Client
        package com.museum.client;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import com.museum.dto.openai.OpenAIRequest;
import com.museum.dto.openai.OpenAIResponse;

@RegisterRestClient(configKey = "openai-api")
public interface OpenAIClient {

    @POST
    @Path("/chat/completions")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    OpenAIResponse createChatCompletion(
            @HeaderParam("Authorization") String authorization,
            OpenAIRequest request
    );
}