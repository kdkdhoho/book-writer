package com.example.returndesk.workflow;

import com.example.returndesk.reason.ReturnReason;
import com.example.returndesk.refund.RefundQuote;

public record ReturnDraft(ReturnReason reason, RefundQuote quote, String reply) {
}
