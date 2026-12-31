package com.example.returndesk.eval;

import com.example.returndesk.reason.ReturnReason;

public record EvalCase(String id, String text, ReturnReason expected) {
}
