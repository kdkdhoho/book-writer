package com.example.returndesk.eval;

import com.example.returndesk.reason.ReasonClassifier;
import com.example.returndesk.reason.ReturnReason;
import java.util.ArrayList;
import java.util.List;

public class EvalRunner {

    public List<TrialResult> run(List<EvalCase> cases, ReasonClassifier classifier, int trials) {
        List<TrialResult> out = new ArrayList<>();
        for (EvalCase c : cases) {
            for (int t = 1; t <= trials; t++) {
                try {
                    ReturnReason actual = classifier.classify(c.text());
                    String outcome = actual == c.expected() ? "PASS" : "FAIL";
                    out.add(new TrialResult(c.id(), t, c.expected(), actual.name(), outcome));
                } catch (RuntimeException e) {
                    out.add(new TrialResult(c.id(), t, c.expected(), null, "ERROR"));
                }
            }
        }
        return out;
    }
}
