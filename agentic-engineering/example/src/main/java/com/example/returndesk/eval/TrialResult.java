package com.example.returndesk.eval;

import com.example.returndesk.reason.ReturnReason;

/** outcome은 PASS, FAIL, ERROR 가운데 하나다. 호출이 실패하면 ERROR이고 actual은 null이다. */
public record TrialResult(String id, int trial, ReturnReason expected, String actual, String outcome) {
}
