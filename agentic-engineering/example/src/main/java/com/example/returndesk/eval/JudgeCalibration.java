package com.example.returndesk.eval;
import java.util.List;
public record JudgeCalibration(double tpr, double tnr, double accuracy) {
    public static JudgeCalibration of(List<LabeledVerdict> v) {
        long hp = v.stream().filter(LabeledVerdict::humanPass).count(), hf = v.size() - hp;
        long tp = v.stream().filter(x -> x.humanPass() && x.judgePass()).count();
        long tn = v.stream().filter(x -> !x.humanPass() && !x.judgePass()).count();
        return new JudgeCalibration((double) tp / hp, (double) tn / hf, (double) (tp + tn) / v.size());
    }
    public double correctedPassRate(double observed) { return (observed + tnr - 1) / (tpr + tnr - 1); }
}
