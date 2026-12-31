package com.example.returndesk.eval;
import com.example.returndesk.reason.*; import com.fasterxml.jackson.databind.ObjectMapper; import java.nio.file.*; import java.util.*;
public class EvalMain {
    public static void main(String[] args) throws Exception {
        String which = args.length > 0 ? args[0] : "constant"; int trials = args.length > 1 ? Integer.parseInt(args[1]) : 3;
        ObjectMapper m = new ObjectMapper(); List<EvalCase> cases = new ArrayList<>();
        for (String l : Files.readAllLines(Path.of("evals/reason/cases.jsonl"))) if (!l.isBlank()) cases.add(m.readValue(l, EvalCase.class));
        ReasonClassifier c = switch (which) {
            case "constant" -> text -> ReturnReason.CHANGE_OF_MIND;
            case "llm" -> new LlmReasonClassifier(new ClaudeCliClient("haiku", Files.createTempDirectory("work")), Files.readString(Path.of("src/main/resources/prompts/classify-reason.txt")));
            default -> throw new IllegalArgumentException(which); };
        List<TrialResult> rs = new EvalRunner().run(cases, c, trials);
        Path dir = Path.of("evals/reason/results"); Files.createDirectories(dir);
        StringBuilder sb = new StringBuilder(); for (TrialResult r : rs) sb.append(m.writeValueAsString(r)).append('\n');
        Files.writeString(dir.resolve(which + ".jsonl"), sb.toString());
        System.out.println(EvalReport.of(rs));
    }
}
