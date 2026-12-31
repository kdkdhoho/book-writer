# return-desk

『설명할 수 있는 에이전틱 엔지니어링』의 예제 프로젝트다. 가상 쇼핑몰의 반품 접수 서비스이며, 규칙과 데이터는 모두 책을 위해 만들었다.

책을 끝까지 따라간 상태의 코드가 들어 있다. 4장 시점의 코드는 들어 있지 않으니 책을 따라 직접 만들어 본다.

## 준비

- Java 21
- `scripts/verify.sh`에는 git이, `.claude/hooks/`의 스크립트에는 `jq`가 필요하다.
- Claude Code에서 `.claude/`의 설정과 Hook까지 써 보려면 이 폴더만 따로 복사해 새 git 저장소로 만든 뒤 연다.

## 실행

```bash
./gradlew test                          # 테스트
./scripts/verify.sh                     # 테스트를 돌리고 결과를 한 줄로 남긴다
./gradlew eval --args="constant 3"      # 늘 같은 답을 내는 분류기로 바닥 점수를 잰다
./gradlew eval --args="llm 3"           # 모델로 분류한다
```

`llm`은 Claude Code CLI(`claude`)를 부른다. 설치와 로그인이 되어 있어야 하고 사용량이 든다. 과제 다섯 개를 세 번씩 돌리면 열다섯 번 부른다. 결과는 돌릴 때마다 달라질 수 있다.

eval의 시도별 결과는 `evals/reason/results/`에 남으며 git에는 넣지 않는다.

안내문을 쓰는 `ReplyDrafter`는 인터페이스만 있고 구현은 없다. 안내문을 채점하는 심판은 프롬프트(`judge-reply.txt`)와 보정 계산(`JudgeCalibration`)까지만 들어 있다.
