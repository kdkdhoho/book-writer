package com.example.returndesk.reason;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LlmReasonClassifierTest {

    @Test
    void strangeAnswerBecomesUnknown() {
        LlmClient fake = (systemPrompt, userMessage) -> "REFUND_PLEASE";
        var classifier = new LlmReasonClassifier(fake, "지시문");

        assertEquals(ReturnReason.UNKNOWN, classifier.classify("반품요"));
    }
}
