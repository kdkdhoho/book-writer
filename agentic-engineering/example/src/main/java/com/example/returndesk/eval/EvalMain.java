package com.example.returndesk.eval;

import com.example.returndesk.reason.ClaudeCliClient;
import com.example.returndesk.reason.LlmReasonClassifier;
import com.example.returndesk.reason.ReasonClassifier;
import com.example.returndesk.reason.ReturnReason;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class EvalMain {

    private static final Path CASES = Path.of("evals/reason/cases.jsonl");
    private static final Path RESULTS = Path.of("evals/reason/results");
    private static final Path PROMPT = Path.of("src/main/resources/prompts/classify-reason.txt");

    public static void main(String[] args) throws IOException {
        String name = args.length > 0 ? args[0] : "constant";
        int trials = args.length > 1 ? Integer.parseInt(args[1]) : 3;

        ObjectMapper mapper = new ObjectMapper();
        List<EvalCase> cases = new ArrayList<>();
        for (String line : Files.readAllLines(CASES)) {
            if (!line.isBlank()) {
                cases.add(mapper.readValue(line, EvalCase.class));
            }
        }

        List<TrialResult> results = new EvalRunner().run(cases, classifier(name), trials);

        StringBuilder lines = new StringBuilder();
        for (TrialResult result : results) {
            lines.append(mapper.writeValueAsString(result)).append('\n');
        }
        Files.createDirectories(RESULTS);
        Files.writeString(RESULTS.resolve(name + ".jsonl"), lines.toString());
        System.out.println(EvalReport.of(results));
    }

    private static ReasonClassifier classifier(String name) throws IOException {
        return switch (name) {
            case "constant" -> text -> ReturnReason.CHANGE_OF_MIND;
            case "llm" -> new LlmReasonClassifier(
                    // 폴더 이름도 모델의 컨텍스트에 섞일 수 있어 뜻이 없는 이름을 쓴다.
                    new ClaudeCliClient("haiku", Files.createTempDirectory("work")),
                    Files.readString(PROMPT));
            default -> throw new IllegalArgumentException("모르는 분류기: " + name);
        };
    }
}
