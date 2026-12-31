#!/usr/bin/env bash
# 검증 결과를 파이프가 아니라 변수로 받아 판정한다.
set -u
cd "$(dirname "$0")/.." || exit 1
output=$(./gradlew test --console=plain 2>&1)
status=$?
printf '%s\n' "$output" | tail -n 20
echo "commit=$(git rev-parse --short HEAD) changed=$(git status --porcelain | wc -l | tr -d ' ') exit=$status"
exit "$status"
