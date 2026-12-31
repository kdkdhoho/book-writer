package com.example.returndesk.eval; import com.example.returndesk.reason.ReturnReason; public record TrialResult(String id, int trial, ReturnReason expected, String actual, String outcome) {}
