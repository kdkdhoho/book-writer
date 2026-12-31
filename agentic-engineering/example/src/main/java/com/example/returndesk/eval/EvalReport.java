package com.example.returndesk.eval;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public record EvalReport(
        int cases, int trials, int errors, double trialPassRate, double allTrialsPassRate) {

    public static EvalReport of(List<TrialResult> results) {
        Map<String, List<TrialResult>> byCase =
                results.stream().collect(Collectors.groupingBy(TrialResult::id));
        long passed = count(results, "PASS");
        long errors = count(results, "ERROR");
        long allPassed = byCase.values().stream()
                .filter(trials -> count(trials, "PASS") == trials.size())
                .count();
        return new EvalReport(
                byCase.size(),
                results.size(),
                (int) errors,
                (double) passed / results.size(),
                (double) allPassed / byCase.size());
    }

    private static long count(List<TrialResult> results, String outcome) {
        return results.stream().filter(r -> r.outcome().equals(outcome)).count();
    }
}
