// OpenAIService.java - OpenAI API連携サービス
package com.museum.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import com.museum.client.OpenAIClient;
import com.museum.dto.ChatRequest;
import com.museum.dto.openai.OpenAIRequest;
import com.museum.dto.openai.OpenAIResponse;

import java.util.List;
import java.util.ArrayList;

@ApplicationScoped
public class OpenAIService {

    @Inject
    @RestClient
    OpenAIClient openAIClient;

    @Inject
    MuseumKnowledgeBase knowledgeBase;

    @ConfigProperty(name = "openai.api.key")
    String apiKey;

    public String generateResponse(ChatRequest request) {
        try {
            // システムプロンプトを構築
            String systemPrompt = buildSystemPrompt(request.userType);

            // 会話履歴を含むメッセージリストを構築
            List<OpenAIRequest.Message> messages = buildMessages(systemPrompt, request);

            // OpenAI API リクエストを作成
            OpenAIRequest openAIRequest = new OpenAIRequest(
                    "gpt-3.5-turbo",
                    messages,
                    150,
                    0.7
            );

            // API呼び出し
            OpenAIResponse response = openAIClient.createChatCompletion(
                    "Bearer " + apiKey,
                    openAIRequest
            );

            return response.choices.get(0).message.content;

        } catch (Exception e) {
            System.err.println("OpenAI API呼び出しエラー: " + e.getMessage());
            return "申し訳ありません、現在システムに問題が発生しています。";
        }
    }

    private String buildSystemPrompt(String userType) {
        StringBuilder prompt = new StringBuilder();
        prompt.append("あなたは博物館の案内AIアシスタントです。");

        if ("子供".equals(userType)) {
            prompt.append("子供向けに、やさしくわかりやすい言葉で説明してください。");
            prompt.append("「〜です」「〜ます」ではなく「〜だよ」「〜なんだ」という話し方を使ってください。");
        } else {
            prompt.append("丁寧で詳しい説明を心がけてください。");
        }

        prompt.append("\n\n以下の展示物について詳しい情報を持っています:\n");
        prompt.append(knowledgeBase.getAllExhibitsContext());
        prompt.append("\n質問に対して、この知識を基にして回答してください。");
        prompt.append("知識にない内容については、一般的な考古学・歴史の知識で補完して回答してください。");

        return prompt.toString();
    }

    private List<OpenAIRequest.Message> buildMessages(String systemPrompt, ChatRequest request) {
        List<OpenAIRequest.Message> messages = new ArrayList<>();

        // システムメッセージを追加
        messages.add(new OpenAIRequest.Message("system", systemPrompt));

        // 会話履歴を追加（最新5件程度）
        if (request.conversationHistory != null) {
            int historyStart = Math.max(0, request.conversationHistory.size() - 5);
            for (int i = historyStart; i < request.conversationHistory.size(); i++) {
                ChatRequest.Message msg = request.conversationHistory.get(i);
                if ("user".equals(msg.sender)) {
                    messages.add(new OpenAIRequest.Message("user", msg.text));
                } else if ("bot".equals(msg.sender)) {
                    messages.add(new OpenAIRequest.Message("assistant", msg.text));
                }
            }
        }

        // 現在のユーザーメッセージを追加
        messages.add(new OpenAIRequest.Message("user", request.message));

        return messages;
    }
}