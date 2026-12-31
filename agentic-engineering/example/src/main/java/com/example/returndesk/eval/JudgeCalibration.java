package com.example.returndesk.eval;

import java.util.List;

public record JudgeCalibration(double tpr, double tnr, double accuracy) {

    public static JudgeCalibration of(List<LabeledVerdict> verdicts) {
        long humanPass = verdicts.stream().filter(LabeledVerdict::humanPass).count();
        long humanFail = verdicts.size() - humanPass;
        long bothPass = verdicts.stream().filter(v -> v.humanPass() && v.judgePass()).count();
        long bothFail = verdicts.stream().filter(v -> !v.humanPass() && !v.judgePass()).count();
        return new JudgeCalibration(
                (double) bothPass / humanPass,
                (double) bothFail / humanFail,
                (double) (bothPass + bothFail) / verdicts.size());
    }

    public double correctedPassRate(double observed) {
        return (observed + tnr - 1) / (tpr + tnr - 1);
    }
}
