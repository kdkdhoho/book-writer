# return-desk

## 이 프로젝트에서만 통하는 사실
- 금액은 원 단위 정수(int)다. 소수를 쓰지 않는다.
- 환불 금액은 RefundPolicy만 계산한다. 모델의 답으로 금액을 정하지 않는다.
- 환불 저장은 RefundService만 한다.

## 일하는 방법
- 환불 규칙은 docs/specs/refund.md가 기준이다.
  스펙에 없는 경우를 만나면 정하지 말고 묻는다.
- 새 테스트는 먼저 실패하는 것을 보인 뒤 구현한다.

## 완료의 조건
- 마지막 수정 뒤에 ./scripts/verify.sh를 실행하고 마지막 줄을 그대로 보고한다.
- 실행하지 못한 것은 "미확인"이라고 적는다.

## 고치지 않는 파일
- evals/ 아래의 cases.jsonl과 labels.jsonl
