package com.example.returndesk.eval;
import java.util.*; import java.util.stream.*;
public record EvalReport(int cases, int trials, int errors, double trialPassRate, double allTrialsPassRate) {
    public static EvalReport of(List<TrialResult> results) {
        Map<String, List<TrialResult>> byCase = results.stream().collect(Collectors.groupingBy(TrialResult::id));
        long pass = results.stream().filter(r -> r.outcome().equals("PASS")).count();
        long err = results.stream().filter(r -> r.outcome().equals("ERROR")).count();
        long all = byCase.values().stream().filter(l -> l.stream().allMatch(r -> r.outcome().equals("PASS"))).count();
        return new EvalReport(byCase.size(), results.size(), (int) err, (double) pass / results.size(), (double) all / byCase.size());
    }
}
