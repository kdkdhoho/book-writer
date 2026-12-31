package com.example.returndesk.reason;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class ClaudeCliClient implements LlmClient {
    private final String model;
    private final Path workDir;

    public ClaudeCliClient(String model, Path workDir) {
        this.model = model;
        this.workDir = workDir;
    }

    @Override
    public String complete(String systemPrompt, String userMessage) {
        try {
            // 한글 지시문을 명령 인자로 넘기면 로캘에 따라 깨진다. UTF-8 파일로 넘긴다.
            Path promptFile = workDir.resolve("system-prompt.txt");
            Files.writeString(promptFile, systemPrompt);
            Process process = new ProcessBuilder("claude", "-p",
                    "--append-system-prompt-file", promptFile.toString(),
                    "--output-format", "text",
                    "--permission-mode", "dontAsk",
                    "--max-turns", "1",
                    "--model", model)
                    .directory(workDir.toFile())
                    .redirectError(ProcessBuilder.Redirect.DISCARD)
                    .start();
            try (var stdin = process.getOutputStream()) {
                stdin.write(userMessage.getBytes(StandardCharsets.UTF_8));
            }
            String answer = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            int exitCode = process.waitFor();
            if (exitCode != 0) {
                throw new IllegalStateException("claude 종료 코드 " + exitCode);
            }
            return answer;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
    }
}
