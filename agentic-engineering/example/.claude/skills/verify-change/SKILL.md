---
name: verify-change
description: 코드를 고친 뒤 완료를 보고하기 전에 검증하고 증거를 정리할 때 사용한다
---

1. docs/specs/refund.md를 읽고 이번 변경과 관련된 규칙을 고른다.
2. ./scripts/verify.sh를 실행한다.
3. 고른 규칙마다 증거(테스트 이름과 결과)를 한 줄씩 적는다.
4. 확인하지 못한 항목을 "미확인"으로 적는다.
