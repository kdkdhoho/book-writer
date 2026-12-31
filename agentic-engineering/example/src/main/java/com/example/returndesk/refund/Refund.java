package com.example.returndesk.refund;

import com.example.returndesk.reason.ReturnReason;
import java.time.LocalDate;

public record Refund(String orderId, int amount, ReturnReason reason, LocalDate requestedOn) {
}
