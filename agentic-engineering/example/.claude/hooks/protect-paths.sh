#!/usr/bin/env bash
# PreToolUse(Edit|Write): 사람이 정한 정답을 에이전트가 고치지 못하게 한다.
input=$(cat)
if ! path=$(printf '%s' "$input" | jq -er '.tool_input.file_path'); then
  echo "protect-paths: 입력에서 file_path를 읽지 못했다" >&2
  exit 2
fi
case "$path" in
  */evals/*/cases.jsonl|*/evals/*/labels.jsonl)
    echo "정답 파일은 사람이 고친다: $path" >&2
    exit 2 ;;
esac
exit 0
