package com.example.returndesk.reason;

public interface LlmClient {

    String complete(String systemPrompt, String userMessage);
}
