#!/usr/bin/env bash
# Stop: 멈추기 전에 검증을 직접 실행한다.
input=$(cat)
if [ "$(printf '%s' "$input" | jq -r '.stop_hook_active')" = "true" ]; then
  exit 0
fi
if ! result=$("$CLAUDE_PROJECT_DIR/scripts/verify.sh"); then
  printf '%s\n' "$result" >&2
  exit 2
fi
exit 0
