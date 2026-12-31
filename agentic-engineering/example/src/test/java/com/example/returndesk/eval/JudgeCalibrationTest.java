package com.example.returndesk.eval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class JudgeCalibrationTest {

    @Test
    void correctsObservedPassRate() {
        List<LabeledVerdict> verdicts = new ArrayList<>();
        add(verdicts, 46, true, true);
        add(verdicts, 4, true, false);
        add(verdicts, 6, false, true);
        add(verdicts, 44, false, false);

        JudgeCalibration calibration = JudgeCalibration.of(verdicts);

        assertEquals(0.92, calibration.tpr(), 1e-9);
        assertEquals(0.88, calibration.tnr(), 1e-9);
        assertEquals(0.90, calibration.accuracy(), 1e-9);
        assertEquals(0.85, calibration.correctedPassRate(0.80), 1e-9);
    }

    private static void add(
            List<LabeledVerdict> verdicts, int count, boolean humanPass, boolean judgePass) {
        for (int i = 0; i < count; i++) {
            verdicts.add(new LabeledVerdict("reply-" + verdicts.size(), humanPass, judgePass));
        }
    }
}
