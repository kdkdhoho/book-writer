package com.example.returndesk.reason;

public class LlmReasonClassifier implements ReasonClassifier {

    private final LlmClient client;
    private final String systemPrompt;

    public LlmReasonClassifier(LlmClient client, String systemPrompt) {
        this.client = client;
        this.systemPrompt = systemPrompt;
    }

    @Override
    public ReturnReason classify(String customerText) {
        String answer = client.complete(systemPrompt, customerText).strip();
        for (ReturnReason r : ReturnReason.values()) {
            if (r.name().equals(answer)) return r;
        }
        return ReturnReason.UNKNOWN;
    }
}
