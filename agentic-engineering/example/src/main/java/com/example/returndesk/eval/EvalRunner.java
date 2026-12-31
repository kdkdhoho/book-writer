package com.example.returndesk.eval;
import com.example.returndesk.reason.*; import java.util.*;
public class EvalRunner {
    public List<TrialResult> run(List<EvalCase> cases, ReasonClassifier classifier, int trials) {
        List<TrialResult> out = new ArrayList<>();
        for (EvalCase c : cases) for (int t = 1; t <= trials; t++) {
            try { ReturnReason a = classifier.classify(c.text());
                out.add(new TrialResult(c.id(), t, c.expected(), a.name(), a == c.expected() ? "PASS" : "FAIL"));
            } catch (RuntimeException e) { out.add(new TrialResult(c.id(), t, c.expected(), null, "ERROR")); }
        }
        return out;
    }
}
