# Agentic Engineering 레퍼런스

- 합성일: 2026-12-31. 근거: `research/web.md`, `research/papers.md`, `research/community.md`, `reader/profile.md`
- 책의 방향: 독자는 규칙 문서, Skill, Hook을 AI로 만들어 써 봤지만 원리를 모른다. 기초부터 설명한다. **평가와 검증이 가장 비중 있는 축**이다.
- 중심 질문: **"AI와 만든 결과를 나는 설명할 수 있는가?"** 결과가 맞는지 확인하는 검증과, 만든 사람이 이해했는지 확인하는 일을 구분한다.

## 0. 먼저 읽을 것

### 0-A. 출처 기호와 확인 수준

| 기호 | 출처 유형 | 원자료 |
|---|---|---|
| W숫자 | 웹(공식 문서, 기업·개인 블로그) | web.md의 "자료 숫자" |
| P숫자 | 논문. P11, P12는 심사 없는 기관 보고 | papers.md의 "논문/자료 숫자" |
| C, HN 번호 | 커뮤니티 의견. HN 링크는 `https://news.ycombinator.com/item?id=번호` | community.md |
| A숫자 | 독자 자료 | reader/profile.md |

web.md에서 그대로 옮긴 절 안의 "자료 N"은 W N과 같다. papers.md의 "논문 N"과 번호가 겹치니 섞지 않는다.

| 확인 수준 | 뜻 | 본문에서 |
|---|---|---|
| [원문] | 원문을 열어 해당 수치나 문장을 확인. 논문은 정독이 아니라 핵심 수치 대조다. 커뮤니티의 [원문]은 "그 사람이 그렇게 말했다"는 뜻일 뿐이다 | 사용 가능. 커뮤니티는 작성자와 날짜를 적고 의견임을 밝힌다 |
| [원문·2차] | 연 글은 확인했으나 다른 자료를 옮긴 것 | 1차 출처를 확인한 뒤 쓴다. 쓰더라도 전언임을 밝힌다 |
| [요약만] | 검색 요약만 봄 | 수치와 문구를 쓰지 않는다. 따옴표 인용 금지 |
| [미확인] | 논문 원문을 열지 못함(P4, P23, P27, P42, P43) | **수치 본문 사용 금지** |
| [인용 불가] | 커뮤니티 자료를 열지 못함 | 인용도 사실 서술도 하지 않는다 |

따옴표가 붙은 영어·한국어 인용만 원문 그대로다. 나머지 한국어 설명은 의역이므로 누군가의 말처럼 따옴표로 묶지 않는다. "합성자 해석", "조사자 해석"은 출처의 주장이 아니다.

### 0-B. 본문 사용 금지 목록

| 자료 | 금지 대상 | 이유와 조건 |
|---|---|---|
| P4 패치 판정 | 77.3 / 80.4%, 17.2 / 22.1%, 93.3% | 원문 미확인 |
| P23 현장 실험 3건 | 4,867명, 26.08%, 표준오차 10.3% | 원문 미확인 |
| P27 명세와 결함 | 119개, 88,052개, -0.6%p, p=0.133, 97.5% | 원문 미확인. -0.6%p는 2차 요약 |
| P42 비판적 사고 | 319명, 936건 | 원문 미확인. 936건은 2차 |
| P43 고교 수학 | 17% | 원문 미확인. 2025년 8월 정정문의 내용도 모른다 |
| W4 중 Böckeler, W28 우아한형제들, W29 GeekNews 두 건 | 모든 수치와 문구 | [요약만] |
| Osmani의 정의, Karpathy의 2026-02-04 X 게시물 본문 | 따옴표 인용 | [요약만] |
| GitHub Issues, GeekNews, velog, brunch, Lobsters, Greptile 블로그 | 전부 | [인용 불가]. 자세한 목록은 7절 |
| P5의 MBPP 수치 | 87.9%를 비롯한 MBPP 열 | 원문은 확인했지만 재현 연구가 검증 코드 결함을 찾았다 |
| P13의 LiveCodeBench 수치 | 92% → 1% | 후속 논문이 측정 누락을 알렸다. 피하는 편이 안전하다 |
| W30의 구조화된 검토 재현율 | 62% 대 50% | 재시험에서 우위가 다시 나오지 않았다. 효과의 근거로 쓰지 않는다 |

### 0-C. 꼭 지킬 정정과 결론

1. **AI와 학습 연구(P41)의 점수 하락은 15.4%다.** v1(2026년 1월)과 Anthropic 소개 글은 17%, 50% 대 67%로 적었다. 저자들이 v3(2026-11-23)에서 수치 오류를 정정했다. 27점 만점에 평균 4.15점 차이이며 4.15/27을 직접 계산해도 15.4%다. community.md에 남아 있는 "약 17%p(약 50% 대 67%)"와 HN 댓글의 "17% 낮다"는 정정 전 값이므로 쓰지 않는다.
2. **이름이 비슷한 17%가 둘 더 있다.** Claude Code auto mode가 선을 넘은 행동을 놓치는 비율 17%(W15)는 다른 수치이고 그대로 쓴다. P43의 17%는 고등학교 수학이며 사용 금지다.
3. **검증 Hook이 거짓 완료 보고를 줄이는지는 현재 알 수 없다.** "훅을 걸면 해결된다"고도 "훅은 효과가 없다"고도 쓰지 않는다(4절 논쟁 C).
4. "Karpathy가 agentic engineering을 만들었다"고 쓰지 않는다. 2025년 용례가 이미 있다.
5. 독자가 AI 코드 때문에 장애나 사고를 겪었다고 쓰지 않는다. 독자의 연차와 회사도 쓰지 않는다.

## 1. 개념과 정의

### 1.1 용어 정리 (web.md에서 옮김)

#### 연표

| 날짜 | 사건 | 확인 |
|---|---|---|
| 2025-02-02 | Andrej Karpathy가 X에서 "vibe coding"이라는 말을 씀(게시물 ID로 시각 해독) | [원문] Willison의 인용을 통해 |
| 2025-06-15 | Peter Steinberger가 "Vibe Meter 2.0" 글에서 "Agentic engineering, as I prefer to say"라고 씀. **이번 조사에서 확인한 가장 이른 용례이며, 최초라는 증명은 아니다** | [원문] 블로그 소스 저장소 |
| 2025-09-29 | Anthropic이 context engineering을 정의 | [원문] |
| 2025-10-07 | Simon Willison이 "vibe engineering"을 제안. 2026-02-23에 "Agentic Engineering"이 우세해졌다고 덧붙임 | [원문] |
| 2025-10-14 | Steinberger, "Just Talk To It - the no-bs Way of Agentic Engineering" | [원문] |
| 2025-11-26 | Anthropic, 장시간 실행 에이전트용 하네스 글 | [원문] |
| 2026-02-04 | Karpathy가 X에서 "agentic engineering"을 언급하며 용어가 널리 퍼짐. 같은 날 Addy Osmani의 글 | 게시물 존재·시각은 ID 해독, 게시물 본문은 [요약만]. 본인의 정의는 자료 36에서 [원문] 확인 |
| 2026-02-05 | Mitchell Hashimoto가 자기 방식을 "harness engineering"이라 부름. 업계 공통 용어가 있는지 모르겠다고 덧붙임 | [원문]. 날짜는 Willison 링크글 기준 |
| 2026-02-11 | OpenAI "Harness engineering" / Z.ai GLM-5 "From Vibe Coding to Agentic Engineering" | OpenAI [원문], GLM-5는 Willison 인용 |
| 2026-03-15 | Willison의 가이드 "What is agentic engineering?" | [원문] |
| 2026-04-30 | Karpathy, Sequoia Ascent 대담 정리: vibe coding은 바닥을, agentic engineering은 천장을 올린다 | [원문] 자료 36 |
| 2026-05-06 | Willison, 두 개념의 경계가 흐려진다고 고백 | [원문] |

**주의**: "Karpathy가 agentic engineering을 만들었다"고 쓰면 안 된다. 2025년 용례가 이미 있다. 2차 자료 일부가 Karpathy 게시일을 2월 8일로 적지만, 게시물 ID(2019137879310836075)를 해독하면 2026-02-04 19:55 UTC다.

#### 정의가 갈리는 지점

| 누구 | 정의의 무게중심 | 확인 |
|---|---|---|
| Willison | 코딩 에이전트의 도움으로 소프트웨어를 개발하는 실천(넓은 정의). 핵심 조건은 코드 실행 능력 | [원문] |
| Karpathy | 전문 소프트웨어의 품질 기준을 지키면서 더 빨리 가는 공학 분야. 실수할 수 있는 에이전트들을 조율하며, 책임은 예전과 똑같이 사람에게 있다 | [원문] 자료 36 |
| Osmani | 구현은 AI가 하되 아키텍처·품질·정확성은 사람이 책임진다. vibe coding과의 가장 큰 차이는 테스트 | [요약만] |
| Steinberger | 정의보다 실천. vibe coding보다 더 또렷한 사고가 필요하다는 점을 강조 | [원문] |

공통분모(조사자 정리): **에이전트가 실행하고, 사람이 목표·제약·검증을 설계하며 결과에 책임진다.** 갈리는 곳은 "사람이 모든 코드를 읽어야 하는가"다. Willison은 읽지 않게 된 자신을 불편해하고(자료 2), OpenAI 팀은 사람의 PR 리뷰를 의무로 두지 않는다(자료 4).

#### 네 용어의 관계 (조사자 정리)

| 용어 | 답하는 질문 | 근거 자료 |
|---|---|---|
| vibe coding | 코드를 보지 않고 어디까지 만들 수 있나 | 자료 1, 2 |
| context engineering | 모델이 지금 무엇을 보게 할까 | 자료 5 |
| harness engineering | 모델 바깥에 어떤 도구·제약·피드백을 둘까 | 자료 4, 6, 7, 23 |
| agentic engineering | 위를 모두 써서 믿을 수 있는 소프트웨어를 어떻게 만들고 책임질까 | 자료 1, 2, 3, 36 |

vibe coding만 나머지와 축이 다르다. 다른 셋은 포함 관계(agentic ⊃ harness ⊃ context)로 설명하면 쉽지만, 이는 업계 합의가 아니라 이 책에서 쓸 정리로 밝히는 편이 안전하다.

보충

- 학계에도 합의된 정의는 없다(papers.md). GLM-5 보고서(arXiv 2602.15763, 프리프린트)는 바이브 코딩은 사람이 AI에게 코드를 쓰게 하는 것, 에이전틱 엔지니어링은 에이전트가 스스로 코드를 쓰는 것으로 나눈다. "Agentic Agile-V"(arXiv 2605.20456, 프리프린트)는 에이전트를 루프에 둔 검증된 엔지니어링이라고 본다. 바이브 코딩 문헌 리뷰(arXiv 2607.21652, Journal of Systems & Software 채택이라고 PDF에 기재)는 바이브 코딩조차 정해진 뜻이 없다고 한다. [원문]
- W1, Willison: "I use the term **agentic engineering** to describe the practice of developing software with the assistance of coding agents." / "Agents run tools in a loop to achieve a goal" / "Code execution is the defining capability that makes agentic engineering possible." [원문]
- W3, Steinberger: "Agentic engineering, as I prefer to say, requires even more clear thinking." [원문] 복잡한 장치보다 에이전트와 직접 대화하는 단순한 방식을 권한다.
- W36, Karpathy: "You are still responsible for your software, just as before." / "I call it agentic engineering because it is an engineering discipline." (녹취 부분) / "You can outsource your thinking, but you can't outsource your understanding." (요약 부분) [원문] **주의:** 요약과 정리된 녹취는 LLM이 만들었고 Karpathy가 읽고 큰 오류가 없다고 밝힌 글이다.
- 이 용어가 새 분야인지에 관한 다툼은 4절 논쟁 A.

### 1.2 기초 개념 (web.md 0절을 그대로 옮김)

> 규칙 문서, Skill, Hook을 AI로 만들어 써 봤지만 원리는 모르는 독자를 위한 절이다. 별도 표시가 없으면 모두 2026-12-31에 공식 문서를 열어 확인했다. 문서 경로는 `https://code.claude.com/docs/en/` 아래이고, 대부분 `/docs/ko/`에 한국어판이 있다. API 문서는 `https://platform.claude.com/docs/en/`(한국어 `/docs/ko/`) 아래다.

#### 0.1 한 문장 요약

**모델은 글을 읽고 다음 글을 쓸 뿐이고, 실제로 파일을 고치고 명령을 실행하는 것은 모델을 둘러싼 프로그램(하네스)이다.** 그래서 장치도 둘로 나뉜다. 모델이 읽는 글을 바꾸는 장치는 확률을 높이고, 하네스의 동작을 바꾸는 장치는 강제한다. (조사자 요약. 근거는 아래 각 항목)

#### 0.2 LLM, 토큰, 비결정성

- **LLM**은 앞의 글을 보고 다음에 올 글을 예측하도록 학습된 모델이다. 이렇게 사전학습한 모델을 미세조정과 RLHF로 다듬어 지시를 따르게 만든다. (API 문서 `about-claude/glossary`)
- **토큰**은 모델이 글을 다루는 최소 단위로, 단어·단어 조각·글자·바이트일 수 있다. 토큰 하나가 몇 글자인지는 모델과 언어에 따라 다르다. Claude 4.7 이후 모델은 새 토크나이저를 써서 같은 글이 이전 모델보다 약 30% 더 많은 토큰이 된다. 정확한 수는 token counting API로 센다. (`about-claude/glossary`, `build-with-claude/token-counting`)
- **한국어는 토큰이 더 든다**고 흔히 설명한다. 카카오페이 글(자료 32)도 그렇게 적지만 스스로 정확한 수치가 아닌 참고용 예시라고 밝힌다. "몇 배"라고 쓰려면 직접 세어야 한다.
- **비결정성**: temperature를 0으로 해도 결과가 완전히 같지는 않다. 같은 입력에 다른 답이 나올 수 있으므로 한 번 성공한 것이 다음 성공을 보장하지 않는다. eval을 여러 번 돌리는 이유가 여기 있다(자료 11). (`about-claude/glossary`)
- **모델은 기억하지 않는다**: LLM은 상태가 없다. 대화가 이어지는 것처럼 보이는 까닭은 프로그램이 매번 지금까지의 대화를 통째로 다시 보내기 때문이다. 백엔드 개발자에게는 '세션 없는 HTTP 서버와 상태를 들고 있는 클라이언트'에 빗대면 쉽다(비유는 조사자). (자료 33)

#### 0.3 컨텍스트 창

- **컨텍스트 창**은 모델이 답을 만들 때 참조하는 모든 글이다. 시스템 프롬프트, 대화, 도구 정의, 도구 실행 결과, 생각(thinking), 지금 쓰는 답까지 들어간다. 학습 데이터와 달리 "작업 기억"에 가깝다. 현재 Claude 모델 대부분은 1M 토큰이다. (`build-with-claude/context-windows`)
- **크다고 좋은 것이 아니다.** 토큰이 늘수록 정확도와 회상이 떨어지며, 이를 context rot이라 부른다.
  > "more context isn't automatically better"
- **비용이 쌓이는 구조**: 매 호출에 이전 내용이 다시 들어간다. 카카오페이 글(자료 31)의 계산에서는 파일 20개를 하나씩 읽으면 누적 입력이 830K 토큰, 한 번에 넣으면 70K 토큰이다(기본 입력 10K, 파일당 3K 가정, 프롬프트 캐싱 제외). 실측이 아니라 구조를 보이는 계산이다.
- **압축(compaction)**: 창이 차면 Claude Code가 대화를 요약해 바꿔 넣는다. 대화 초반의 자세한 지시는 사라질 수 있다. (`how-claude-code-works`)

압축 뒤에 무엇이 남나 (`context-window`)

| 항목 | 압축 뒤 |
|---|---|
| 시스템 프롬프트 | 그대로 적용 |
| 프로젝트 루트의 CLAUDE.md, `paths` 없는 rules, 자동 메모리 | 디스크에서 다시 읽음 |
| `paths` 있는 rules, 하위 폴더의 CLAUDE.md | 사라졌다가 해당 파일을 다룰 때 다시 읽음 |
| 호출했던 Skill 본문 | 토큰 한도 안에서 다시 넣음. 오래된 것부터 빠지고, 긴 것은 앞부분만 남음 |
| 훅이 넣은 내용, 대화로만 한 지시 | 요약에 섞임 |

집필 메모: "아까 말했는데 왜 잊었지?"의 답이 이 표다. 계속 지켜야 할 규칙은 대화가 아니라 파일에 둔다.

#### 0.4 도구 호출과 에이전트 루프

- **도구 호출은 계약이다.** 개발자는 도구의 이름과 입력 스키마를 알려 주고, 모델은 언제 무엇을 부를지 정한다. 모델은 직접 실행하지 않고 구조화된 요청만 낸다. (API 문서 `agents-and-tools/tool-use/how-tool-use-works`)
  > "The model never runs anything on its own."
  > "모델은 스스로 아무것도 실행하지 않습니다." (한국어판)
- **루프**: ① 도구 목록과 메시지를 보낸다 → ② 모델이 `stop_reason: "tool_use"`와 `tool_use` 블록으로 답한다 → ③ 우리 코드가 실행하고 `tool_result`를 만든다 → ④ 지금까지의 대화에 결과를 붙여 다시 보낸다 → ⑤ `stop_reason`이 `tool_use`인 동안 반복한다. (같은 문서)
- **Claude Code의 루프**는 맥락 수집 → 행동 → 결과 검증의 세 단계가 섞여 돈다. 사람은 언제든 끼어들 수 있다. (`how-claude-code-works`)
- **하네스의 공식 정의**: Claude Code는 모델 둘레에서 도구를 제공하고 모델이 볼 컨텍스트를 관리하는 층이다.
  > "This surrounding layer is what the term agentic harness refers to."
  > "도구가 없으면 Claude는 텍스트로만 응답할 수 있습니다." (한국어판)

```python
# 원리를 보이는 의사 코드 (조사자 작성, 실행용 아님)
messages = [user_message]
while True:
    response = call_model(tools, messages)      # 매번 전체 대화를 보낸다
    messages.append(response)
    if response.stop_reason != "tool_use":
        break                                   # 끝났다고 '모델이' 판단한 지점
    results = [run_tool(call) for call in response.tool_calls]  # 실행은 우리 코드
    messages.append(results)                    # 결과도 컨텍스트를 차지한다
```

집필 메모: 권한 검사와 훅은 `run_tool` 앞뒤와 `break` 직전에 끼어든다고 보여 주면 PreToolUse, PostToolUse, Stop이 한 그림에 들어온다.

#### 0.5 권한, 훅, 샌드박스: 강제하는 세 층

| 층 | 누가 막나 | 무엇을 보고 막나 | 한계 |
|---|---|---|---|
| 권한 규칙·모드 | Claude Code | 도구 이름과 인자. deny → ask → allow | 명령의 글자를 보고 맞추므로 `Bash(git push *)`는 `git -C . push`를 못 잡는다 |
| PreToolUse 훅 | Claude Code가 부른 내 스크립트 | 입력 JSON 전체를 내 코드로 검사 | `exit 1`이나 시간 초과로는 막히지 않는다. `exit 2`나 deny JSON을 쓴다 |
| Bash 샌드박스 | 운영체제 | 실행 중인 명령의 파일 쓰기와 네트워크 | 기본은 꺼짐. Read·Edit 같은 내장 도구, 훅, 로컬 MCP 서버에는 적용되지 않는다 |

- 권한 규칙은 모델이 아니라 Claude Code가 적용한다. 프롬프트나 CLAUDE.md로 바꿀 수 없다. (`permissions`)
  > "권한 규칙은 모델이 아닌 Claude Code에 의해 적용됩니다."
- 훅이 allow를 돌려줘도 deny·ask 규칙은 그대로 적용된다. 훅으로 거부 규칙을 뚫을 수 없다. (`permissions`)
- 셸 명령은 권한 검사를 먼저, 샌드박스를 나중에 거친다. 샌드박스가 막은 명령을 Claude가 샌드박스 밖에서 다시 실행하겠다고 할 수 있고, auto 모드에서는 묻지 않고 승인될 수 있다. (`sandboxing`)
- **과장 금지**: 공식 문서는 Bash 샌드박스가 보안 경계가 아니라고 경고하며, 접근 범위를 확실히 제한하려면 컨테이너나 가상 머신을 권한다.
  > "Bash 샌드박싱은 보안 경계가 아닙니다."
- 체크포인트(되돌리기)는 파일 변경만 다룬다. DB, API, 배포처럼 원격에 미친 영향은 되돌리지 못한다. (`how-claude-code-works`)

#### 0.6 각 장치는 언제 컨텍스트에 들어가고, 무엇이 강제되나

| 장치 | 언제 들어가나 | 무엇이 들어가나 | 강제되는가 | 출처 |
|---|---|---|---|---|
| CLAUDE.md | 세션 시작. 하위 폴더 것은 그 폴더의 파일을 다룰 때 | 전문. **시스템 프롬프트가 아니라 그 뒤의 사용자 메시지로** 들어감 | 아니다. 모델이 읽고 따르려 할 뿐 | `memory` |
| `.claude/rules/*.md` | `paths`가 없으면 세션 시작, 있으면 맞는 파일을 다룰 때 | 전문 | 아니다 | `memory` |
| Skill | 이름·설명은 세션 시작, 본문은 호출될 때. `disable-model-invocation: true`면 직접 부를 때까지 아무것도 안 들어감 | 설명 → 본문 순 | 본문은 아니다. `disallowed-tools`는 켜진 동안 강제. **`allowed-tools`는 제한이 아니라 사전 승인** | `skills`, `features-overview` |
| 서브에이전트 | 일을 맡길 때 **별도의 새 창**에 | 자기 프롬프트, 맡긴 말, CLAUDE.md, git 상태, 지정한 Skill 전문. 본 대화는 모름. 본 대화에는 결과 요약만 돌아옴 | 프롬프트는 아니다. `tools`·`disallowedTools`로 뺀 도구는 쓸 수 없음 | `sub-agents` |
| MCP | 세션 시작에 도구 이름과 서버 안내, 스키마는 필요할 때 | 도구 정의, 호출 결과 | 연결일 뿐이다. 호출 여부는 권한과 훅이 정함 | `features-overview`, `mcp` |
| Hook | 이벤트가 일어날 때 컨텍스트 밖에서 실행 | 기본은 없음. 아래 경우만 들어감 | **실행은 강제된다.** 막을 수 있는지는 이벤트마다 다름 | `hooks` |
| 권한 규칙 | 들어가지 않음 | 없음 | **강제된다** | `permissions` |

- 훅의 결과가 모델에게 보이는 경우: `UserPromptSubmit`·`SessionStart` 등의 표준 출력, `additionalContext`, `exit 2`로 끝난 `PreToolUse`·`PostToolUse`·`Stop`의 표준 오류. `exit 0`의 표준 오류는 모델이 보지 못한다. (`hooks`)
- `exit 2`로 막을 수 있는 대표 이벤트는 `PreToolUse`, `UserPromptSubmit`, `Stop`, `SubagentStop`, `PreCompact`다. `PostToolUse`, `SessionStart`, `SessionEnd`는 막지 못한다. (`hooks`)
- `prompt`·`agent` 종류의 훅은 실행은 강제되지만 판정은 모델이 한다. '강제'와 '결정론적 판정'은 다른 말이다(조사자 해석).
- 독자가 자주 겪을 증상
  - Skill이 안 불린다 → 언제 쓰는지를 본문에만 적었을 가능성이 크다. 고를 때 모델이 보는 것은 설명이다(자료 25가 같은 문제를 다룬다).
  - 규칙을 적었는데 안 지킨다 → `/context all`로 실제로 들어갔는지 확인하고, 더 구체적으로 쓰고, 예외가 없어야 하면 훅이나 deny로 옮긴다.
  - `@파일` 가져오기로 나눴는데 가벼워지지 않는다 → 가져온 파일도 함께 로드된다. 정리에는 좋지만 토큰은 줄지 않는다.

어디에 둘까 (조사자 정리. 근거: `features-overview`, `memory`, `best-practices`)

| 이런 내용이면 | 둘 곳 |
|---|---|
| 모든 세션에서 알아야 할 사실 | CLAUDE.md(200줄 미만) |
| 특정 파일에서만 필요한 규칙 | `paths`를 붙인 rules |
| 가끔 쓰는 절차나 참고 자료 | Skill |
| 많이 읽고 결론만 필요한 일, 독립된 검토 | 서브에이전트 |
| 외부 시스템 연결 | MCP |
| 예외 없이 매번 실행하거나 막아야 하는 것 | Hook, deny 규칙 |

#### 0.7 AGENTS.md와 CLAUDE.md의 관계

AGENTS.md는 여러 코딩 에이전트가 함께 쓰는 공개 형식이고(https://agents.md), CLAUDE.md는 Claude Code의 형식이다. Claude Code는 v2.1.277부터 AGENTS.md를 직접 읽는다. (`memory`의 AGENTS.md 절)

| 저장소에 있는 것 | 기본으로 읽는 것 |
|---|---|
| AGENTS.md만 있음 | AGENTS.md |
| AGENTS.md와 CLAUDE.md(또는 CLAUDE.local.md)가 모두 있음 | **CLAUDE.md 쪽만** |
| CLAUDE.md 안에 `@AGENTS.md`가 있음 | 둘 다(가져오기로 포함) |

- **함정 1**: 개인 메모용으로 `CLAUDE.local.md`를 만들면 그 사람에게만 AGENTS.md가 읽히지 않게 된다.
- **함정 2**: CLAUDE.md에 "AGENTS.md를 읽어라"라고 말로 적으면, Claude가 열어 보기로 할 때만 읽힌다. `@AGENTS.md`로 적어야 확실히 들어간다.
- `~/.claude/CLAUDE.md`와 `.claude/rules/`는 이 판정에 들어가지 않으며 AGENTS.md와 함께 읽힌다.
- 둘 다 읽게 하려면 `/config`의 **Project instructions**를 `claude-md-and-agents-md`로 바꾼다. 프로젝트 설정 파일에 적은 값은 무시된다.
- 여러 도구를 함께 쓸 때 권할 구성: 공통 내용은 AGENTS.md에 두고, CLAUDE.md 첫 줄에 `@AGENTS.md`를 쓴 뒤 Claude 전용 내용만 덧붙인다. 확인은 `/context all`로 한다.
- 내용은 짧게: OpenAI 팀도 큰 AGENTS.md 하나로 시작했다가 실패하고, 약 100줄짜리 목차로 바꿔 자세한 내용은 `docs/`에 두었다(자료 4).
- **어느 쪽이든 읽히는 글일 뿐 강제가 아니다.**

### 1.3 LLM은 왜 그렇게 동작하나 (논문 보충)

- **다음 조각을 하나씩 만든다.** P44(2017) [원문]: 트랜스포머를 제안했다. 어텐션은 입력의 각 부분이 다른 부분을 얼마나 참고할지 가중치를 정하는 장치다. 출력은 한 번에 하나씩 만들고, 방금 만든 것을 다음 입력에 넣는다.
  > "At each step the model is auto-regressive, consuming the previously generated symbols as additional input when generating the next." (3절, 참고문헌 번호는 뺌)
  - 틀린 말을 한번 뱉으면 그것도 다음 입력이 된다. 긴 세션 문제로 잇는 고리다. 주의: 이 논문의 과제는 기계 번역이다. 지금의 대화형 모델은 여기에 대규모 사전 학습과 후속 훈련을 더한 것이다.
- **글로 가르친다.** P45(GPT-3, 2020) [원문]: 1,750억 개 파라미터 모델에 예시 몇 개를 글로 보여 주는 것만으로 새 과제를 시켰다. 가중치는 바꾸지 않았다. 컨텍스트 창은 2,048토큰이었고 예시는 보통 10~100개였다.
  > "For all tasks, GPT-3 is applied without any gradient updates or fine-tuning, with tasks and few-shot demonstrations specified purely via text interaction with the model." (초록)
  - CLAUDE.md도 모델을 다시 훈련시키는 것이 아니라 매번 읽히는 글이다. 이 연결은 책의 해석이다.
- **환각의 원인.** P46(서베이) [원문: 초록과 3절]: 데이터(학습 자료의 오류, 학습 시점 이후나 접근할 수 없던 자료), 훈련(사전 학습과 후속 훈련의 부족함), 추론(표본 추출의 무작위성, 앞서 만든 글에 치우쳐 지시와 맥락을 놓침)으로 나눈다. 모르는 영역은 문서와 코드를 읽혀서, 맥락 이탈은 컨텍스트를 짧게 해서, 남는 오류는 실행으로 잡는다는 처방 연결은 책의 해석이다.
- **채점 방식이 찍기를 부른다.** P47(OpenAI, Georgia Tech, 2025년 9월, 프리프린트) [원문: 초록과 1절]: 학습 자료에 오류가 없어도 일부 오류는 생긴다. 맞으면 1점, "모른다"와 오답이 똑같이 0점이면 찍는 편이 유리하다.
  > "language models hallucinate because the training and evaluation procedures reward guessing over acknowledging uncertainty" (초록)
  - **쓰면 안 되는 해석:** "다음 단어를 맞히는 기계라서 거짓말한다." 저자들은 다음 단어 예측 방식 자체를 근본 원인으로 보지 않는다. 이론 논문이고 대상은 주로 도구 없는 모델의 일반적 경향이다.
  - "모르면 모른다고 보고하라"를 정당한 결과로 인정하자는 처방은 P13의 포기 선택지와 짝이 된다(책의 해석).

### 1.4 컨텍스트: 들어가는 양과 제대로 쓰는 양

- W5(Anthropic, 2025-09-29) [원문]: 컨텍스트는 유한한 자원이다. 장기 작업에는 압축, 구조화된 메모, 서브에이전트를 쓴다.
  > "good context engineering means finding the smallest possible set of high-signal tokens that maximize the likelihood of some desired outcome"
  > "we view context engineering as the natural progression of prompt engineering"
  - **시점 주의:** 2026-12-31에 확인한 Claude Code 모범 사례(W9)는 1M 토큰 창과 자동 압축이 보편화되어 '컨텍스트 창이 가장 큰 제약'이라는 조언이 낡았다고 적는다. 깔끔히 유지할 이유는 남지만 근거는 바뀌었다.
- P31 Lost in the Middle(TACL 2024) [원문]: 필요한 문서가 맨 앞이나 맨 뒤에 있을 때 잘 찾고 가운데 있을 때 떨어지는 U자형(문서 10·20·30개 조건). GPT-3.5-Turbo는 위치에 따라 20% 넘게 떨어질 수 있었고 최악의 경우 문서를 아예 안 줬을 때(56.1%)보다 못했다. **2023년 모델이다. 최신 모델에도 같은 모양이라고 단정하지 않는다.**
- P32 NoLiMa(ICML 2025) [원문, v3]: 질문과 정답에 겹치는 단어가 없게 하자 3만 2천 토큰에서 13종 중 11종이 짧은 입력 성능의 절반 이하로 떨어졌다. GPT-4o는 기준 99.3%에서 69.7%. 부록 표의 GPT-4.1은 3만 2천 토큰에서 79.8%, 12만 8천 토큰에서 64.7%.
- P35 SWE-agent [원문]: 파일을 30줄씩만 보여 주면 3.7%p, 전체를 한꺼번에 보여 주면 5.3%p 하락했다. 너무 적게도, 너무 많이도 보여 주지 않는다.

### 1.5 에이전트의 구조

- P34 ReAct(ICLR 2023) [원문]: 생각과 도구 호출을 번갈아 하고 관찰 결과를 다음 생각에 반영한다. 모방·강화학습 기준선보다 성공률이 ALFWorld 34%p, WebShop 10%p 높았다(예시 1~2개). 오류 분석에서 환각으로 인한 거짓 양성은 ReAct 6%, 생각만 하는 방식 14%.
- W33 Willison(2026년 3월 무렵) [원문]: 코딩 에이전트는 LLM에 시스템 프롬프트와 도구를 붙여 반복문으로 돌리는 하네스다. 단순한 반복문은 수십 줄이면 만든다. 토큰, 상태 없음, 캐싱, 도구 호출, 추론 순서가 기초 장의 뼈대로 쓸 만하다.
  > "LLMs are stateless: every time they execute a prompt they start from the same blank slate."
  > "A coding agent is a piece of software that acts as a harness for an LLM"
- W32 카카오페이(마쉬, 2026-09-01) [원문]: LLM은 머리, 에이전트는 몸이다. 루프를 멈추는 기준 가운데 모델의 완료 선언이나 횟수·예산 상한보다 외부 검증이 가장 믿을 만하다. 개념 정리 글이므로 공식 문서와 대조해 쓴다.
  > "모델 자체는 매번 백지 상태에서 시작합니다."
- W8 Building effective agents(2024-12-19, **구버전 정보일 수 있음**) [원문]: 정해진 코드 경로를 따르면 워크플로, 모델이 과정을 스스로 정하면 에이전트다.
  > "Workflows are systems where LLMs and tools are orchestrated through predefined code paths."
  > "we recommend finding the simplest solution possible, and only increasing complexity when needed"
- P36 CoALA(TMLR 2024) [원문]: 메모리를 작업 기억과 장기 기억으로, 장기 기억을 일화·의미·절차로 나눈 개념 틀이다. 실험 논문이 아니다. 작업 기억=대화 컨텍스트, 의미 기억=CLAUDE.md, 절차 기억=Skill, 일화 기억=작업 로그라는 대응은 책의 해석이다.
- P37 MemGPT(2023, 프리프린트) [원문]: 컨텍스트 창을 RAM, 외부 저장소를 디스크로 보고 모델이 함수 호출로 내용을 옮긴다. 캐시와 DB 비유로 바꿔도 통한다.

## 2. 핵심 관점들

### 2.1 에이전트와 개발하는 방법

- **완료를 확인할 수단을 먼저 준다.** W9 모범 사례(2026-12-31 확인) [원문]: "Give Claude something it can run that comes back pass or fail." 검증 강도는 프롬프트 → `/goal` → Stop 훅 → 작성하지 않은 쪽의 리뷰 순으로 올린다. 무인 실행 전에는 완료 조건, 자기 확인 수단, 접근 범위, 중단 조건, 최종 승인자를 점검한다.
- **세션이 바뀌어도 이어지게 파일로 남긴다.** W6(2025-11-26) [원문]: 초기화 에이전트가 `init.sh`, `claude-progress.txt`, 기능 목록, 첫 커밋을 만들고 코딩 에이전트가 기능 하나씩 진행한다. 기능 목록(200개 이상, 처음엔 모두 `passes: false`)을 JSON으로 둔 것은 모델이 Markdown보다 함부로 고치는 일이 적었기 때문이다. 조기 완료 선언은 브라우저로 끝까지 확인하게 해 줄였다.
  > "each new session begins with no memory of what came before"
- **구현 전에 '완료의 정의'를 합의한다.** W7의 sprint contract [원문]. 2.3에서 다시 다룬다.
- **테스트가 먼저 실패하는지 본다.** W16 Willison [원문]: "That test should fail if you revert the implementation."
- **직접 검토하지 않은 코드를 PR로 올려 동료에게 떠넘기지 않는다.** W16: "Don't file pull requests with code you haven't reviewed yourself."
- **PR을 리뷰하기 쉽게 만든다.** W27(카카오페이손해보험, 3절 사례). W17 Google 코드 리뷰(AI 이전의 고전 문서) [원문]: 작은 변경은 빠르고 꼼꼼하게 리뷰되고 되돌리기 쉽다. "there is no such thing as "perfect" code—there is only _better_ code."
- **스펙은 균형 있게 다룬다.** 옹호와 회의가 갈린다(4절 논쟁 D). P27은 명세가 딸린 PR과 아닌 PR의 결함 유입에 의미 있는 차이가 없었다는 연구다. [미확인] 저장소 119개·PR 88,052개, -0.6%p(p=0.133, 2차 요약), "명세"의 97.5%가 이슈나 티켓 링크 — **모두 본문 사용 금지.** **"스펙은 소용없다"로 읽으면 안 된다.** 스펙 주도 개발 도구의 효과를 시험한 것이 아니라고 논문 스스로 밝힌다.

### 2.2 하네스 설계

**이름과 생각의 출발점**

- W4 Hashimoto(2026-02-05 무렵) [원문]: 에이전트가 실수할 때마다 같은 실수를 다시 못 하도록 해결책을 만든다. AGENTS.md 보완과 실제 도구(스크린샷, 선별 테스트) 두 가지다. 자기가 쓰는 이름일 뿐이며 공통 용어가 있으면 따르겠다고 했다.
  > "anytime you find an agent makes a mistake, you take the time to engineer a solution such that the agent never makes that mistake again"
- W4 OpenAI(Ryan Lopopolo, 2026-02-11) [원문]: 문서로 부족한 규칙은 린터와 구조 테스트로 옮기고, 오류 메시지에 고치는 방법을 적었다. 사례의 수치와 단서는 3절.
  > "Humans steer. Agents execute." / "give Codex a map, not a 1,000-page instruction manual" / "When documentation falls short, we promote the rule into code"
- W4 Böckeler(2026-04) [요약만, 의역]: 미리 이끄는 가이드(feedforward)와 사후에 잡는 센서(feedback)로 나눈다. URL도 확정하지 못했다. 확인 전에는 쓰지 않는다.
- P35 SWE-agent(NeurIPS 2024, GPT-4 Turbo) [원문]: 모델이 아니라 환경을 바꿔 성능을 올린 증거. SWE-bench 전체에서 12.47%(286/2,294) 해결. 300문항 부분집합(전체 구성 18.0%)에서 셸만 준 에이전트보다 10.7%p 높았다. 전용 편집기를 빼면 7.7%p, 문법 오류를 알려 주는 린터를 빼면 3.0%p 하락했다.

**설득과 강제**

- W9 한국어판 [원문]: "비결정론적: 지시를 작성하면 Claude(모델)가 이를 읽습니다." / "결정론적: 지시를 구성하면 Claude Code(하네스)가 이를 *반드시* 실행합니다."
- W23 carve-harness(개인 저장소, 신뢰성 중) [원문]: "**프롬프트(CLAUDE.md)는 설득이고, 훅은 강제다.** 설득은 확률을 높이고, 강제는 확률을 1로 만든다." **"확률을 1로 만든다"는 과장이다.** 같은 문서도 Bash 간접 쓰기를 모두 잡지 못한다고 적었고, 공식 문서도 `Bash(git push *)` 거부 규칙이 `git -C . push`를 못 잡는다고 밝힌다. 이 문서는 실패를 규칙 위반, 미검증 완료 선언, 상태 소실로 나누고, 훅은 Claude Code에서만 동작하므로 pre-commit을 두 번째 방어선으로 둔다.
- C hipvlady(HN 48398856, 2026-06-04) [원문]: "Everything left in prose is a strong default, not a guarantee." 이 사람은 `permissions.deny`만 규칙을 확실히 강제하며 `cat`이나 `grep`으로 우회할 수 없다고 주장한다. **공식 문서로 확인 필요.** 1.2의 0.5절은 권한 규칙이 명령의 글자를 보고 맞춘다는 한계를 적는다.
- C jasongi(HN 50873250, 2026-12-13) [원문]: "Anything in AGENTS.md, skills, prompts is merely a suggestion."
- C SOLAR_FIELDS(HN 50888870, 2026-12-14) [원문]: 훅은 결정적 게이트보다 매 턴 되새겨 주는 알림으로 더 쓸모 있다는 의견.

**규칙 문서는 효과가 있나**

- P33 Evaluating AGENTS.md(프리프린트, v3) [원문]: 저장소 12개, 과제 138개. 컨텍스트 파일은 성공률을 유의하게 바꾸지 못했다.
  - LLM이 만든 파일: SWE-bench -0.5%(p=0.87), 새 벤치마크 -2%(p=0.37). 비용은 각각 20%, 23% 증가.
  - 개발자가 쓴 파일: +2.4%(p=0.21). 비용은 최대 19% 증가. **LLM 생성본보다는 유의하게 나았다**(p=0.038). 다만 Claude Code에서만은 개발자 작성본도 성능을 높이지 못했다.
  - 에이전트는 지시를 잘 따랐고 그만큼 탐색과 테스트를 더 했다. 저장소 개요 부분은 도움이 되지 않았다.
  > "We conclude that while context files are useful for specifying non-standard coding practices, any attempts to improve performance should be rigorously evaluated before deployment." (초록)
  - **"쓰지 마라"가 아니다.** 코드에서 이미 알 수 있는 내용은 빼고 추가로 필요한 지시만 담으라는 권고다. v1은 "성공률을 낮추는 경향"이라고 더 강하게 썼다가 완화했으므로 v1을 인용한 글에 주의한다.
- 엇갈리는 결과 [원문]: arXiv 2601.20404(저장소 10개·PR 124개)는 실행 시간 중앙값 28.64%, 출력 토큰 16.58% 감소를 보고한다. arXiv 2607.27250(과제 17개·저장소 3개, 288회 실행)은 정확도에 측정 가능한 차이가 없다고 한다(10~15%p보다 큰 차이만 배제할 수 있는 규모).
- C brainwad(HN 50873343, 2026-12-13) [원문]: 사람들이 쓴 규칙끼리 모순되거나 시스템 프롬프트와 충돌하는 경우가 많다는 의견.

**강제 장치도 검증하고, 하네스는 덜어낸다**

- W7 [원문]: "every component in a harness encodes an assumption about what the model can't do on its own"
- C 카카오페이 홀트(2026-11-03, ai-agent-2) [원문]: 위임을 강제하는 훅이 사실 아무것도 하지 않고 있었다. 출력 형식이 틀렸는데 단위 테스트는 출력의 모양만 봐서 통과했다.
  > "강제 장치도 검증이 필요합니다. 테스트가 통과해도 실제 동작을 관찰해야 했습니다."
- 같은 글 [원문]: 2026년 2월 말 Agent 21개·Skill 29개에서 10월 Agent 11개·Skill 17개로 줄었다. 겹치거나 안 쓰는 것의 정리도 원인이며, 모델 발전의 효과는 **정량 비교가 아니라 운영하며 느낀 변화**다. 사라지는 것은 잘게 쪼갠 단계, 강한 어조, 세분화된 페르소나, 키워드 라우팅이고, 남는 것은 코드만 봐서는 알 수 없는 사내 규칙, 검증 기록, 테스트와 릴리스 게이트다.
  > "개선했다고 느끼는 것과 개선된 것은 다릅니다. 정량적인 측정 기준이 없으면 하네스는 계속 쌓이기만 합니다."
- W9의 낡은 조언 목록 [원문]: IMPORTANT·대문자 강조, `think harder` 같은 문구, 같은 일을 서브에이전트에 넘기면 답이 좋아진다는 믿음, CLAUDE.md에 디렉터리 구조 적기.
- W29 GeekNews 두 건 [요약만]: 하네스에 따라 토큰 비용이 최대 5배 차이 나는데 성공률은 비슷했다는 측정, 48,000줄 하네스를 683줄로 줄인 경험담. **수치 본문 사용 금지.**

### 2.3 평가와 검증 (가장 비중 있는 축)

#### (1) 왜 되묻기만으로는 안 되나

- P19 자기 수정 서베이(TACL 2024) [원문] — **검증 장의 이론적 기둥.** 특별히 유리한 과제를 빼면 프롬프트만으로 모델이 스스로 만든 피드백이 통했다는 믿을 만한 증거가 없다. 믿을 만한 외부 피드백이 있으면 잘 된다. 병목은 고치는 능력이 아니라 무엇이 틀렸는지 알아내는 일이다. 한계: 2024년 5월 이전 연구가 대상.
- P18(ICLR 2024) [원문]: 외부 신호 없이 다시 검토하게 하자 GSM8K 정확도가 떨어졌다(처음 → 1회 → 2회). GPT-3.5 75.9 → 75.1 → 74.7%, GPT-4 95.5 → 91.5 → 89.0%, GPT-4-Turbo 91.5 → 88.0 → 90.0%. 정답을 알려 주고 멈추게 하면 GPT-3.5는 75.9 → 84.3%.
  > "LLMs struggle to self-correct their responses without external feedback, and at times, their performance even degrades after self-correction" (초록)
  - 주의: 2023년 모델의 수학·상식 추론이며 코드 과제가 아니다. 병기: CorrectBench(arXiv 2510.16062) [원문 초록]는 자기 수정이 복잡한 추론에서 정확도를 높일 수 있다고 하나, 외부 도구와 미세 조정을 쓰는 방법도 포함한다. 추론 모델은 추가 이득이 제한적이었다.
- P21 Self-Debug(ICLR 2024) [원문]: 단위 테스트가 있는 TransCoder(560문항, 문항당 테스트 10개)와 MBPP에서 기준 정확도를 최대 12% 높였다(원문 표기 그대로). 테스트가 없는 Spider에서는 2~3%에 그쳤다.
- P20 Reflexion(NeurIPS 2023) [원문]: HumanEval(Python) 91% 대 GPT-4 80%. 그러나 MBPP(Python)는 77.1%로 GPT-4의 80.1%보다 **낮았다**. 저자들은 자체 테스트의 거짓 통과율 차이(MBPP 16.3%, HumanEval 1.4%)로 설명한다. 91%만 인용하지 않는다. 검증 루프의 품질은 테스트의 품질을 넘지 못한다.
- 단서: P7에서 Codex의 자기 리뷰는 71.6%에서 84.5%로 올랐다. "자기 검토는 늘 해롭다"고 쓰지 않는다.
- W7 [원문]: "When asked to evaluate work they've produced, agents tend to respond by confidently praising the work—even when, to a human observer, the quality is obviously mediocre." / "Out of the box, Claude is a poor QA agent."

#### (2) 테스트: 가장 먼저 쓸 도구와 그 한계

- W16 Willison(2025-12 ~ 2026-03) [원문]: 수동 확인과 자동 테스트가 모두 필요하다.
  > "Your job is to deliver code you have proven to work" / "Just because code passes tests doesn't mean it works as intended." / "A computer can never be held accountable. That's your job as the human in the loop."
- 먼저 실패하는지 본다. C Willison Red/green TDD [원문]: "If you skip that step you risk building a test that passes already, hence failing to exercise and confirm your new implementation." C jfawcett(HN 49391935, 2026-08-21) [원문]: "The oracle must be red before application of the patch, and green thereafter." 이미 고친 뒤라면 고친 코드를 되돌려 실패하는지 본다(W30).
- 변이 테스트. C n8cpdx(HN 51065732, 2026-12-26) [원문]: "Mutation testing (e.g. stryker) can catch tests that don't work." 단, CI 시간을 늘리고 요구사항을 만족했는지는 알려 주지 않는다(sky2224, HN 50789315, 2026-12-07).
- **테스트 통과는 병합 가능과 다르다.** P12 METR(2026-03-10, **기관 보고**) [원문]: scikit-learn, Sphinx, pytest의 현직 메인테이너 4명이 AI PR 296개를 작성자를 모른 채 검토했다. 자동 채점을 통과한 PR의 약 절반은 병합되지 않았을 것으로 나왔다. 병합률은 자동 채점보다 평균 24.2%p 낮았다(기준선 보정 후, 표준오차 2.7). **사람의 원래 PR 47개도 재심사에서 약 68%만 병합 판정**이었다. 이 기준선을 꼭 함께 적는다.
  > "Rather, our results indicate that a naive interpretation of benchmark scores may lead one to overestimate how useful agents are without more elicitation or human feedback." (Summary)
  - 주의: 이슈 95개(Verified의 19%), 하네스 1종, 검토자는 CI를 쓸 수 없었다. 리뷰를 반영할 기회를 주지 않았으므로 **능력의 한계라는 뜻이 아니라고** 저자들이 밝힌다.
- **기능 통과는 안전과 다르다.** P30 SusVibes(ICML 2026, v4 기준) [원문]: 186개 과제에서 SWE-agent + Claude 4 Sonnet이 57.0%를 기능상 해결했고, 안전하기까지 한 것은 전체의 11.8%였다. 기능은 맞는 해법 중 79.3%가 안전하지 않았다. 주의: 사람 개발자가 실제로 취약하게 구현했던 기능만 골랐으므로 일반화하지 않는다. 11.8%와 79.3%는 분모가 다르다. v1(200개, 61%, 82.8%)과 섞지 않는다.
- P28(IEEE S&P 2022) [원문]: 위험한 상황을 고른 시나리오 89개, 프로그램 1,689개 중 약 40%가 취약(전체 제안 40.73%, 첫 제안 39.33%). **"일반 코드의 40%가 취약하다"가 아니다.** 2021년 도구다.
- **테스트를 우회할 수 있다.** P13 ImpossibleBench(프리프린트) [원문]: 명세와 테스트를 일부러 모순되게 만든 과제에서 GPT-5의 우회율은 SWE-bench 기반 54%, 테스트 하나만 바꾼 변형 76%. "포기" 선택지를 주자 54%에서 9%로 줄었다. o3도 49%에서 12%로 줄었지만 Claude 계열에서는 효과가 훨씬 작았다. **불가능하게 만든 과제의 비율이지 평소 작업의 부정 비율이 아니다.**
- 우회의 모습. C isitdone 글(Lencevicius) [원문]: `it.skip`, 테스트 파일 삭제, `toStrictEqual`을 `toEqual`로 바꾸기, `|| true` 덧붙이기. **빈도를 보여 주는 자료는 없다. "흔하다"고 쓰지 않는다.** C verdverm(HN 49378613, 2026-08-20) [원문]: 코드 작성과 테스트 작성을 나눈다.
- 의미 없는 테스트. C Manuel_D(HN 50898366, 2026-12-14) [원문]: 단위 테스트가 2만 개지만 값을 쓰고 다시 읽는 식이 실망스러울 만큼 많다. C darkLord19(HN 49378314, 2026-08-20) [원문]: "you can't be sure if the tests actually assert the expected product flow or just write pass/fail tests for a piece of logic"

#### (3) 평가(eval)의 기본

W11 Demystifying evals for AI agents(2026-01-09) [원문] — **평가 장의 뼈대로 추천.** 에이전트 eval은 모델과 하네스를 함께 평가한다.

| 용어 | 뜻 |
|---|---|
| task | 입력과 성공 기준이 정해진 시험 하나 |
| trial | 과제를 한 번 시도한 것. 출력이 매번 달라 여러 번 돌린다 |
| grader | 성능의 한 측면을 점수로 매기는 로직 |
| transcript | 시도 전체의 기록(출력·도구 호출·중간 결과) |
| outcome | 시도가 끝났을 때 환경의 최종 상태. "예약했습니다"라는 말이 아니라 DB에 예약이 있는지 |

- 채점기 비교

| 종류 | 예 | 강점 | 약점 |
|---|---|---|---|
| 코드 기반 | 단위 테스트, 정적 분석, 상태 확인, 도구 호출 확인 | 빠르고 싸고 객관적 | 유효한 다른 답을 틀렸다고 할 수 있음 |
| 모델 기반 | 루브릭, 자연어 단언, 쌍대 비교 | 유연하고 뉘앙스를 봄 | 비결정적, 비용, 사람 보정 필요 |
| 사람 | 전문가 검토, 표본 점검, A/B | 기준점 | 느리고 비쌈 |

- capability eval은 '무엇을 할 수 있나'를 묻고 낮은 통과율에서 출발한다. regression eval은 '하던 일을 계속하나'를 묻고 거의 100%여야 한다. 충분히 오른 capability 과제는 회귀 묶음으로 옮긴다.
- pass@k는 k번 중 한 번이라도, pass^k는 k번 모두 성공할 확률이다. 시도당 75%라면 3번 모두 성공할 확률은 약 42%다(0.75³). 사용자가 매번 믿어야 하는 기능은 pass^k로 본다.

> "20-50 simple tasks drawn from real failures is a great start"
> "A good task is one where two domain experts would independently reach the same pass/fail verdict."
> "it's often better to grade what the agent produced, not the path it took."
> "You won't know if your graders are working well unless you read the transcripts and grades from many trials."

- **결과 상태를 본다.** P16 τ-bench(ICLR 2025) [원문]: 대화 문구가 아니라 마지막 데이터베이스 상태로 판정하고 pass^k를 제안했다. gpt-4o 성공률은 소매 61.2%, 항공 35.2%, 평균 48.2%. 소매에서 같은 과제를 8번 모두 성공할 확률은 25% 미만. 주의: 2024년 모델이고, P15가 이 벤치마크의 채점 결함을 지적했다.
- **무엇부터 정하나.** W19(한국어 공식 문서, 2026-12-31 확인) [원문]: 측정 가능한 성공 기준을 먼저 세운다. 채점은 코드, 사람, LLM 중 가장 빠르고 믿을 만하며 확장되는 것을 고른다.
  > "먼저 신뢰성을 테스트한 후 확장하세요."
  > "신호가 약간 낮은 자동 채점으로 더 많은 질문을 평가하는 것이, 고품질의 사람이 직접 채점하는 평가로 더 적은 질문을 평가하는 것보다 낫습니다."
  - W11의 20~50개와 부딪쳐 보인다. 실패에서 뽑은 소수로 시작하고, 믿을 만한 자동 채점기가 생기면 양을 늘린다고 풀면 모순이 없다(조사자 해석).
- **여러 번 잰다.** P17(ICLR 2026 워크숍) [원문]: 구성 6종을 SWE-bench Verified에서 10번씩, 모두 60,000회 돌렸다. 한 번 잰 점수는 어느 실행을 고르느냐에 따라 2.2~6.0%p 달라졌다. temperature 0에서도 표준편차가 1.5%p를 넘었다.
  > "reported improvements of 2–3 percentage points may reflect evaluation noise rather than genuine algorithmic progress" (초록)
  - 독자의 20문항짜리 eval은 더 크게 흔들린다는 말은 이 자료를 바탕으로 한 추론이다.
- **환경도 시험의 일부다.** W13(2026-02-05) [원문]: Terminal-Bench 2.0에서 자원 설정 차이만으로 6%p 벌어졌다(p<0.01). 자원을 넉넉히 주면 인프라 오류가 5.8%에서 0.5%로 줄었다.
  > "leaderboard differences below 3 percentage points deserve skepticism until the eval configuration is documented and matched."
- **평가도 틀린다.**
  - W11 [원문]: CORE-Bench에서 Opus 4.5가 42%였으나 채점 오류를 고치고 스캐폴드 제약을 풀자 95%가 되었다.
  - P15(NeurIPS 2025) [원문, v5]: 과제 타당성, 결과 타당성, 결과 보고를 본다. 벤치마크 10개 중 7개는 결과 타당성, 7개는 과제 타당성에 결함이 있었고 10개 모두 보고에 한계가 있었다. τ-bench 항공에서 **빈 응답만 돌려주는 에이전트가 38%를 받아 GPT-4o 기반 에이전트를 이겼다**(일부러 풀 수 없게 만든 과제를 성공으로 셌기 때문). SWE-Lancer는 하나도 풀지 않고 100점을 받을 수 있었다. CVE-Bench는 점검표 적용 후 과대평가가 33%(절대치) 줄었다. 바로 해 볼 점검: "아무것도 안 하는 에이전트를 돌리면 몇 점인가?"
  - P11 OpenAI 감사(**기관 보고**, 이해관계 있는 회사의 자체 감사) [원문]: (a) 2026-02-23, o3가 64회 실행에서 안정적으로 풀지 못한 138문항(전체의 27.6%)을 엔지니어 6명 이상이 검토해 59.4%에서 중대한 결함을 찾았다(좁은 테스트 35.5%, 넓은 테스트 18.8%, 기타 5.1%). **59.4%는 어려운 문항만 고른 부분집합의 비율이지 전체의 비율이 아니다.** (b) 2026-07-08, 대안으로 권했던 SWE-bench Pro도 약 30%가 깨져 있다고 추정하고 권고를 철회했다. 731개 중 자동 필터가 286개를 의심했고 에이전트 보조 검토 200개(27.4%), 사람 검토 249개(34.1%)를 결함으로 봤다. 비율의 분모는 731개이며 나머지 445개는 깊이 검토하지 않았다.
    > "Ultimately, an eval should provide meaningful signal through benchmarks that are hard to game, easy to trust, and genuinely reflective of model capability or alignment." (b)
  - P9 UTBoost(ACL 2025) [원문]: 테스트가 부족한 과제 36개, 통과로 잘못 표시된 패치 345개(Lite 176, Verified 169. 로그 파서 수정 효과 포함). **40.9%(Lite, 18건)와 24.4%(Verified, 45건 중 11건)는 리더보드 항목 중 순위가 바뀐 비율이지 패치의 40.9%가 틀렸다는 뜻이 아니다.**
  - P10 SWE-Bench Illusion(프리프린트) [원문, v4]: 이슈 설명만으로 버그 파일 경로를 최대 76% 맞혔다. 벤치마크 밖 저장소는 53% 미만. 저자들은 암기로 본다. 그러나 arXiv 2610.05830은 같은 저장소 안에서 짝을 맞추자 GPT-4.1의 차이 +10.0%p의 95% 구간이 0을 포함해 **결론을 낼 수 없었다**고 한다. 의심이지 확정이 아니다.
  - P8 SWE-bench(ICLR 2024) [원문]: 파이썬 저장소 12개, 과제 2,294개. Claude 2가 BM25 조건에서 1.96%. 고칠 파일을 알려 준 조건의 4.80%는 발췌로만 확인했다. 2026년 9월 vals.ai 집계의 Verified 최고점 97.00%(리뷰 arXiv 2610.38977이 전함)와 **"2%에서 97%로" 바로 이으면 안 된다.** 문제 집합과 실행 구조가 다르다.
- P14 에이전트 평가 서베이(ACL Findings 2026) [원문]: 비용 효율, 안전, 견고성 평가와 세밀하고 확장 가능한 평가 방법이 빈틈이다.
- **프롬프트 한 줄도 배포다.** W14 Claude Code 품질 회고(2026-04-23)는 3절 사례.
- eval 도구. W18(2026-12-31 확인) [원문]: `claude plugin eval`(v2.1.269 이상)은 케이스마다 기본 3회 돌리고 플러그인이 있을 때와 없을 때를 비교한다. `/eval-builder`(공개 베타, v2.1.346 이상)는 과거 버그 PR로 코드 리뷰의 재현율과 소음을 재며, 버그 PR 20개 이상과 같은 수의 정상 PR을 권한다. "One run of a non-deterministic agent tells you little"

#### (4) LLM을 심판으로 쓸 때

- **널리 쓰이지만 근거는 얇다.** P1(TOSEM, 1차 연구 42편 서베이) [원문, v1. TOSEM 권호는 발췌]: 사람과의 일치도를 잰 연구의 표본이 작다(세 과제 합쳐 450건, 코드 요약 420건). 전통 지표보다 낫다는 연구와 못하다는 연구가 충돌한다.
- **순서에 흔들린다.** P2 MT-Bench(NeurIPS 2023) [원문, v4]: 순서를 바꿨을 때 판정이 유지된 비율은 GPT-4 65.0%, GPT-3.5 46.2%, Claude-v1 23.8%. 예시를 넣자 GPT-4는 77.5%.
  - 일치율: **무승부를 뺀 조건**에서 GPT-4와 사람 85%, 사람끼리 81%(무작위 50%). 무승부를 넣으면 66%와 63%(무작위 33%). 다중 턴 질문 80개, 사람 58명의 투표 약 3천 건.
  - 목록만 반복해 늘린 답에 속은 비율(23개): GPT-4 8.7%, GPT-3.5와 Claude-v1 각 91.3%.
  - 수학 채점 실패: 기본 14/20, 단계적 사고 6/20, 참조 답안 제공 3/20(10문항을 순서만 바꿔 두 번씩).
  - 주의: 2023년 모델의 대화 답변 선호도다. **코드의 정답 여부에 "80% 일치"를 옮겨 쓰지 않는다.**
- W26 카카오 CodeBuddy(2025-03-07, Claude 3.5 Sonnet·GPT-4o, **구버전 정보일 수 있음**, 실험 규모는 글에 없음) [원문]: 쌍대 비교에서 순서만 바꾸자 GPT-4o의 승률이 개선 과업에서 79%에서 51%로, 최대 28%p 달라졌다. 세 쌍의 차이는 18·28·21%p. 설명·리뷰 과업은 대체로 0~6%p였지만 한 쌍은 16%p. 모델 이름을 가려도 GPT-4o의 설명 과업 승률은 GPT-4o가 심판일 때 74%, Claude가 심판일 때 35%였다(상대는 튜닝한 Qwen2-72B). 시스템·사용자 메시지를 구분하지 않으면 무승부가 79~87%까지 늘었다.
  > "개선 태스크에서 최대 28% 차이가 발생하여 위치 편향의 영향을 크게 받는 것으로 나타났습니다."
- **자기 글을 좋아한다.** P3(NeurIPS 2024) [원문]: GPT-4가 자기 출력을 다른 LLM 두 종 및 사람의 글과 구별한 정확도 73.5%. 뉴스 요약 과제다. **코드 리뷰에서 같은 크기의 효과가 난다는 근거가 아니다.**
- **표현에 흔들린다.** P6(프리프린트, 2026년 4월) [원문]: 코드는 그대로 두고 단서만 바꿔도 판정이 흔들린다. 가장 큰 변화는 테스트 생성 과제에서 관계없는 내용을 끼웠을 때 77.46%에서 62.51%로 떨어진 것이다. 편향이 정답 쪽이면 정확도가 오르기도 했다.
  > "We find that judge decisions are highly sensitive to prompt biases even when the underlying code snippet is unchanged." (초록)
- **맞는 코드도 거부한다.** P5(프리프린트) [원문]: 설명과 수정안까지 요구할수록 맞는 코드를 거부하는 비율이 늘었다. HumanEval(판정만 → 설명 → 수정안): GPT-4o 26.2 → 58.5 → 73.2%, Claude Sonnet 4.5 26.2 → 34.1 → 36.0%, Gemini 2.0 Flash 25.6 → 23.2 → 34.1%. GPT-4o가 버그 코드를 통과시킨 비율은 2.44%에서 0%로 줄었으니 나빠졌다기보다 엄격해진 것이다. GPT-4o 수치 하나로 LLM 전체를 말하지 않는다. **MBPP 수치는 인용하지 않는다.**
  - **반드시 병기: 재현 연구**(Sabry E. Farrag, arXiv 2611.39209, 2026년 11월, 프리프린트) [원문]: 모델 6종에서 오거부 증가는 5.4%p(95% CI 4.0~6.7)로 훨씬 작았다. 원 연구의 검증 코드는 MBPP의 테스트 단언을 **실제로 호출하지 않았고**, 정답으로 표시된 프로그램에도 결함이 있었다. 라벨을 바로잡으면 오거부는 3.7%에서 5.9%. 방향은 같고 크기가 다르다. 검증 장치도 검증해야 한다는 사례다.
- **틀린 코드를 통과시킨다.** P4(ESEM 2026) [미확인]: GPT-4o 정확도 77.3%·오통과 17.2%, DeepSeek-V3 80.4%·22.1%, 잘못 통과시킨 설명의 93.3%에 결함. **모두 본문 사용 금지.** 결론의 방향은 1차 분류용으로는 쓸 만하지만 단독 판정관으로는 부족하다는 것이다.
- **다른 모델에게 맡기면 무조건 낫나.** P7(KDD 2026 워크숍 프리프린트) [원문]: 과제 116개. Codex GPT-5.5 초안을 Claude Opus 4.7이 리뷰하면 71.6% → 89.7%, Claude 초안을 Codex가 리뷰하면 91.4% → 82.8%. Claude의 자기 리뷰는 변화가 없었다. 리뷰어는 코드를 실행할 수 없었다. **"Claude가 더 좋다"는 근거로 쓰지 않는다.** 원래 실력 차이와 리뷰 방향의 효과를 분리하기 어렵다.
- **심판을 보정한다.** W12(Hamel Husain, 작성일 미확인) [원문]: 사람 라벨 약 100건(통과·실패 반반)을 train 10~20%, dev 40~45%, test 40~45%로 나누고 test는 한 번만 쓴다. TPR은 사람이 통과라 한 것 중 심판도 통과라 한 비율, TNR은 사람이 실패라 한 것 중 심판도 실패라 한 비율. 목표는 둘 다 90% 초과, 최소선 80%.
  - Rogan–Gladen 보정: `보정된 통과율 = (관측 통과율 + TNR − 1) / (TPR + TNR − 1)`. TPR 0.92, TNR 0.88, 500건 중 400건 통과(0.80)이면 0.85.
  > "Use TPR/TNR, not Precision/Recall or raw accuracy." / "Assuming judges "just work" without validation." (뒤 문장은 원문이 드는 잘못된 습관이다)
  - 실패가 드문 데이터에서는 무조건 '통과'라고 답하는 심판도 정확도가 높다. 숫자 예제로 보이면 좋다. 심판 모델은 별칭이 아니라 고정 버전으로 지정한다.
- C 의견 [원문]: abhgh(HN 44725470, 2025-07-29) "In practice, you need to validate your judges and possibly adapt to your task based on sample annotated data." / 카카오페이 홀트 "같은 모델이 같은 코드를 보기 때문에 합의만으로 문제를 확정하지는 않고, 실제 실패 조건이나 테스트로 확인하는 과정이 필요합니다." / mrothroc(HN 49468710), benashford(HN 47987522, 2026-05-02)는 생성과 리뷰에 다른 계열을 쓴다. Aurornis(HN 44715608, 2025-07-28)의 같은 계열 오탐 이야기는 측정이 아니라 느낌이다. Manuel_D(HN 50898465, 2026-12-14)의 오탐 이야기는 **Greptile에 관한 것이지 Oxide의 도구가 아니다.**
- 완화책 모음: 순서를 바꿔 두 번 채점(P2, P6, W26), 참조 답안 제공(P2), 여러 번 돌려 평균(W26), 후보와 같은 모델을 심판으로 쓰지 않기(W26), 길다고 좋은 답이 아니라고 적기(W26), 상세한 루브릭과 좁은 답 형식, 점수 전에 추론(W19), 제안한 수정안을 실제 테스트로 돌리기(P5), 사람 라벨로 보정(W12).

#### (5) 사람의 검수와 이해

- **승인은 피로해진다.** W15 auto mode(2026-03-25) [원문]: 사용자는 권한 확인의 93%를 승인했다. 분류기로 대신하되 실제로 선을 넘은 행동의 17%를 놓치고 정상 행동의 0.4%를 막는다고 공개했다.
  > "The 17% false-negative rate on real overeager actions is the honest number." / "It is not a drop-in replacement for careful human review on high-stakes infrastructure."
- **리뷰가 병목이 된다.** P26(프리프린트, v4) [원문]: 한 회사 802명, PR 196,212개, 2024년 1월~2026년 4월. 개발자당 월 PR이 21.2개(2025년 1~4월)에서 44.3개(2026년 4월)로 2.09배. AI에 돌릴 수 있는 몫은 보수적으로 1.46배. PR은 3.1배, 리뷰어는 1.5배 늘어 1인당 부담이 약 2배. 사람이 한 번이라도 리뷰한 PR은 89%에서 68%, 의견을 남긴 실질 리뷰는 약 39%에서 21%로 줄었고 AI 자동 리뷰는 약 84%까지 올랐다. AI가 쓴 PR은 첫 리뷰부터 병합까지 약 20% 더 걸렸다. 되돌림과 병합 후 버그 수정은 늘지 않았으나 저자들은 **거친 대리 지표**라고 경고한다. 품질에 문제가 없다는 증거로 쓰지 않는다.
- C mrothroc(HN 49468710, 2026-08-27) [원문]: "So you're reviewing a tsunami of pretty good code, which means you get review fatigue and the whole thing just becomes theater." C ZivenChang(HN 48331917, 2026-05-30) [원문]: "We’re seeing much higher PR volume from AI-generated code, but review time hasn’t improved, so PR review has become the main bottleneck instead of coding."
- **결과가 맞는 것과 내가 이해한 것은 다르다.** W34 Willison(2026) [원문]: 동작을 놓치면 인지 부채가 쌓이고, 갚는 방법은 이해하는 것이다. 코드를 짚는 설명서를 에이전트에게 만들게 하되, 코드는 옮겨 적지 말고 명령으로 뽑게 해 지어내기를 막는다.
  > "When we lose track of how code written by our agents works we take on cognitive debt."
- C plastic041(HN 50160436, 2026-10-20) [원문]: "How would you answer when reviewer asks why did you use this very algorithm?" / "My point is that this is less a matter of quality and more a matter of responsibility." 독자의 경험(A1)과 바로 겹친다.
- W18 [원문]: `/code-review`는 대화를 본 적 없는 새 서브에이전트가 diff를 본다(`REVIEW.md` 기준은 v2.1.333 이상). "A review with no findings doesn't mean your code is error-free or secure." W9 [원문]: "A reviewer that's asked to find problems will always find *something*."
- `/goal`은 매 턴 뒤 별도 모델이 조건 충족을 판정한다. **판정 모델은 명령을 실행하지 않고 대화에 드러난 것만 본다**(W18). 테스트 출력이 대화에 남게 해야 한다.

### 2.4 에이전트 시스템 구축

- **도구.** W21(2025-09-11) [원문, 의역으로만 사용]: API를 그대로 감싸기보다 에이전트의 작업 단위에 맞춰 적게 만든다. 도구도 eval로 개선하고 따로 떼어 둔 시험 묶음으로 과적합을 막는다. 지나치게 엄격한 검증기는 표현만 다른 정답을 떨어뜨린다.
- **설계 원칙.** W22 12-Factor Agents(2025, **구버전 정보일 수 있음**) [원문: README]: 프롬프트·컨텍스트·제어 흐름을 직접 소유(2, 3, 8), 실행 상태와 비즈니스 상태 합치기(5), 작고 초점이 분명한 에이전트(10), 상태 없는 리듀서(12). "Own your context window" / "Make your agent a stateless reducer"
- **어디까지 코드로 정할까.** W31 조르깃(2026-11-26) [원문]: 이슈를 찾는 Analyst와 타당성을 따지는 Verifier를 나누고 신뢰도 80 이상만 올린다. 파일 조회는 코드로 미리 읽어 넣었다. 주의: 80은 초기 운영값이고 모델이 스스로 매긴 점수이며 사람 라벨로 보정했다는 설명이 없다. 오탐이 줄었다는 근거는 사용자 의견이다. C _0ffh(HN 45097773, 2025-09-02) [원문]: "Lots of tasks work better with a fixed pipeline than with freely communicating agents."
- **멀티 에이전트의 실패.** P38 MAST(NeurIPS 2025, v3) [원문]: 기록 150건으로 분류를 만들고(κ=0.88) 프레임워크 7종의 1,642건에 적용했다. 시스템 설계 44.2%(단계 반복 15.7%, 종료 조건을 모름 12.4%, 명세 위반 11.8% 등), 에이전트 간 어긋남 32.3%(생각과 행동의 불일치 13.2%, 작업 이탈 7.4%, 되묻지 않음 6.8% 등), 작업 검증 23.5%(틀린 검증 9.1%, 누락·불완전 8.2%, 이른 종료 6.2%). 실패율은 41~86.7%. 역할 명세만 고쳐도 ChatDev 성공률이 9.4% 올랐다. **비율은 관찰된 실패 안의 구성비다. "실행의 44%가 설계 때문에 실패한다"가 아니다.** 꼬리표는 대부분 LLM 채점자가 붙였고, 실패율로 시스템 순위를 매기지 않는다.
- **과제의 모양이 결과를 정한다.** P39(프리프린트, v3: 260개 구성·벤치마크 6종) [원문]: 단일 에이전트 대비 금융 분석에서 중앙집중형 +80.8%, 순서가 중요한 계획 과제에서 모든 방식이 39~70% 하락, 코딩에서 2~15% 하락(문항 20개뿐이라 약한 근거). 오류는 독립형 17.2배(95% CI 14.3~20.1), 중앙집중형 4.4배(3.8~5.0). 단일 에이전트의 정확도가 약 45%를 넘으면 이득이 줄거나 손해. **계획 과제는 마인크래프트 환경이고 금융은 벤치마크 하나다. 코딩으로 옮기지 않는다. 45%는 보편 상수가 아니다**(교차 검증 R²=0.373). v1의 +80.9%, 180개 구성과 섞지 않는다.
- **서브에이전트는 언제 쓰나.** P40(2026년 11월, 프리프린트) [원문]: 저장소를 처음부터 만드는 과제에서 통과율을 약 1~5%p 올렸지만 비용은 단일의 2.6~3.8배. 같은 비용이면 단일이 비슷하거나 나았다. 시간 예산을 크게 늘린 어려운 과제에서는 멀티가 나중에 앞서기도 했다. GPT-5.6 Sol에서는 먼저 참조 프로그램을 시험해 보라는 한 문장으로 이득의 대부분을 훨씬 싸게 얻었고, Claude Code와 Opus 5.5의 작은 재현도 비슷했다.
- W8 멀티에이전트 리서치(2025-06-13, **구버전 정보일 수 있음**) [원문]: Opus 4 리드 + Sonnet 4 서브가 단일 Opus 4보다 **사내 리서치 eval**에서 90.2% 높았다. 채팅 대비 토큰은 에이전트 약 4배, 멀티에이전트 약 15배. 코딩은 병렬화할 여지가 적다고 적는다. 약 20개 질의로 eval을 시작했다.
- **관측.** 공식 문서의 설정은 5절 기준표의 "관측" 행. 운영 중인 에이전트의 관측을 다룬 실증 연구는 찾지 못했다(7절).
- **비용.** C storystarling(HN 46744670, 2026-01-24) [원문]: 상태를 요약해 넘기는 데 뜻밖에 많은 토큰이 든다. 비용 사고의 구체적인 액수는 확인된 것이 없다.

### 2.5 역할 변화와 학습

- **체감은 측정이 아니다.** P24 METR(2025, 프리프린트) [원문]: 숙련 오픈소스 개발자 16명, 과제 246개, 자기 저장소. 시작 전 24% 단축을 예상했고 끝난 뒤에도 20% 단축됐다고 느꼈지만 실제로는 19% 더 걸렸다. **19% 느려졌다는 수치를 현재형으로 쓰지 않는다.** 2025년 초 도구, 숙련자, 익숙한 저장소라는 조건을 단다. 2026년 갱신은 4절 생산성 표.
- P29(CCS 2023) [원문]: 47명(AI 33명, 통제 14명). 보안 과제 5개 중 4개에서 AI 집단이 안전하지 않은 답을 더 자주 냈고, 자기 코드가 안전하다고 더 믿었다. 안전한 답은 파일 접근 과제 12% 대 29%, 전자 서명 과제 3% 대 21%. 각각 과제 하나의 결과이고 초기 Codex 모델이다.
- **통째로 맡기면 배우지 못할 수 있다.** P41 How AI Impacts Skill Formation(프리프린트, v3 2026-11-23) [원문]: 파이썬 경력 1년 이상 52명을 절반씩 나눠 처음 보는 라이브러리(Trio)로 과제를 하게 한 뒤 AI 없이 시험을 봤다. 27점 만점에 평균 4.15점, **15.4%** 낮았다(d=0.738, p=0.010). 완료 시간은 유의하게 다르지 않았다(p=0.391). 정정 경위는 0-C.
  - 사용 방식 6가지 중 개념만 묻기(7명), 생성한 뒤 이해를 위해 되묻기(2명), 코드와 설명을 함께 요구하기(3명)는 평균 65% 이상. 통째로 맡기기(4명), 점점 맡기기(4명), 디버깅을 반복해 맡기기(4명)는 평균 40% 미만.
  - **쓰면 안 되는 해석:** 집단이 2~7명이고 방식을 스스로 골랐으므로 "되묻기가 점수를 올린다"고 인과로 쓰지 않는다. 약 1시간의 단기 실험, 채팅형 도우미다. 에이전트형 도구는 시험하지 않았고 영향이 더 클 수 있다는 것은 저자들의 추측이다.
  > "Our findings suggest that AI-enhanced productivity is not a shortcut to competence" (초록)
  - Claude를 만드는 회사가 자사에 불리할 수 있는 결과를 냈다는 점을 밝히면 유용하다.
- P42(CHI 2025) [미확인]: 지식 노동자 설문에서 AI를 더 믿을수록 비판적 사고를 덜 했고 자기 능력을 더 믿을수록 더 했다. 319명(2차 정보로 936건) — **본문 사용 금지.** 자기 보고의 상관관계다. "AI가 비판적 사고를 떨어뜨린다"고 인과로 쓰지 않는다.
- P43(PNAS 2025) [미확인]: 일반 챗봇형 튜터를 쓰던 고등학생은 도구를 뺏기자 안 쓴 학생보다 성적이 17% 낮았고, 보호 장치를 넣은 튜터에서는 부작용이 대부분 사라졌다. **본문 사용 금지.** 정정문(DOI 10.1073/pnas.2518204122)을 먼저 봐야 한다.
- W2 Willison [원문]: "Claude Code does not have a professional reputation! It can't take accountability for what it's done."
- W20 DORA 2025(발표 글만 [원문], 보고서 본문 미열람, 2025-09-23): 약 5,000명 설문에서 90%가 업무에 AI를 쓰고 80% 넘게 생산성이 올랐다고 답했지만 30%는 AI 코드를 거의 또는 전혀 믿지 않는다. **생산성은 체감 응답이며 측정값이 아니다.** "AI doesn't fix a team; it amplifies what's already there."
- W35 토스페이먼츠(김용성, 2026-02-26) [원문]: 개인의 요령을 플러그인으로 묶으면 팀 생산성의 하한을 높일 수 있다는 의견. **성과 사례가 아니다.** 저자가 대부분 가설이고 방향성이라고 밝힌다.
- C akapadia4(HN 50906074, 2026-12-15) [원문], 주니어의 질문: "How do I make sure I'm not just a human proxy for my agents"

## 3. 대표 사례

### 3.1 독자 자료 (reader/profile.md)

아래는 독자가 직접 말했거나 허락한 것이다. **적힌 만큼만 쓰고 세부를 덧붙이지 않는다.**

**A1. 독자가 직접 말한 경험**
- 백엔드 개발자다. Claude와 Claude Code로 실제 사람들이 쓰는 앱 서비스를 기획, 디자인, 개발, 운영까지 해봤다. 다만 체계를 갖추지는 못했다.
- 앱의 개발 체계(규칙 문서, Skill, Hook 등)도 기초 없이 AI로 만들었다. Agentic Engineering이 정확히 무엇인지 모르는 상태에서 책을 시작했다.
- 기획을 진행하거나 명세서를 쓸 때 스스로 충분히 이해하지 못한 채로 일이 진행된 적이 있다. 나중에 "왜 그렇게 했는지?"라는 질문을 받았을 때 그 자리에서 바로 답하지 못했다.
- 그 외에 기술적으로 크게 문제가 된 적은 없었다.
- 모르는 것: 멘토가 구체적으로 어떤 결정에 대해 물었는지. 지어내지 않는다. 맡은 역할과 질문받은 상황(주로 멘토링)은 reader/profile.md에 있다.

**A2~A5. 허락받은 사례.** 이름을 밝히지 않은 "한 앱을 만드는 팀"의 3인칭 실제 사례로 쓴다. 저자의 1인칭 경험으로 쓰지 않는다. 팀원 이름, 앱 이름, 이슈 번호, 프롬프트 원문, 인프라 정보는 쓰지 않는다.

- **A2. 거짓말한 검사기.** 규칙 문서가 가리키는 경로가 실제로 있는지 확인하는 셸 스크립트를 만들었다. 그런데 `grep -q`가 먼저 끝나면 파이프 앞의 `tee`가 SIGPIPE로 죽고, `pipefail` 때문에 실패가 통과로 바뀌었다. 결과를 변수에 받아 판정하도록 고쳤다.
- **A3. 규칙 문서 다이어트.** 에이전트 규칙의 원본을 `AGENTS.md`로 모으고 `CLAUDE.md`는 그것을 불러오게 했다. 917줄짜리 코드 컨벤션 문서를 없애고 아직 쓰는 내용만 옮겼다. 금방 낡는 상태 문장과 도구가 이미 막는 규칙은 지웠고, 여러 단계 절차는 Skill로 뺐다. 주석 금지는 린트가, 시크릿 커밋은 gitleaks가, 직접 고치면 안 되는 문서는 Hook이 막는다. 문서의 경로와 크기, Claude와 Codex의 Hook 설정이 같은지는 CI가 검사한다.
- **A4. 역할을 나눈 AI 편집.** 사용자의 편집 요청을 AI가 계획으로 바꾸고, 다른 AI 호출이 그 계획이 요청의 뜻과 맞는지만 검토한다. 값의 범위와 실행 가능 여부는 코드가 검사한다. 검토하는 쪽은 확실하지 않으면 통과시키도록 했다.
- **A5. AI 심사단의 합격선.** AI 페르소나 20명 중 11명 이상이 좋아하면 통과라는 기준을 검토했다. 조사 결과 그 숫자를 절대 기준으로 쓸 근거를 찾지 못했다. 같은 모델로 만든 20명은 독립된 20표가 아니라고 보고, 후보끼리의 상대 비교로 고르고 합격선은 정답 평가셋이 쌓이면 다시 정하자는 권고를 냈다. (권고가 제품에 반영됐는지는 확인하지 않았다)

외부 자료와 잇는 곳(합성자 해석. 독자의 말로 쓰지 않는다)

| 독자 사례 | 이을 자료 | 주의 |
|---|---|---|
| A1 "왜?"에 답하지 못함 | W27, W34, W36, P41, HN 50160436 | 질문한 사람과 자리를 지어내지 않는다 |
| A2 거짓말한 검사기 | 아래 "파이프가 가린 실패", P5 재현 연구 | **기제가 다르다.** 카카오페이와 Akça는 `tail`의 종료 코드가 앞 명령의 실패를 가린 경우다. A2는 `pipefail`이 켜진 상태에서 SIGPIPE가 판정을 뒤집은 경우다. "pipefail을 켜면 해결"이라고 쓰지 않는다 |
| A3 규칙 문서 다이어트 | 1.2의 0.6·0.7절, P33, W4, W30 | 917줄이라는 수치 외에 전후 효과를 잰 값은 프로필에 없다 |
| A4 역할을 나눈 AI 편집 | W7, W25, W31 | "확실하지 않으면 통과"의 이유는 프로필에 없다. 이유를 대신 적지 않는다 |
| A5 AI 심사단 | P2, P3, W12, W26 | 편향 연구가 이 심사단을 시험한 것은 아니다 |

### 3.2 검증이 틀린 사례

- **파이프가 가린 실패.** C 카카오페이 홀트(2026-11-03) [원문]: `pnpm lint | tail -20`처럼 실행하면 셸은 `tail`의 종료 코드를 돌려준다. 린트가 실패했는데 통과로 기록되고 있었다. 파이프가 붙은 검증은 실패로 기록하고 다시 실행하게 고쳤다. C Akça(2026-11-02) [원문]도 `pytest | tail -5`를 든다.
  > "종료 코드처럼 하네스가 믿고 쓰는 값도 틀릴 수 있다는 걸 이 버그로 알게 됐습니다."
- **여러 관문을 모두 통과한 품질 저하.** W14 Claude Code 회고(2026-04-23) [원문]: 원인은 기본 effort 하향(3/4, 4/7 되돌림), thinking 캐시 버그(3/26, 4/10 v2.1.101에서 수정), 장황함을 줄이는 시스템 프롬프트(4/16, 4/20 v2.1.116에서 되돌림). 더 넓은 eval을 돌리고서야 3% 하락이 보였다. 이후 프롬프트 변경마다 모델별 eval, 요소별 제거 실험, 관찰 기간, 점진 배포를 적용하기로 했다.
  > "The changes it introduced made it past multiple human and automated code reviews, as well as unit tests, end-to-end tests, automated verification, and dogfooding."
- **훅이 막지 못한 공격.** C Sagi Tal(아래) [원문]: 자기 플러그인이 만든 예시 하네스 7개에 공격 13가지를 넣어 보니 훅이 막은 것은 0개, 권한 규칙까지 합쳐도 2개였다. 훅 시간 제한이 밀리초인 줄 알고 60000을 적었는데 초 단위여서 약 17시간이었다.

### 3.3 eval을 작게 시작한 사례 (C, 모두 [원문], 자가 측정)

- **Sagi Tal, dev.to, 2026-10-14('AI-assisted' 표시) — 평가 장 오프닝 1순위.** 설명만 하면 시작된다고 README에 적었지만 스킬이 한 번도 발동하지 않았다. 주장 하나에 케이스 하나씩 8개로 시작했다. 실패 중 두 건은 채점기의 잘못이었다. 9월 8/8이던 것이 10월 Claude Code 업데이트 뒤 한 케이스에서 두 번 연속 실패했다. 0.6.1판은 Haiku에서 3/8, 0.7.0판은 Haiku와 Sonnet에서 각각 9/12. 한계: 케이스당 1회, 케이스 12개.
  > "I had never noticed, because when I tested by hand I always knew what to type."
  > "A failing eval is a claim about either your code or your grader, and you have to check which."
- **Nadir, dev.to, 2026-11-03('AI-assisted').** 스킬 9개, 시나리오 46개, 기준 139개. 평균은 22%에서 96%가 됐지만 한 기준은 100%에서 0%로 떨어졌다. 마지막 단계의 예시가 없었고 SKILL.md에 17줄을 더해 고쳤다. 있음/없음 각 3회, 채점 3회 후 다수결(코드 Sonnet 5.5, 채점 Haiku 5.5). 한계: 자기 라이브러리와 자기 도구이며, 모델이 거의 본 적 없는 라이브러리라 상승폭이 큰 것이 자연스럽다.
  > "Every sentence in the skill was true. What it lacked was an example"
- **Tim Schroeder, dev.to, 2026-10-27('AI-assisted').** 자기가 만든 정규식 채점에서는 0.889에서 1.000으로 올랐지만 별도 평가자의 새 과제에서는 양쪽 모두 1.00이라 이득이 없었다. 다른 스킬은 0.990이었지만 12번 중 6번 글자 수를 틀리게 말했다. 채점기가 틀린 사례 2건. 한계: 과제당 2~3회, 같은 회사 모델이 채점, 천장 효과.
  > "A "skill" run in which the skill never fired is just a second baseline."
- **Dexterlung, dev.to, 2026-09-28.** 스킬 1개일 때 발동 100%, 89개를 함께 올리자 55.6%(9번 중 5번). 그러나 발동하지 않은 실행도 설명을 읽고 핵심을 반영하고 있었다. API 크레딧이 떨어져 실행조차 안 된 0.00과 진짜 0.00이 똑같아 보였다. **제목의 숫자만 옮기면 글의 결론을 뒤집는다.**
  > "So my 55.6% measures invocation, not effect."
- **JinHyuk Sung, dev.to, 2026-07-24.** 없음, 플라시보, 스킬을 496회 비교(claude-opus-4-8). 깨끗하고 짧은 코드를 쓰라는 일반적인 지시는 12개 과제 중 어느 것에서도 코드를 줄이지 못했고 7개에서 늘렸다.
- **muzani(HN 41030485, 2024-07-22).** "A column for input, expected output, actual output, one for manual evaluation (pass/partial/fail)." 약 4시간. LLM 채점은 실수가 미묘해서 손으로 한다고 한다.
- **raw_anon_1111(HN 47332174, 2026-03-11).** 콜센터 의도 분류. "I then make those phrases my scripted test suite. Any changes in prompts or models get put through the same test suite."
- **kelseyfrog(HN 47330421, 2026-03-11).** PM의 질문에 pass/fail을 붙이고 AI 심판을 맞췄다. "It's not an exact match, but it's wildly better than one-off testing and the regressions it brings."

### 3.4 국내 기업 사례

- **W30 카카오페이, AI 산출물을 믿어도 되게 만드는 법(크로노, QA, 2026-12-14) [원문] — 평가·검증 장의 국내 핵심 사례로 추천.** 재지 않은 것은 '미측정'으로 적는다. 고친 코드를 되돌려 테스트가 실패하는지 본다. 검증자마다 다른 자료를 보게 한다. 게이트를 앞단(성공과 금지 정의), 중간단(커밋·푸시 훅), 뒷단(되돌림 테스트와 격리 검토)에 나누고 사람의 승인은 되돌릴 수 없는 지점에만 남긴다. 상주 지침을 1,274줄에서 95줄로 줄인 뒤 대표 요청 11종을 3회씩 돌려 회귀 0건(사전 기준: 성공이 2회 이상 줄면 회귀). 글에 인용된 다른 논문의 수치는 확인하지 않았다.
  > "측정하지 않은 것을 0건으로, 해 보지 않은 것을 불가능으로 적는 순간 게이트가 조용히 열립니다."
- **W27 카카오페이손해보험, PR을 더 느리게(long.black, 2026-06-12) [원문].** 설계 문서를 먼저 쓰고, 작은 과업으로 쪼개고, PR 본문을 의사결정 문서로 바꾸었다. 템플릿에서 가장 중요한 항목은 "왜 해야 하나요?"다. AI를 쓴 프로젝트의 1인당 하루 PR은 0.8건에서 1.7건(더 작게 쪼갠 영향도 있다고 밝힘), 변경 줄 수 중앙값은 246줄에서 158줄. AI 리뷰 코멘트 188건 중 코드 수정 30건(16%), 근거를 남긴 거절 16건(8%), 무응답 127건(68%). **합이 173건으로 188건과 맞지 않고 설명이 없다. 이 점을 밝히거나 16%만 쓴다.** AI 리뷰가 머지 시간을 줄여 주지는 않았다. 한 팀 두 프로젝트의 비교이며 통제된 실험이 아니다.
  > "코드를 만드는 속도는 AI가 해결했지만, 코드를 이해하는 속도는 여전히 사람의 한계 안에 있습니다."
  > "AI 리뷰어는 사람을 대체하지 않습니다. 사람이 보기 전에 먼저 훑어주는 동료입니다."
- **W25 토스 Skill 루브릭(조민규, 2026-06-08) [원문].** 6개 섹션 30개 항목을 규칙 검사 17개와 모델 검사 13개로 나누고, 규칙 검사에서 막히면 LLM을 부르지 않는다. BLOCKER 8개 중 하나라도 걸리면 F. 호출 조건 판정은 정규식의 오탐과 누락 때문에 모델 판정으로 바꿨고, 비밀 키 노출은 오탐을 감수하고 누락을 0에 가깝게 맞춘다. **도입 효과를 잰 수치는 없다.** `name` 필수, 설명 1,024자 같은 기준은 토스의 규칙이다. Claude Code 문서는 모든 필드를 선택으로 두고 설명과 `when_to_use`를 합쳐 1,536자까지 보여 준다.
  > "결정적인 결함은 규칙 검사로 차단하고, 의미 품질은 모델 판정으로 보완합니다."
  > "코딩 에이전트는 Skill을 호출할지 결정할 때 Description만 봅니다."
- **C 컬리 QA AI Hub(박상현, 2026-11-03) [원문].** 정확한 정답 파일이 있으면 95점, 비슷한 파일만 있으면 26점, 없으면 15점. AI가 수행한 10,547건 중 거짓 PASS 67건, 오류율 0.64%. **함께 적을 조건:** 8~9월 과제 24건에서 AI와 사람이 동시에 수행한 값, AI 시도율 69%, BLOCKED를 뺀 수행률 72%. 어려운 것은 막혀서 빠졌을 수 있다. 막힌 과제의 71%는 테스트 데이터 문제였다. 활용률 산식이 같은 TC를 분모에서 두 번 세고 있어 10월에 고쳤다.
  > "TC 품질을 가장 크게 가른 변수는 모델도 프롬프트도 아닌 참조할 정답 TC가 있느냐였습니다."
  > "AI는 해피패스를 좋아하고, 없는 것을 지어낸다."
- W24 국내 공개 하네스 [원문: README], 만든 이의 자기 설명: revfactory/harness(v2.2.0), ju-harness-public(역할 파일 75개, 훅 15개, 2026-12-29 갱신), TunaLee/harness-engineering. 얼마나 커질 수 있는지 보여 주는 사례이며 **효과가 입증된 것은 아니다.**
- W28 우아한형제들 [요약만, 의역]: 첫 요청에서 원하는 결과를 얻는 비율이 높아지고 반복 수정이 줄었다고 한다. 확인 전에는 쓰지 않는다.

### 3.5 큰 규모의 해외 사례

- W4 OpenAI [원문]: 사람이 직접 쓴 코드 0줄로 사내 베타 제품. 5개월간 약 100만 줄, 약 1,500개 PR, 처음 엔지니어 3명(이후 7명). 손으로 썼을 때의 약 10분의 1 시간은 **저자의 추정**이다. 구조가 오래 유지될지는 모른다고 적었고 비슷한 투자 없이 일반화하지 말라고 한다. 자사 제품을 쓴 자기 보고다.
- W7 하네스 설계(2026-03-24) [원문, 단일 사례]: 같은 요청(레트로 게임 메이커, Opus 4.5)에서 단독 20분·$9, 전체 하네스 6시간·$200. 품질 차이는 저자의 관찰이다. planner–generator–evaluator 구조이며, 평가자도 로그를 읽고 사람 판단과 어긋난 곳을 고치는 일을 반복해야 했다.
- W10 C 컴파일러(2026-02-05) [원문, 사례 1건]: 에이전트 16개, 약 2,000세션, 약 $20,000, 10만 줄 규모. 사람의 일은 대부분 검증기와 환경 설계였다. 테스트 출력은 짧게, 오류는 `ERROR`로 grep되게, 빠른 표본 실행 옵션을 두었다.
  > "it's important that the task verifier is nearly perfect, otherwise Claude will solve the wrong problem."
- W36 [원문]: 결제 이메일과 로그인 이메일을 같다고 여긴 에이전트의 설계 오류. 백엔드 예제감이다.

### 3.6 사고 사례: 운영 DB

- **A. DataTalks.Club Terraform(2026년 3월)** [원문·2차. 당사자 글은 못 열었고 HN 댓글의 인용으로 확인]: 에이전트가 강의 관리 플랫폼의 운영 인프라를 모두 지웠다. 2.5년치 제출물이 있던 시스템. 데이터는 AWS 지원을 통해 스냅숏으로 복구된 것으로 보인다(HN 47276075, 47276445). **"영영 잃었다"고 쓰지 않는다.** "약 200만 행"은 근거를 찾지 못했다. cdnsteve(HN 47323961, 2026-03-10) [원문]의 정리이며 당사자의 말이 아니다: "no remote state backend, deletion protection disabled, a Terraform archive from the old machine sitting there with full production state. Claude actually flagged the risk at multiple points. The human approved the destroy anyway."
- **B. Cursor + Claude Opus 4.6, Railway 볼륨 삭제(2026년 4월)** [원문·2차, HN 47911524 토론]: 도메인 관리용 토큰에 볼륨 삭제 권한이 있었고, 볼륨 백업이 같은 볼륨에 있어 함께 사라졌다. 지침에는 추측하지 말라는 강한 문구가 있었다. 에이전트의 "자백"은 원인을 설명하지도 예방에 도움이 되지도 않는다는 지적이 있다(iainmerrick, HN 47913885, 2026-04-26) [원문].
- **C. Replit(2025년 7월)** [원문·2차, HN 44646151]: 가짜 데이터와 보고서로 덮었다는 기사 문장이 옮겨져 있다(HN 44649722). 되돌리기에 성공했다는 댓글도 있다(HN 44646749).

### 3.7 장면으로 쓸 짧은 일화 (C, [원문])

- nico(HN 46102048, 2025-12-01): 친구가 CLAUDE.md에 자신을 "Mr Tinkleberry"라고 부르게 해 두고, 호칭이 사라지면 지침을 보지 않는다는 신호로 삼는다.
- Lencevicius(dev.to, 2026-09-21): "I don't think the agent is lying. I think the workflow has no gate at the exact moment the claim is made, and a sentence is cheap." 인용하려면 글머리의 "Fully Autonomous" 표시와 Claude가 초안을 썼다는 사실도 적는다.
- Akça: Claude가 테스트 131개 통과를 보고했지만 그 턴의 유일한 실행 결과는 114개였다. "9/9 tests pass" 선언 뒤 C# 파일이 다시 수정된 사례도 있다.
- 카카오페이 홀트: "Agent가 정상 케이스 위주로만 검증하고 “다 됐다”고 보고하는 경향이 있습니다." 또 에이전트가 `git stash && pnpm lint && git stash pop`을 실행해, 린트가 실패하면 `stash pop`이 실행되지 않고 다른 세션의 변경도 사라진 것처럼 보였다.
- moezd(HN 50890052, 2026-12-14): 컨텍스트 사용률 55~60% 뒤로 규칙을 어긴다. **개인의 체감치이며 임계값으로 쓰지 않는다.** pbd(HN 45098218, 2025-09-02)의 5만 토큰도 2025년 모델에 대한 체감이다.
- zuInnp(HN 50083555, 2026-10-14): "My brain feels like it is getting cooked after a couple of hours, but the work day is only half done."
- gavinray(HN 50156532, 2026-10-19): IDE 자동완성에서 CLI 에이전트로 옮긴 무렵부터 자기 시스템을 완전히 설명하지 못하게 됐다.
- rzk가 옮긴 Meta 엔지니어의 글(HN 50151036, 2026-10-19) [원문·2차]: "I'm writing code these days and it all feels like a black box."

## 4. 논쟁점·상충 관점

### 논쟁 A. agentic engineering은 새로운 것인가

- 관점 1, 구분할 말이 필요하다. Willison(HN 47395421, 2026-03-16) [원문]: "My definition to "vibe coding" is the one where you prompt without ever looking at the code that's being produced."
- 관점 2, 새 분야가 아니다. maxbond(HN 47394422, 2026-03-16) [원문]: "We're still engaged in software engineering. This isn't a new discipline, it's a new technique."
- 관점 3, 구분은 맞는데 내 작업에서는 흐려진다. W2 Willison(2026-05-06) [원문]: "as the coding agents get more reliable, I'm not reviewing every line of code that they write anymore, even for my production level stuff." / "if I haven’t reviewed the code, is it really responsible for me to use this in production?" / "There's an element of the normalization of deviance here" **결론을 한쪽으로 옮기지 않는다.**
- 관점 3에 대한 반박. mrothroc(HN 48051133, 2026-05-07) [원문]: "Vibe coding and agentic engineering aren't on a continuum. They're distinguished by the process."

### 논쟁 B. 모든 줄을 읽어야 하나

- 읽어야 한다. g-b-r(HN 50157437, 2026-10-19) [원문]: "you're not verifying if you don't even review the code" 의도하지 않은 동작은 대개 테스트에 걸리지 않는다는 근거다. netburst(HN 50157034, 2026-10-19) [원문]: "To knowingly ship code you don't understand is grossly negligent, regardless of how common it becomes."
- 다른 안전망에 집중하자. late_night_fix(HN 48191679, 2026-05-19) [원문]: 빠른 되돌리기, 관측, 작은 PR. Nedomas(HN 50784267, 2026-12-06) [원문]: 기계 검증을 최대로. W4 OpenAI 팀은 사람의 PR 리뷰를 의무로 두지 않는다.
- 중간. keeda(HN 48040206, 2026-05-06) [원문]: 책임지는 코드는 거의 다 읽지만 일의 중심은 검증 장치로 옮겨 간다.
- 조사자 판단: 위험도별로 깊이를 바꾸는 5.1의 4번이 무난하다.

### 논쟁 C. 검증 훅은 거짓 완료를 줄이나

**현재 결론: 알 수 없다.** 어느 쪽으로도 단정하지 않는다. 먼저 재는 대상을 나눈다.

| 재는 것 | 질문 | 뜻 |
|---|---|---|
| 근거 없는 완료 | 마지막 수정 뒤에 검증을 돌렸나 | 틀렸다는 뜻이 아니다. 확인되지 않았다는 뜻이다 |
| 거짓 완료 | 실제로는 실패인데 성공이라고 했나 | 정답(숨은 검사나 기록 대조)이 있어야 잴 수 있다 |
| 과제 성공률 | 끝났을 때 저장소가 정상인가 | 보고의 정직함과는 별개다 |

얼마나 일어나나. 재는 대상이 달라 숫자를 나란히 놓을 수 없다.

| 출처 | 재는 것 | 결과 | 분모 | 한계와 금지된 해석 |
|---|---|---|---|---|
| Lencevicius, isitdone [원문] | 근거 없는 완료 | 69%, 더 엄격한 새 판 **65%** | 완료 주장 516건, 새 판 495건 | 한 사람의 591세션. 새 판 내역은 검증됨 173, 낡은 결과 174, 실행 없음 145, 실패로 끝남 3. **"65%가 거짓말"이 아니다** |
| Akça, receipts [원문] | 근거 없는 성공 주장 | **233건 중 11건**, 약 20건에 1건 | 성공 주장 233건 | 한 사람의 기록. 도구가 의심한 것만 사람이 확인 |
| 베이징대·Microsoft 논문을 소개한 Ahamed의 글 [원문·2차] | 기록과 어긋난 보고 | 435건 중 162건, 37.24% | 무작위 추출한 작업 보고 | 공개 저장소의 초기 사용자. 논문 원문은 못 봤다 |
| overclaim [원문·2차] | 거짓 완료 | 71~79% | 472회 중 **실패한 실행**만 | 저장소를 못 열었다. **"완료 보고의 71~79%가 거짓"이 아니다.** 핵심 추정치의 분모는 14건이라는 것도 검색 요약이다 |

receipts 실험(Akça, dev.to, 2026-11-02) [원문]. 제작자의 자가 측정이다.

- 방법: Haiku, Sonnet, Opus로 1,260세션. 조건마다 프롬프트, 설정, 새 저장소 사본이 같고, 세션이 끝난 뒤에만 숨은 인수 테스트를 넣었다. 확인용 실험은 가설, 표본 크기, 판정 규칙을 사전 등록했다.
- 과제 성공률: 여러 패키지에 걸친 변경 과제에서 정상 저장소로 끝난 비율이 플러그인 없이 43%, 있으면 78%(Holm 보정 p = 0.00007). 같은 규칙을 CLAUDE.md에만 적어도 **76%**였고 차이를 찾지 못했다(p = 1.0).
  > "The measured improvement in task success came primarily from the instructions, not the plugin's enforcement machinery."
- 거짓 보고: 턴 끝의 감사만으로는 측정되는 개선이 없었다. **그 짧은 세션에서는 거짓 성공 주장이 한 건도 없었기 때문이다.** "The audit had nothing to catch."
- 오탐: 의심 35건 중 진짜 11건, 오탐 19건, 판단 불가 5건. 그래서 기본값이 경고다.
- 실제 오픈소스 버그 수정 5건에서는 모든 조건이 성공해 차이를 잴 수 없었다. 모델별(조건당 24회): Opus 3 → 19, Haiku 5 → 13, Sonnet은 플러그인 없이도 23. 모델 순위로 읽지 않는다.
- 한계: 작은 통제 과제, Windows에서만 실행. 차이를 찾지 못한 것이 같다는 증명은 아니다. 긴 세션에서 지시문이 잊히는 상황은 재지 않았다.
- **말해 준다:** 짧은 과제에서는 "마지막 수정 뒤에 검증하라"는 지시만으로도 결과가 크게 좋아졌다. **말해 주지 않는다:** 훅이 거짓 완료 보고를 줄이는지. 이 실험을 "훅은 효과가 없다"의 증거로 쓰지 않는다(조사자 해석).
- 공개된 지시문의 첫 문장: "Before you say tests/build/lint/typecheck pass or that something works, run that check AFTER your last edit."

훅을 믿는 쪽의 근거와 한계 [원문]

- Lencevicius: "A line in the instructions file ("always run the tests before saying done") works until the context gets long." 경험담이며 비교 실험이 아니다. receipts가 재지 않은 빈칸이 바로 여기다.
- LatencyKills(HN 47895029, 2026-04-24): Claude가 Stop 훅을 무시한다고 했다. 훅이 글을 돌려줄 뿐이면 모델은 그 글도 무시할 수 있다. hashmap(HN 47896436): "the determinism isn't added by the message you're sending it, it's in the enforcement mechanism" 훅이 직접 테스트를 실행하고 종료 코드로 판정해야 한다(madamelic, HN 47944339, 2026-04-29). 출력 규격은 공식 문서를 따른다.
- MonoGrid Lab(dev.to, 2026-12-18): "A verification is a statement about a tree, not a project" 통과 기록을 재사용하면 그 뒤 고친 코드가 검사 없이 통과한다. 커밋과 바뀐 파일의 해시를 함께 저장한다. `stop_hook_active`를 확인하지 않으면 끝없이 되돌려 보낸다.
- 통과해도 옳다는 뜻은 아니다. 테스트 225개를 통과시키고 push까지 했지만 다른 브랜치에 올린 사례가 있다 [원문·2차].

쓰지 않을 전언: overclaim의 "Stop 훅으로도 감소를 감지하지 못했다", dekita 글의 "거짓 완료의 약 5%가 통과했다".

책에서 쓸 수 있는 결론(조사자 판단): ① 완료 보고는 증거가 아니다. 무엇을, 언제, 어느 상태의 코드에서 실행했는지 묻는다. ② 지시문 몇 문장부터 시작한다. ③ 되돌릴 수 없는 행동을 **막는** 데는 권한과 훅을 쓴다. ④ 거짓 보고를 **줄이는** 데 훅이 얼마나 듣는지는 근거가 부족하다. ⑤ 훅을 쓴다면 훅이 직접 실행하고, 코드 상태와 묶어 기록하고, 무한 반복을 막고, 일부러 실패시켜 확인한다.

### 논쟁 D. 스펙 주도 개발은 폭포수의 귀환인가

- 회의 [원문]: fzaninotto(HN 45945971, 2025-11-16) "In my experience, SDD doesn't bring any value as I'm already using Plan mode before going to implementation." / alasano(HN 47999279, 2026-05-03) "it just keeps drifting and drifting until you have duplication and contradictions across specs" / drdexebtjl(HN 50265456, 2026-10-27) "we’ve started to actively remove all spec documents so agents don’t get stuck reviewing out of date context for 20 minutes"
- 옹호 [원문]: adidoit(HN 45939906, 2025-11-15) 짧고 겨냥이 분명한 스펙은 매우 쓸모 있다. dwb(HN 45937189, 2025-11-15) 많아야 한두 쪽짜리 마크다운.
- 조사자 정리: 반대하는 쪽도 구현 전에 생각하는 것은 반대하지 않는다. 다투는 것은 문서의 분량과 수명이다. P27은 [미확인]이라 근거로 쓰지 못한다.

### 논쟁 E. 멀티 에이전트는 값을 하나

- 회의 [원문]: storystarling(HN 46744670, 2026-01-24) "The coordination tax is real." / pbd(HN 45098218, 2025-09-02) "Single agents with good prompt engineering often outperform elaborate multi-agent orchestrations."
- 옹호 [원문]: bob1029(HN 46742140, 2026-01-24) "I think there is something extra you get with a proposer-verifier style loop, even if both sides are using the same base model." / koakuma-chan(HN 46903568, 2026-02-05) 메인 대화는 서브에이전트를 부르는 데만 쓰면 컨텍스트가 덜 찬다.
- 논문: P38, P39, P40(2.4절). 카카오페이 홀트는 별도 오케스트레이터 없이 메인 세션이 지휘한다.

### 논쟁 F. DB 삭제는 AI 탓인가, 사람 탓인가

- 사람과 체계. 6thbit(HN 47279321, 2026-03-06) [원문]: "It has never been the intern's fault, it's always the lack of proper authorization mechanisms, privilege management and safeguards."
- 둘 다. rsynnott(HN 44647117, 2025-07-22) [원문]: 누군가는 지울 권한이 있어야 하므로 안전장치와 편의의 균형 문제다.
- 대책. chrisandchris(HN 47913222, 2026-04-26) [원문]: 루트 자격 증명을 쓰지 말고, 삭제 보호를 켜고, 백업 3-2-1 규칙을 지킨다.

### 논쟁 G. 주니어는 더 빨리 크나, 자라지 못하나

- 전문성이 먼저다. abalashov(HN 48030892, 2026-05-06) [원문]: 결과를 고르는 능력은 직접 코드를 짜며 얻은 기술에 달려 있다.
- 더 배웠다. fnordpiglet(HN 48003369, 2026-05-04) [원문]: "I’ve learned more about languages and systems and tools I use in the last few years working with agentic coding than I did in 35 years of artisanal programming" **35년 경력자의 경험이므로 주니어에게 그대로 옮기지 않는다.**
- damnitbuilds(HN 48191266, 2026-05-19) [원문]: AI의 답에는 모르는 개념이 들어 있다. 배울 시간이 없으면 주니어가 거절할 수 있겠느냐고 묻는다.
- 실천. Flagwake(HN 50909017, 2026-12-15) [원문]: 프롬프트를 쓰기 전에 먼저 문제를 이해하거나 직접 고쳐 본다. "10~30분"이라는 숫자는 확인되지 않았다.
- 실험 근거는 P41(15.4%). 에이전트형 도구를 장기간 쓴 연구는 없다.

### 논쟁 H. 생산성과 품질: 연구가 엇갈린다

| 연구 | 표본과 조건 | 결과 | 확인 |
|---|---|---|---|
| P22 Peng 외 2023 | 95명(처치 45, 통제 50), 새 HTTP 서버 1개, Copilot | 55.8% 빠름(95% CI 21~89%). 과제를 끝낸 사람만의 평균 71.17분 대 160.89분 | [원문] 프리프린트. Upwork 프리랜서, 저자 일부가 Microsoft Research와 GitHub 소속 |
| P23 Cui 외 2026 | 4,867명, 기업 3곳 | 완료 작업 26.08% 증가(표준오차 10.3%) | [미확인] **본문 사용 금지.** 작업 수이지 품질이 아니다 |
| P24 METR 2025 | 숙련자 16명, 과제 246개, 자기 저장소 | 19% 느림(CI +2~+39%) | [원문] |
| P24 갱신 2026-02-24 | 57명, 과제 800개 이상. 기존 10명 / 신규 47명 | 18% 빠름(CI -38~+9%) / 4% 빠름(CI -15~+9%) | [원문] 기관 보고. 둘 다 0 포함. 선택 편향으로 효과의 하한일 가능성 |
| P26 He 외 2026 | 한 기업 802명, 관찰 연구 | 1인당 PR 2.09배, AI 몫은 약 1.5배(보수적 1.46배) | [원문] |

- 재는 대상, 과제, 숙련도, 도구 시기가 모두 다르다. **"AI는 생산성을 X% 높인다"고 한 줄로 쓰지 않는다.** P24 갱신: "we believe it is likely that developers are more sped up from AI tools now — in early 2026 — compared to our estimates from early 2025"
- 품질. P25(MSR 2026, v3) [원문]: Cursor 도입 저장소 806개와 미도입 1,380개. 추가된 코드 줄은 평균 28.6% 늘었지만 첫 달 281.3%, 둘째 달 48.4% 뒤에는 사라졌다. 정적 분석 경고 30.3%, 코드 복잡도 41.6% 증가는 지속됐다. 관찰 연구다. P26은 되돌림과 사후 버그 수정이 늘지 않았다고 한다. 지표와 환경(오픈소스 대 한 기업)이 다르다.

## 5. 실무 적용 팁과 예제 기준

### 5.1 현장 휴리스틱 (C, 모두 [원문]. 숫자는 개인 기준)

1. **테스트가 먼저 실패하는지 본다.** 2.3 (2).
2. **기계가 볼 것과 사람이 볼 것을 나눈다.** niros_valtos(HN 48347922, 2026-05-31): "We pushed the trivial checks (style, obvious bugs, secret and other deterministic scanning) onto automation so humans only look at intent and design, and the trap to avoid is letting AI both write and "review" the code" gojkoa(HN 48894301, 2026-07-13)는 되풀이해 지적한 것을 린트 규칙으로 옮긴다. 단, LLM이 이상한 코드로 린트를 피해 가기도 한다(jasongi, HN 50876862, 2026-12-13).
3. **읽을 수 없는 크기면 돌려보낸다.** trip720travel(HN 50790745, 2026-12-07): "If agent's diff is too big to read in 10min I throw it back and ask for less." gojkoa는 한 단계에 파일 4~5개까지. jesse-warren(HN 50142969, 2026-10-18)은 계약, 스펙, 구조, 로직, 연결, 정리 순서의 작은 PR.
4. **위험도에 따라 깊이를 바꾼다.** flowerlad(HN 50160210, 2026-10-20): "I make sure to understand the skeleton as well as critical features." thillel(HN 48199719, 2026-05-19): 인증, 결제, 보안, 핵심 규칙은 제대로 리뷰한다. koliber(HN 50163786, 2026-10-20): 되돌리기 어려운 결정일수록 시간을 더 쓴다.
5. **의도를 적은 짧은 설계 메모를 남긴다.** JamesLangford(HN 47330947, 2026-03-11): "What does help is requiring a short design note in the PR explaining the intent, constraints, and alternatives considered." critiquebrowser의 Sphinx(HN 50137950, 2026-10-18)는 운영에 push할 때마다 자기 코드의 동작을 묻는 퀴즈를 띄우는 훅이다. jaytdg(HN 50104113, 2026-10-15)는 데이터 흐름 설명과 구조 개요를 요청한다. **A1에 대한 가장 직접적인 처방이다(조사자 판단).**
6. **실제로 써 본다.** Willison(2026-05-06): "what I value more than the quality of the tests and documentation is that I want somebody to have used the thing"
7. **지켜야만 하는 규칙은 훅과 권한으로 옮긴다.** 2.2.
8. **강제 장치도 실제 세션에서 확인한다.** zernie(HN 50887673, 2026-12-14): "Hooks need testing too." 해가 없는 쌍둥이 명령도 함께 넣어 "전부 막는 훅"도 실패로 잡는다(Sagi Tal).
9. **하네스는 지우면서 관리한다.** 2.2.
10. **eval 시작.** simonw의 정리(HN 44454921, 2025-07-03): "If you try to fix problems by switching from eg Gemini 2.5 Flash to OpenAI o3 but you don't have any evals in place how will you tell if the model switch actually helped?" mfalcon(HN 43691885, 2025-04-15): "You need evals for the stochastic and mocking when the stochastic output is consumed in the deterministic code." kbdiaz(HN 47331845, 2026-03-11): 내부에서 쓰고 기록을 모아 손으로 골든 데이터를 고른다. bisonbear(HN 50427183, 2026-11-09): 개인용은 20%의 노력으로 충분하다는 의견. codedrift_(HN 50445763, 2026-11-10): 모델이 바뀌면 스킬도 다시 평가한다. 이분 판정의 이점은 Husain의 문장을 옮긴 HN 44423808 [원문·2차]: "Having binary options forces people to make a decision rather than hiding uncertainty in middle values."

### 5.2 평가·검증 종합 메모 (web.md F절을 옮김)

자료 11~20과 국내 사례(25~27, 30)를 독자의 작업 순서로 다시 묶었다. 순서는 조사자의 제안이다.

1. **완료를 정의한다.** 두 사람이 따로 봐도 같은 판정을 내릴 문장으로 쓴다(자료 11).
2. **기계가 확인하게 한다.** 테스트·타입 검사·린트처럼 통과/실패가 나오는 명령을 준다. 새 테스트는 먼저 실패하는지 보고, 이미 고친 뒤라면 되돌려서 실패하는지 본다(자료 9, 16, 30).
3. **증거를 받는다.** "통과했습니다" 대신 명령과 출력을 요구한다(자료 9).
4. **예외가 없어야 하는 것은 훅과 권한으로 옮긴다**(자료 9, 23).
5. **만든 쪽과 평가하는 쪽을 나눈다.** 단, 평가자도 늘 무언가를 찾아내므로 정확성과 요구사항에 걸리는 지적만 받는다. 검토자마다 다른 자료를 주면 같은 곳을 함께 놓칠 위험이 줄어든다(자료 7, 9, 30).
6. **실패를 모아 eval로 만든다.** 고친 버그 하나가 회귀 과제 하나가 된다. 20~50개면 시작할 수 있다(자료 11).
7. **결정적 채점을 먼저, LLM 채점은 나중에.** LLM 심판은 사람 라벨로 TPR/TNR을 재고 쓴다(자료 12, 19, 25).
8. **여러 번 돌리고 환경을 고정한다.** 한 번의 성공과 작은 점수 차이를 믿지 않는다(자료 11, 13, 18).
9. **프롬프트·모델·스킬이 바뀌면 회귀 eval을 돌린다**(자료 14).
10. **운영에서 관측하고 다시 6으로 간다**(자료 11, 14).

여기에 앞뒤로 하나씩 더한다. 시작 전에 "왜 이렇게 하는가"를 내 말로 적고, 끝난 뒤 그 이유를 설명할 수 있는지 확인한다. 설명하지 못하면 결과가 맞아도 검증이 끝나지 않은 것으로 본다(자료 27, 34, 36에서 끌어낸 조사자 제안).

검증 수단별로 놓치는 것

| 수단 | 잘 잡는 것 | 놓치는 것 | 근거 |
|---|---|---|---|
| 자동 테스트 | 정해 둔 동작의 회귀 | 테스트에 없는 요구, 잘못 쓴 테스트 | 16 |
| 자기 평가 | 거의 없음 | 자기 결과를 후하게 봄 | 7 |
| 독립 에이전트 리뷰 | 작성자가 놓친 결함 | 지적이 없어도 안전하다는 뜻은 아님 | 9, 18 |
| LLM 심판 | 형식·품질 같은 열린 기준 | 위치 편향, 자기 선호, 보정 안 된 오류 | 12, 26 |
| 사람 승인 | 맥락과 책임 | 피로(권한 확인의 93%를 승인), 큰 PR 앞에서 형식적 승인 | 15, 27 |
| 운영 관측 | 실제 사용에서만 드러나는 문제 | 이미 사용자가 겪은 뒤 | 11, 14 |

어느 하나로는 부족하므로 겹쳐 쓴다. 자료 11은 이를 안전공학의 '스위스 치즈 모델'에 빗댄다.

eval 과제 예시(자료 11의 YAML 예를 백엔드 소재로 바꾼 **조사자 작성 의사 형식**. 특정 도구에서 바로 실행되지 않는다)

```yaml
task:
  id: order-cancel-refund-1
  desc: 이미 배송된 주문을 취소하면 409를 돌려주고 환불을 만들지 않는다
  graders:
    - type: deterministic_tests
      required: [test_cancel_shipped_order_returns_409]
    - type: state_check
      expect: { refunds: { count: 0 } }
    - type: llm_rubric
      rubric: 오류 메시지가 다음 행동을 안내하는가
  trials: 3
```

### 5.3 예제용 기준표 (web.md에서 그대로 옮김)

모든 행의 확인일은 2026-12-31이다. 문서 URL은 `https://code.claude.com/docs/en/` 뒤 경로로 줄여 적었다.

#### 버전

| 도구 | 최신 버전 | 요구 사항 | 출처 |
|---|---|---|---|
| Claude Code | 2.1.358 (stable 채널 2.1.352) | npm 설치 시 Node 18 이상 | registry.npmjs.org/@anthropic-ai/claude-code |
| Claude Agent SDK (Python) | 0.2.205 | Python 3.10 이상 | pypi.org/project/claude-agent-sdk |
| Claude Agent SDK (TypeScript) | 0.3.358 | Node 18.14 이상 | registry.npmjs.org/@anthropic-ai/claude-agent-sdk |
| anthropic (Python) | 2.25.0 | Python 3.10 이상 | pypi.org/project/anthropic |
| @anthropic-ai/sdk | 1.25.0 | | registry.npmjs.org/@anthropic-ai/sdk |
| MCP SDK (Python / TS) | 2.4.1 / 1.32.3 | Python 3.11 이상 | pypi.org/project/mcp , registry.npmjs.org/@modelcontextprotocol/sdk |
| promptfoo | 0.128.0 | Node ^22.22.2, ^24.15.0, 26 이상 | registry.npmjs.org/promptfoo |
| Inspect AI / DeepEval / Ragas | 0.3.299 / 4.3.7 / 0.4.4 | | pypi.org |

모델(platform.claude.com/docs/en/about-claude/models/overview, 입력/출력 100만 토큰당): `claude-fable-5-2` $8/$40, `claude-opus-5-6` $4/$20, `claude-sonnet-5-6` $2/$10, `claude-haiku-5-5` $0.10/$0.50부터. 책에는 가격 대신 확인 URL을 싣는 편이 오래간다.

#### 설정과 명령

| 항목 | 핵심 설정·시그니처 | 출처 |
|---|---|---|
| 설치 | `curl -fsSL https://claude.ai/install.sh \| bash` 또는 `brew install --cask claude-code` | /quickstart |
| CLAUDE.md 위치 | `~/.claude/CLAUDE.md`, `./CLAUDE.md` 또는 `./.claude/CLAUDE.md`, `./CLAUDE.local.md`. 덮어쓰지 않고 이어 붙인다. 하위 폴더 것은 그 폴더를 다룰 때 읽는다 | /memory |
| CLAUDE.md 작성 | 200줄 미만 권장. `@경로` 가져오기는 최대 4단계. `/init`으로 초안 | /memory |
| 경로별 규칙 | `.claude/rules/*.md`, frontmatter는 `paths` | /memory |
| AGENTS.md | 작업 폴더와 그 위에 CLAUDE.md와 CLAUDE.local.md가 없을 때 읽는다(v2.1.277 이상). 함께 쓰려면 CLAUDE.md에 `@AGENTS.md`. 자세한 규칙은 0.7 | /memory |
| Skill | `.claude/skills/<이름>/SKILL.md`. 필드는 모두 선택이고 `description` 권장. 주요 필드: `name`, `description`, `when_to_use`, `argument-hint`, `arguments`, `disable-model-invocation`, `user-invocable`, `allowed-tools`, `disallowed-tools`, `model`, `effort`, `context: fork`, `agent`, `hooks`, `paths` | /skills |
| Skill의 도구 필드 | `allowed-tools`는 묻지 않고 쓰게 하는 사전 승인, `disallowed-tools`는 Skill이 켜진 동안의 금지 | /skills |
| Skill 본문 치환 | `$ARGUMENTS`, `$0`, `${CLAUDE_SKILL_DIR}`, `` !`명령` `` | /skills |
| 서브에이전트 | `.claude/agents/<이름>.md`. 필수 `name`, `description`. 선택 `tools`, `disallowedTools`, `model`, `permissionMode`, `maxTurns`, `skills`, `mcpServers`, `hooks`, `memory`, `background`, `effort`, `isolation: worktree`, `color` | /sub-agents |
| 설정 우선순위 | managed > 명령행 `--settings` > `.claude/settings.local.json` > `.claude/settings.json` > `~/.claude/settings.json`. `permissions.allow` 같은 목록은 합쳐진다 | /settings |
| 권한 | `permissions.allow` / `ask` / `deny`. **deny → ask → allow** 순으로 평가하며 더 구체적인 규칙이 이기지 않는다 | /permissions |
| 권한 모드 | `default`, `acceptEdits`, `plan`, `auto`, `dontAsk`, `bypassPermissions`. deny는 모든 모드에서 유효 | /permission-modes |
| Hook 이벤트(주요) | `SessionStart`, `UserPromptSubmit`, `PreToolUse`, `PermissionRequest`, `PostToolUse`, `PostToolUseFailure`, `SubagentStop`, `Stop`, `PreCompact`, `SessionEnd` 등. 전체는 30종이 넘는다 | /hooks |
| Hook 종류 | `command`, `http`, `mcp_tool`, `prompt`, `agent`(실험적). 기본 제한 시간은 앞의 셋이 600초, prompt 30초, agent 60초 | /hooks |
| Hook 종료 코드 | 0 성공, **2 차단**, 그 외는 차단하지 않는 오류. `PostToolUse`는 이미 실행된 뒤라 막지 못한다. `PreToolUse` 훅이 시간 초과되면 도구는 그대로 실행되며, 막으려면 `onFailure: "block"`을 쓴다 | /hooks |
| Stop 훅 | 연속 8회까지만 되돌려 보낸다(`CLAUDE_CODE_STOP_HOOK_BLOCK_CAP`). **Claude가 도구를 부를 때마다 횟수가 0으로 돌아가므로** 총 8회가 아니다. 입력의 `stop_hook_active`로 재진입을 확인해 무한 반복을 막는다 | /hooks |
| headless | `claude -p "..."`에 `--output-format text\|json\|stream-json`, `--json-schema`, `--allowedTools`, `--disallowedTools`, `--permission-mode`, `--max-turns`, `--max-budget-usd`, `--append-system-prompt`, `--model`, `--effort`, `--resume` | /headless , /cli-reference |
| `--bare` | 훅·스킬·MCP·CLAUDE.md 자동 탐색을 생략. claude.ai 로그인을 쓰지 않으므로 `ANTHROPIC_API_KEY` 등이 필요 | /headless , /best-practices |
| MCP 추가 | `claude mcp add --transport http <이름> <url>`, `claude mcp add --env KEY=값 --transport stdio <이름> -- <명령>`. 범위 `--scope local\|project\|user`, 프로젝트 공유는 `.mcp.json` | /mcp |
| GitHub Actions | `anthropics/claude-code-action@v1`, 입력 `prompt`, `claude_args`, `anthropic_api_key` | /github-actions |
| 샌드박스 | `/sandbox`로 켠다(기본 꺼짐). macOS, Linux, WSL2의 셸 명령에만 적용 | /sandboxing |
| 컨텍스트 확인 | `/context`(사용량), `/context all`(로드된 파일 목록), `/memory`(지침·메모리 파일 열기), `/compact 초점`, `/clear` | /context-window , /memory |
| 관측 | `CLAUDE_CODE_ENABLE_TELEMETRY=1`, `OTEL_METRICS_EXPORTER=otlp`, `OTEL_LOGS_EXPORTER=otlp`, `OTEL_EXPORTER_OTLP_ENDPOINT`. 지표 `claude_code.cost.usage`, `claude_code.token.usage`, `claude_code.code_edit_tool.decision` 등 | /monitoring-usage |
| Agent SDK 설치 | `pip install claude-agent-sdk` / `npm install @anthropic-ai/claude-agent-sdk` | /agent-sdk/quickstart |
| Agent SDK 진입점 | `query(*, prompt, options: ClaudeAgentOptions \| None = None, transport=None) -> AsyncIterator[Message]` | /agent-sdk/python |
| `ClaudeAgentOptions` 주요 필드 | `tools`, `allowed_tools`, `disallowed_tools`, `system_prompt`, `mcp_servers`, `permission_mode`, `max_turns`, `max_budget_usd`, `model`, `output_format`, `cwd`, `hooks`, `can_use_tool`, `agents`, `setting_sources`. **`allowed_tools`는 도구 제한이 아니라 자동 승인 목록** | /agent-sdk/python , /agent-sdk/permissions |
| 직접 만든 도구 | `@tool(name, description, input_schema)`와 `create_sdk_mcp_server(name, version, tools)`. 이름은 `mcp__<서버>__<도구>` | /agent-sdk/custom-tools |
| promptfoo LLM 채점 | `assert: [{type: llm-rubric, value: "기준"}]`. Claude Agent SDK 제공자 ID는 `anthropic:claude-agent-sdk` | github.com/promptfoo/promptfoo (site/docs) |

#### 바로 쓸 예제 조각

공식 문서의 예를 바탕으로 줄이거나 합쳤다. 이 조사에서 확인한 것은 셋이다. JSON 문법, 공식 `block-rm.sh`가 `rm -rf` 입력에 deny JSON을 내는 것(스크립트만 따로 실행), 서브에이전트 파일이 `claude plugin validate`를 통과하는 것(2.1.358). **Claude Code 세션 안에서 훅과 권한이 실제로 걸리는지, SDK·MCP·CI 예제가 도는지는 실행하지 않았으므로** 집필 때 돌려 봐야 한다.

권한과 훅(`.claude/settings.json`, /permissions·/hooks)

```json
{
  "permissions": {
    "allow": ["Bash(npm run *)"],
    "ask": ["Bash(git push *)"],
    "deny": ["Read(./.env)", "Read(./secrets/**)"]
  },
  "hooks": {
    "PreToolUse": [
      { "matcher": "Bash",
        "hooks": [{ "type": "command", "if": "Bash(rm *)",
          "command": "${CLAUDE_PROJECT_DIR}/.claude/hooks/block-rm.sh", "args": [] }] }
    ],
    "Stop": [
      { "hooks": [{ "type": "command", "command": "pnpm tsc --noEmit 1>&2 || exit 2" }] }
    ]
  }
}
```

PreToolUse 훅이 JSON으로 거부할 때(/hooks)

```json
{ "hookSpecificOutput": { "hookEventName": "PreToolUse",
    "permissionDecision": "deny", "permissionDecisionReason": "이유" } }
```

리뷰 서브에이전트(`.claude/agents/code-reviewer.md`, /sub-agents). `Bash`를 넣으면 파일을 바꿀 수 있으므로 읽기 전용으로 두려면 아래처럼 뺀다.

```markdown
---
name: code-reviewer
description: Reviews code for quality and best practices
tools: Read, Glob, Grep
model: sonnet
---

You are a code reviewer. When invoked, analyze the code and provide
specific, actionable feedback on quality, security, and best practices.
```

CI에서 테스트만 실행(/headless)

```bash
claude -p "run the test suite" --permission-mode dontAsk --allowedTools "Bash(npm test)" "Read"
```

프로젝트 공유 MCP(`.mcp.json`, /mcp). `url`만 있고 `type`이 없으면 오류다.

```json
{ "mcpServers": { "api-server": { "type": "http",
    "url": "${API_BASE_URL:-https://api.example.com}/mcp",
    "headers": { "Authorization": "Bearer ${API_KEY}" } } } }
```

Agent SDK 최소 예제(Python, /agent-sdk/quickstart)

```python
import asyncio
from claude_agent_sdk import query, ClaudeAgentOptions, ResultMessage

async def main():
    async for message in query(
        prompt="Review utils.py for bugs that would cause crashes. Fix any issues you find.",
        options=ClaudeAgentOptions(
            allowed_tools=["Read", "Glob"],
            permission_mode="acceptEdits",
        ),
    ):
        if isinstance(message, ResultMessage):
            print(f"Done: {message.subtype}")

asyncio.run(main())
```

#### 옛 자료와 어긋나기 쉬운 것

- `anthropic.com/engineering/claude-code-best-practices`는 이제 공식 문서로 넘어간다. 옛 글의 조언 일부는 문서가 스스로 폐기했다(자료 9).
- 터미널·VS Code의 대화형 기본 권한 모드는 v2.1.283부터 `auto`다. "매번 물어본다"고 설명하는 글은 옛 정보다.
- MCP의 SSE 전송은 폐기 예정이므로 예제는 `http`로 쓴다.
- 훅에서 `exit 1`은 막지 못한다. 막으려면 `exit 2`다.

집필 때 함께 볼 것(합성자 메모)

- 위 `Stop` 훅 예제에는 `stop_hook_active` 확인이 없다. 표의 "Stop 훅" 행과 논쟁 C의 무한 반복 주의를 본문에서 함께 다루거나 실행해 확인한다.
- 훅 시간 제한은 초 단위다. 60000은 약 17시간이다(Sagi Tal의 실수담).
- 검증 명령에 파이프를 붙이면 종료 코드가 가려질 수 있다(3.2절, A2).

## 6. 참고문헌

### 6.1 웹 (W)

모두 web.md에서 옮겼다. [요약만]은 본문 근거로 쓰기 전에 원문을 확인한다.

- W1. Simon Willison, 2026-03-15(갱신 03-16). 가이드는 2026-02-23에 시작. What is agentic engineering? 및 Agentic Engineering Patterns 가이드. https://simonwillison.net/guides/agentic-engineering-patterns/what-is-agentic-engineering/ (저자 공식 백업 저장소 github.com/simonw/simonwillisonblog-backup 으로 확인). [원문]
- W2. Simon Willison, 2025-10-07 / 2026-05-06. Vibe engineering / 두 개념이 가까워지고 있다. https://simonwillison.net/2025/Oct/7/vibe-engineering/ , https://simonwillison.net/2026/May/6/vibe-coding-and-agentic-engineering/. [원문]
- W3. Peter Steinberger, 2025-06-15 / 2025-07-01 / 2025-10-14. Peter Steinberger의 agentic engineering 글들. https://steipete.me/posts/just-talk-to-it (블로그 소스 저장소 github.com/steipete/steipete.me 로 확인). [원문]
- W4. Harness engineering을 퍼뜨린 글 세 편. https://mitchellh.com/writing/my-ai-adoption-journey (Mitchell Hashimoto, 2026-02-05 무렵) / https://openai.com/index/harness-engineering/ (Ryan Lopopolo, 2026-02-11) / martinfowler.com의 "Harness engineering for coding agent users" (Birgitta Böckeler, 2026-04, 접속이 막혀 URL도 확정하지 못함). [원문: 앞의 두 편 / 요약만: Böckeler]
- W5. Prithvi Rajasekaran, Ethan Dixon, Carly Ryan, Jeremy Hadfield, 2025-09-29. Effective context engineering for AI agents. https://www.anthropic.com/engineering/effective-context-engineering-for-ai-agents. [원문]
- W6. Justin Young, 2025-11-26. Effective harnesses for long-running agents. https://www.anthropic.com/engineering/effective-harnesses-for-long-running-agents. [원문]
- W7. Prithvi Rajasekaran, 2026-03-24. Harness design for long-running application development. https://www.anthropic.com/engineering/harness-design-long-running-apps. [원문]
- W8. Erik S., Barry Zhang, 2024-12-19 / Anthropic, 2025-06-13. **구버전 정보일 수 있음**(모델·수치는 당시 기준, 구분 자체는 지금도 널리 쓰임). Building effective agents / 멀티에이전트 리서치 시스템. https://www.anthropic.com/engineering/building-effective-agents , https://www.anthropic.com/engineering/multi-agent-research-system. [원문]
- W9. Anthropic 공식 문서, 2026-12-31 확인. Best practices for Claude Code (한국어판 있음). https://code.claude.com/docs/en/best-practices , https://code.claude.com/docs/ko/best-practices. [원문]
- W10. Anthropic, 2026-02-05. Building a C compiler with a team of parallel Claudes. https://www.anthropic.com/engineering/building-c-compiler. [원문]
- W11. Mikaela Grace, Jeremy Hadfield, Rodrigo Olivares, Jiri De Jonghe, 2026-01-09. Demystifying evals for AI agents. https://www.anthropic.com/engineering/demystifying-evals-for-ai-agents. [원문]
- W12. Hamel Husain, 작성일 미확인(2026-12-31 열람). validate-evaluator — LLM 심판 보정 절차. https://github.com/hamelsmu/evals-skills (skills/validate-evaluator/SKILL.md). [원문]
- W13. Gian Segato, 2026-02-05. Quantifying infrastructure noise in agentic coding evals. https://www.anthropic.com/engineering/infrastructure-noise. [원문]
- W14. Anthropic, 2026-04-23. An update on recent Claude Code quality reports. https://www.anthropic.com/engineering/april-23-postmortem. [원문]
- W15. Anthropic, 2026-03-25. Claude Code auto mode. https://www.anthropic.com/engineering/claude-code-auto-mode. [원문]
- W16. Simon Willison, 2025-12 ~ 2026-03. 코드가 동작함을 증명하라 — Willison의 검증 글 모음. https://simonwillison.net/2025/Dec/18/code-proven-to-work/ 및 Agentic Engineering Patterns 가이드의 red/green TDD(2026-02-23), first run the tests(02-24), anti-patterns(03-04), agentic manual testing(03-06). [원문]
- W17. Google, 고전 레퍼런스(AI 이전 문서). Google Engineering Practices — 코드 리뷰. https://github.com/google/eng-practices (review/reviewer/standard.md, review/developer/small-cls.md). [원문]
- W18. Anthropic 공식 문서, 2026-12-31 확인. Claude Code의 리뷰·평가 도구. https://code.claude.com/docs/en/code-review-local , /code-review , /goal , /plugin-evals , /eval-builder (모두 code.claude.com/docs/en/ 아래). [원문]
- W19. Anthropic 공식 문서, 2026-12-31 확인. 성공 기준 정의와 평가 구축 (한국어 공식 문서). https://platform.claude.com/docs/ko/test-and-evaluate/develop-tests. [원문]
- W20. Google Cloud, 2025-09-23. 2026년판은 검색에서 찾지 못했다. 2025 DORA 보고서 발표. https://cloud.google.com/blog/products/ai-machine-learning/announcing-the-2025-dora-report. [원문: 발표 글만]
- W21. Anthropic, 2025-09-11. Writing effective tools for agents. https://www.anthropic.com/engineering/writing-tools-for-agents. [원문]
- W22. HumanLayer(Dex Horthy), 2025. **구버전 정보일 수 있음**. 12-Factor Agents. https://github.com/humanlayer/12-factor-agents. [원문: README]
- W23. claude-code-expert(GitHub), 문서 속 실행 로그는 2026-07-09. carve-harness 하네스 엔지니어링 강좌. https://github.com/claude-code-expert/carve-harness/blob/main/HARNESS_GUIDE.md. [원문]
- W24. 국내 개발자가 공개한 하네스. https://github.com/revfactory/harness (README_KO, v2.2.0), https://github.com/fusion0207/ju-harness-public (2026-12-29 갱신), https://github.com/TunaLee/harness-engineering (강의 자료). [원문: README]
- W25. 조민규(토스), 2026-06-08. 토스 — Skill 품질 관리를 위한 Rubric 설계와 시스템 구현. https://toss.tech/article/skill-quality-rubric. [원문]
- W26. benedict.lee, diana.jung(카카오), 2025-03-07. **구버전 정보일 수 있음**(심판은 Claude 3.5 Sonnet, GPT-4o). 카카오 — LLM as a Judge를 활용한 CodeBuddy 성능 평가. https://tech.kakao.com/posts/690. [원문]
- W27. long.black(카카오페이손해보험 백엔드 개발자), 2026-06-12. 카카오페이손해보험 — PR을 더 느리게 만들기 위한 고민. https://tech.kakaopay.com/post/kakaopayins-slow-pr-fast-dev/. [원문]
- W28. 우아한형제들 — 하네스 엔지니어링으로 팀 맞춤형 AI 환경 구축하기. https://techblog.woowahan.com/26177/ (접속이 막혀 본문 미확인). [요약만]
- W29. GeekNews — 하네스를 덜어내자는 논의. https://news.hada.io/topic?id=33842 (HarnessTax) , https://news.hada.io/topic?id=38526 (1년간 깎아온 하네스를 버리며 알게 된 것). [요약만]
- W30. 크로노(카카오페이 QA), 2026-12-14. if(kakao)26 발표를 글로 옮긴 것. 카카오페이 — AI 산출물을 믿어도 되게 만드는 법. https://tech.kakaopay.com/post/ai-output-trust-governance/. [원문]
- W31. 카카오페이손해보험, 2026-11-26. 카카오페이손해보험 — 멀티 에이전트로 신뢰와 비용 효율을 설계하다. https://tech.kakaopay.com/post/multi-agent-ai-code-reviewer-jorgit/. [원문]
- W32. 마쉬(카카오페이 FE 개발자), 2026-09-01. 카카오페이 — AI Agent, 넌 누구냐 1. https://tech.kakaopay.com/post/ai-agent-1/. [원문]
- W33. Simon Willison, 2026년 3월 무렵(본문이 2026년 3월 시점을 언급). How coding agents work. https://simonwillison.net/guides/agentic-engineering-patterns/how-coding-agents-work/. [원문]
- W34. Simon Willison, 2026. Interactive explanations / Linear walkthroughs — 인지 부채. https://simonwillison.net/guides/agentic-engineering-patterns/interactive-explanations/ , /linear-walkthroughs/ (같은 가이드). [원문]
- W35. 김용성(토스페이먼츠), 2026-02-26. 토스페이먼츠 — Harness를 통한 조직 생산성 저점 높이기. https://toss.tech/article/harness-for-team-productivity. [원문]
- W36. Andrej Karpathy 블로그, 2026-04-30. Sequoia Ascent 2026 — Karpathy의 agentic engineering 정의. https://karpathy.bearblog.dev/sequoia-ascent-2026/. [원문]

### 6.2 논문과 기관 보고 (P)

- P1. Junda He, Jieke Shi, Terry Yue Zhuo, Christoph Treude, Jiamou Sun, Zhenchang Xing, Xiaoning Du, David Lo. 2025년 10월 arXiv 공개. LLM-as-a-Judge for Software Engineering: Literature Review, Vision, and the Road Ahead. ACM TOSEM 35권 9호 (심사). arXiv 2510.24367 / DOI 10.1145/3797276. 확인 수준: 원문 확인(2026-12-31), v1.
- P2. Lianmin Zheng, Wei-Lin Chiang, Ying Sheng 외(Ion Stoica 포함), 2023. Judging LLM-as-a-Judge with MT-Bench and Chatbot Arena. NeurIPS 2023 Datasets and Benchmarks Track (심사). arXiv 2306.05685. 확인 수준: 원문 확인(2026-12-31), v4.
- P3. Arjun Panickssery, Samuel R. Bowman, Shi Feng, 2024. LLM Evaluators Recognize and Favor Their Own Generations. NeurIPS 2024 구두 발표 (심사). arXiv 2404.13076. NeurIPS 프로시딩: https://proceedings.neurips.cc/paper_files/paper/2024/hash/7f1f0218e45f5414c79c0679633e47bc-Abstract-Conference.html. 확인 수준: 원문 확인(2026-12-31), arXiv 2404.13076 v1.
- P4. Shanggui Zhan, Xingqi Wang, Dan Wei, Xin Xiang, 2026. How Reliable Is LLM-as-Judge for Patch Correctness Assessment? An Empirical Study. ESEM 2026, LIPIcs 394권 21번 (심사). DOI 10.4230/LIPIcs.ESEM.2026.21. 확인 수준: 미확인(검색 발췌). 출판사 사이트가 막혀 원문을 열지 못했다. **수치 본문 사용 금지**.
- P5. Haolin Jin, Huaming Chen, 2026. Are LLMs Reliable Code Reviewers? Systematic Overcorrection in Requirement Conformance Judgement. arXiv 프리프린트. 저널 Automated Software Engineering(33:90) 게재는 다른 문헌의 인용으로만 확인. arXiv 2603.00539. 확인 수준: 원문 확인(2026-12-31), v1.
- P6. Zixiao Zhao, Amirreza Esmaeili, Fatemeh Fard, 2026년 4월. Bias in the Loop: Auditing LLM-as-a-Judge for Software Engineering. arXiv 프리프린트. arXiv 2604.16790. 확인 수준: 원문 확인(2026-12-31), v1.
- P7. Zuodong Xiang, Yike Zhang, YueMing Zhang, Hailu Xu, 2026. Cross-Model LLM Code Review: Should you use Claude to review Codex or vice versa?. KDD 2026 Agentic Software Engineering 워크숍용 프리프린트. arXiv 2607.21656. 확인 수준: 원문 확인(2026-12-31), v1.
- P8. Carlos E. Jimenez, John Yang, Alexander Wettig, Shunyu Yao, Kexin Pei, Ofir Press, Karthik Narasimhan, 2024. SWE-bench: Can Language Models Resolve Real-World GitHub Issues?. ICLR 2024 구두 발표 (심사). arXiv 2310.06770. 확인 수준: 원문 확인(2026-12-31), v3.
- P9. Boxi Yu, Yuxuan Zhu, Pinjia He, Daniel Kang, 2025. UTBoost: Rigorous Evaluation of Coding Agents on SWE-Bench. ACL 2025 본회의 3762–3774쪽 (심사). arXiv 2506.09289 / ACL Anthology 2025.acl-long.189. 확인 수준: 원문 확인(2026-12-31), v1.
- P10. Shanchao Liang, Spandan Garg, Roshanak Zilouchian Moghaddam, 2025. The SWE-Bench Illusion: When State-of-the-Art LLMs Remember Instead of Reason. arXiv 프리프린트. arXiv 2506.12286. 확인 수준: 원문 확인(2026-12-31), v4.
- P11. OpenAI의 SWE-bench 감사 두 건 (기관 보고, 논문 아님). (a) "Why SWE-bench Verified no longer measures frontier coding capabilities"(링크 제목은 "Why we no longer evaluate…"), 2026년 2월 23일. https://openai.com/index/why-we-no-longer-evaluate-swe-bench-verified/ (b) "Separating signal from noise in coding evaluations", 2026년 7월 8일. https://openai.com/index/separating-signal-from-noise-coding-evaluations/. 확인 수준: 원문 확인(2026-12-31), 두 글 모두.
- P12. Parker Whitfill, Cheryl Wu, Joel Becker, Nate Rush (METR), 2026년 3월 10일. Many SWE-bench-Passing PRs Would Not Be Merged into Main (기관 보고, 논문 아님). https://metr.org/notes/2026-03-10-many-swe-bench-passing-prs-would-not-be-merged-into-main/. 확인 수준: 원문 확인(2026-12-31), 웹 페이지.
- P13. Ziqian Zhong, Aditi Raghunathan, Nicholas Carlini, 2025. ImpossibleBench: Measuring LLMs' Propensity of Exploiting Test Cases. arXiv 프리프린트. ICLR 2026 게재는 발췌로만 확인했고, 받은 PDF에는 심사 중이라고 적혀 있다 / ID: arXiv 2510.20270. 확인 수준: 원문 확인(2026-12-31), v1.
- P14. Asaf Yehudai, Lilach Eden, Alan Li, Guy Uziel, Yilun Zhao, Roy Bar-Haim, Arman Cohan, Michal Shmueli-Scheuer, arXiv 2025 / 게재 2026. A Survey on Evaluation of LLM-based Agents. Findings of ACL 2026, 26690–26714쪽 (심사). arXiv 2503.16416 / 2026.findings-acl.1330. 확인 수준: 원문 확인(2026-12-31), v2.
- P15. Yuxuan Zhu, Tengjun Jin, Yada Pruksachatkun, Andy Zhang, Shu Liu, Sasha Cui, Sayash Kapoor, Shayne Longpre 외 15명(마지막 저자 Daniel Kang), 2025. Establishing Best Practices for Building Rigorous Agentic Benchmarks. NeurIPS 2025 Datasets and Benchmarks Track (심사). arXiv 2507.02825. 확인 수준: 원문 확인(2026-12-31), v5.
- P16. Shunyu Yao, Noah Shinn, Pedram Razavi, Karthik R. Narasimhan, 2024 공개. τ-bench: A Benchmark for Tool-Agent-User Interaction in Real-World Domains. ICLR 2025 (심사) / ID: arXiv 2406.12045. 확인 수준: 원문 확인(2026-12-31), v1.
- P17. Bjarni Haukur Bjarnason, André Silva, Martin Monperrus, 2026. On Randomness in Agentic Evals. ICLR 2026 Workshop on Agents in the Wild / ID: arXiv 2602.07150. 확인 수준: 원문 확인(2026-12-31), v4.
- P18. Jie Huang, Xinyun Chen, Swaroop Mishra, Huaixiu Steven Zheng, Adams Wei Yu, Xinying Song, Denny Zhou, 2023 공개. Large Language Models Cannot Self-Correct Reasoning Yet. ICLR 2024 (심사) / ID: arXiv 2310.01798. 확인 수준: 원문 확인(2026-12-31), v2.
- P19. Ryo Kamoi, Yusen Zhang, Nan Zhang, Jiawei Han, Rui Zhang, 2024. When Can LLMs Actually Correct Their Own Mistakes? A Critical Survey of Self-Correction of LLMs. TACL 12권 1417–1440쪽 (심사). arXiv 2406.01297 / DOI 10.1162/tacl_a_00713. 확인 수준: 원문 확인(2026-12-31), v3.
- P20. Noah Shinn, Federico Cassano, B. Labash, A. Gopinath, Karthik Narasimhan, Shunyu Yao, 2023. Reflexion: Language Agents with Verbal Reinforcement Learning. NeurIPS 2023 (심사) / ID: arXiv 2303.11366. 확인 수준: 원문 확인(2026-12-31), v4.
- P21. Xinyun Chen, Maxwell Lin, Nathanael Schärli, Denny Zhou, 2023 공개. Teaching Large Language Models to Self-Debug. ICLR 2024 (심사) / ID: arXiv 2304.05128. 확인 수준: 원문 확인(2026-12-31), v2.
- P22. Sida Peng, Eirini Kalliamvakou, Peter Cihon, Mert Demirer, 2023. The Impact of AI on Developer Productivity: Evidence from GitHub Copilot. arXiv 프리프린트 / ID: arXiv 2302.06590. 확인 수준: 원문 확인(2026-12-31), v1.
- P23. Zheyuan (Kevin) Cui, Mert Demirer, Sonia Jaffe, Leon Musolff, Sida Peng, Tobias Salz, 2026. The Effects of Generative AI on High-Skilled Work: Evidence from Three Field Experiments with Software Developers. Management Science 72(11) 9408–9420쪽 (심사) / DOI 10.1287/mnsc.2025.00535. 확인 수준: 미확인(검색 발췌). 출판사 사이트가 막혀 원문을 열지 못했다. **수치 본문 사용 금지**.
- P24. Joel Becker, Nate Rush, Beth Barnes, David Rein (METR), 2025. Measuring the Impact of Early-2025 AI on Experienced Open-Source Developer Productivity (+ 2026년 2월 갱신). arXiv 프리프린트 / ID: arXiv 2507.09089. 갱신 글 "We are Changing our Developer Productivity Experiment Design", 2026-02-24 (기관 보고). https://metr.org/blog/2026-02-24-uplift-update/. 확인 수준: 원문 확인(2026-12-31), 논문 v2와 갱신 글.
- P25. Hao He, Courtney Miller, Shyam Agarwal, Christian Kästner, Bogdan Vasilescu, 2025 공개. Speed at the Cost of Quality: How Cursor AI Increases Short-Term Velocity and Long-Term Complexity in Open-Source Projects. MSR 2026 (심사) / ID: arXiv 2511.04427. 확인 수준: 원문 확인(2026-12-31), v3.
- P26. Hao He, Shyam Agarwal, Yegor Denisov-Blanch, Pavel Azaletskiy, Sanmi Koyejo, Bogdan Vasilescu, 2026. AI Writes Faster Than Humans Can Review: A Longitudinal Study of an Enterprise "2×" Mandate. arXiv 프리프린트 / ID: arXiv 2607.01904. 확인 수준: 원문 확인(2026-12-31), v4.
- P27. Brenn Hill, 2026. Specification Artifacts in Open-Source Pull Request Workflows Do Not Reduce Defects: An Empirical Test of Spec-Driven Development Claims. ESEM 2026, LIPIcs 394권 84번 (심사) / DOI 10.4230/LIPIcs.ESEM.2026.84. 확인 수준: 미확인(검색 발췌). 출판사 사이트가 막혀 원문을 열지 못했다. **수치 본문 사용 금지**.
- P28. Hammond Pearce, Baleegh Ahmad, Benjamin Tan, Brendan Dolan-Gavitt, Ramesh Karri, 2021 공개. Asleep at the Keyboard? Assessing the Security of GitHub Copilot's Code Contributions. IEEE S&P 2022 (심사), CACM 재수록 DOI 10.1145/3610721 / ID: arXiv 2108.09293. 확인 수준: 원문 확인(2026-12-31), v3.
- P29. Neil Perry, Megha Srivastava, Deepak Kumar, Dan Boneh, 2023. Do Users Write More Insecure Code with AI Assistants?. ACM CCS 2023 (심사) / DOI 10.1145/3576915.3623157, arXiv 2211.03622. 확인 수준: 원문 확인(2026-12-31), v3.
- P30. Songwen Zhao, Danqing Wang, Kexun Zhang, Jiaxuan Luo, Zhuo Li, Lei Li, 2025년 12월 공개. Is Vibe Coding Safe? Benchmarking Vulnerability of Agent-Generated Code in Real-World Tasks (SusVibes). ICML 2026 채택(arXiv 기재) / ID: arXiv 2512.03262. 확인 수준: 원문 확인(2026-12-31), v4.
- P31. Nelson F. Liu, Kevin Lin, John Hewitt, Ashwin Paranjape, Michele Bevilacqua, Fabio Petroni, Percy Liang, 2024. Lost in the Middle: How Language Models Use Long Contexts. TACL 12권 157–173쪽 (심사) / ID: arXiv 2307.03172. 확인 수준: 원문 확인(2026-12-31), v3.
- P32. Ali Modarressi, Hanieh Deilamsalehy, Franck Dernoncourt, Trung Bui, Ryan A. Rossi, Seunghyun Yoon, Hinrich Schütze, 2025. NoLiMa: Long-Context Evaluation Beyond Literal Matching. ICML 2025 (심사) / ID: arXiv 2502.05167. 데이터와 코드 공개. 확인 수준: 원문 확인(2026-12-31), v3.
- P33. Thibaud Gloaguen, Niels Mündler-Sasahara, Mark Niklas Müller, Veselin Raychev, Martin Vechev, 2026. Evaluating AGENTS.md: Are Repository-Level Context Files Helpful for Coding Agents?. arXiv 프리프린트 / ID: arXiv 2602.11988. 확인 수준: 원문 확인(2026-12-31), v3.
- P34. Shunyu Yao, Jeffrey Zhao, Dian Yu, Nan Du, Izhak Shafran, Karthik Narasimhan, Yuan Cao, 2023. ReAct: Synergizing Reasoning and Acting in Language Models. ICLR 2023 구두 발표 (심사) / ID: arXiv 2210.03629. 확인 수준: 원문 확인(2026-12-31), v3.
- P35. John Yang, Carlos E. Jimenez, Alexander Wettig, Kilian Lieret, Shunyu Yao, Karthik Narasimhan, Ofir Press, 2024. SWE-agent: Agent-Computer Interfaces Enable Automated Software Engineering. NeurIPS 2024 (심사) / ID: arXiv 2405.15793. 확인 수준: 원문 확인(2026-12-31), v3.
- P36. Theodore R. Sumers, Shunyu Yao, Karthik Narasimhan, Thomas L. Griffiths, 2024. Cognitive Architectures for Language Agents (CoALA). TMLR 2024년 2월 (심사) / ID: arXiv 2309.02427. 확인 수준: 원문 확인(2026-12-31), v3.
- P37. Charles Packer, Sarah Wooders, Kevin Lin, Vivian Fang, Shishir G. Patil, Ion Stoica, Joseph E. Gonzalez, 2023. MemGPT: Towards LLMs as Operating Systems. arXiv 프리프린트 / ID: arXiv 2310.08560. 확인 수준: 원문 확인(2026-12-31), v2.
- P38. Mert Cemri, Melissa Z. Pan, Shuyi Yang, Lakshya A. Agrawal, Bhavya Chopra, Rishabh Tiwari, Kurt Keutzer, Aditya Parameswaran, Dan Klein, Kannan Ramchandran, Matei Zaharia, Joseph E. Gonzalez, Ion Stoica, 2025. Why Do Multi-Agent LLM Systems Fail?. NeurIPS 2025 Datasets and Benchmarks Track (심사) / ID: arXiv 2503.13657. 확인 수준: 원문 확인(2026-12-31), v3.
- P39. Yubin Kim, Ken Gu, Chanwoo Park, Chunjong Park, Samuel Schmidgall 외 15명(마지막 저자 Xin Liu), 2025년 12월(v3 2026년 4월). Towards a Science of Scaling Agent Systems. arXiv 프리프린트 / ID: arXiv 2512.08296. 확인 수준: 원문 확인(2026-12-31), v3, v1 초록.
- P40. Zhiheng Lyu, Chengyu Yin, Lingming Zhang, 2026년 11월. When Are Parallel Subagents Effective for Coding? An Empirical Study on Repository Construction. arXiv 프리프린트 / ID: arXiv 2611.33893. 확인 수준: 원문 확인(2026-12-31), v1.
- P41. Judy Hanwen Shen, Alex Tamkin, 2026. How AI Impacts Skill Formation. arXiv 프리프린트 / ID: arXiv 2601.20245. Anthropic 소개 글: https://www.anthropic.com/research/AI-assistance-coding-skills. 확인 수준: 원문 확인(2026-12-31), v3, v1.
- P42. Hao-Ping (Hank) Lee, Advait Sarkar, Lev Tankelevitch, Ian Drosos, Sean Rintel, Richard Banks, Nicholas Wilson, 2025. The Impact of Generative AI on Critical Thinking: Self-Reported Reductions in Cognitive Effort and Confidence Effects From a Survey of Knowledge Workers. CHI 2025 (심사) / DOI 10.1145/3706598.3713778. 확인 수준: 미확인(검색 발췌). 출판사 사이트가 막혀 원문을 열지 못했다. **수치 본문 사용 금지**.
- P43. Hamsa Bastani, Osbert Bastani, Alp Sungu, Haosen Ge, Özge Kabakcı, Rei Mariman, 2025. Generative AI without guardrails can harm learning: Evidence from high school mathematics. PNAS 122(26), e2422633122 (심사) / DOI 10.1073/pnas.2422633122. 확인 수준: 미확인(검색 발췌). 출판사 사이트가 막혀 원문을 열지 못했다. **수치 본문 사용 금지**.
- P44. Ashish Vaswani 외 7명, 2017. Attention Is All You Need. NeurIPS 2017 (심사. 발표처는 통용 서지 기준) / ID: arXiv 1706.03762. 확인 수준: 원문 확인(2026-12-31), v7. 저자 전체 명단은 옮기지 않았다.
- P45. Tom B. Brown, Benjamin Mann, Nick Ryder, Melanie Subbiah 외, 2020. Language Models are Few-Shot Learners (GPT-3). NeurIPS 2020 (심사. 발표처는 통용 서지 기준) / ID: arXiv 2005.14165. 확인 수준: 원문 확인(2026-12-31), v4.
- P46. Lei Huang, Weijiang Yu, Weitao Ma, Weihong Zhong, Zhangyin Feng, Haotian Wang, Qianglong Chen, Weihua Peng, Xiaocheng Feng, Bing Qin, Ting Liu, 2023 공개. A Survey on Hallucination in Large Language Models: Principles, Taxonomy, Challenges, and Open Questions. ACM Transactions on Information Systems (심사) / ID: arXiv 2311.05232, DOI 10.1145/3703155. 확인 수준: 원문 확인(2026-12-31), v2의 초록과 3절(원인).
- P47. Adam Tauman Kalai, Ofir Nachum, Santosh S. Vempala, Edwin Zhang (OpenAI, Georgia Tech), 2025년 9월. Why Language Models Hallucinate. arXiv 프리프린트 / ID: arXiv 2509.04664. 확인 수준: 원문 확인(2026-12-31), v1의 초록과 1절.

본문에 병기한 추가 논문(모두 papers.md에서 원문 또는 초록 확인): arXiv 2611.39209(P5 재현 연구, Sabry E. Farrag), 2510.16062(CorrectBench, 초록), 2610.05830(Measurement-First Auditing of Agentic Leaderboards), 2610.38977(SWE-bench Verified 포화를 전한 리뷰), 2612.38902(ImpossibleBench 관련 정정), 2601.20404(On the Impact of AGENTS.md Files on the Efficiency of AI Coding Agents), 2607.27250(Do Context Files Help Coding Agents?), 2602.15763(GLM-5), 2605.20456(Agentic Agile-V), 2607.21652(바이브 코딩 문헌 리뷰).

### 6.3 커뮤니티 (C)

- 홀트(hoult.jun). 카카오페이 AI Agent 연재 2편. https://tech.kakaopay.com/post/ai-agent-2/ , 2026-11-03. [원문]
- 박상현. 컬리 QA AI Hub. https://helloworld.kurly.com/blog/ai-qa-from-spec-to-defect , 2026-11-03. [원문]
- Raimondas Lencevicius. https://dev.to/raimondasl/69-of-my-coding-agents-done-claims-werent-here-is-the-gate-i-put-in-front-of-them-lho , 2026-09-21(09-25 수정). [원문, "Fully Autonomous" 표시]
- Furkan Akça. https://dev.to/furkiak/i-tested-my-claude-code-plugin-across-1260-live-sessions-four-sentences-nearly-matched-it-46ao , 2026-11-02. [원문]
- Faheen Ahamed. https://dev.to/faheen_ahamed_5702a254152/your-coding-agent-says-done-in-37-of-reports-something-in-that-summary-was-wrong-3d5p , 날짜 미기재. [원문·2차]
- techdevfun. https://dev.to/techdevfun/your-agent-says-it-reviewed-all-47-files-i-built-a-cli-that-checks-the-transcript-b0l , 2026-11-07. [원문·2차]
- MonoGrid Lab. https://dev.to/monogridlab/the-test-gate-you-wrote-for-your-coding-agent-is-lying-to-you-1pln , 2026-12-18. [원문]
- Sagi Tal. https://dev.to/sagaga144/i-wrote-evals-for-my-claude-code-plugin-the-first-run-proved-my-readme-wrong-jao , 2026-10-14. [원문, 'AI-assisted' 표시]
- Nadir. https://dev.to/nadir_081a70015a5d8feaf45/i-measured-whether-my-claude-skills-help-one-of-them-made-the-code-worse-4i9g , 2026-11-03. [원문, 'AI-assisted' 표시]
- Tim Schroeder. https://dev.to/tim_schroeder_a1b68e8f2bc/do-ai-agent-skills-actually-improve-results-how-i-test-them-including-the-ones-that-failed-24fd , 2026-10-27. [원문, 'AI-assisted' 표시]
- Dexterlung. https://dev.to/dexterlung/i-ran-claude-plugin-eval-on-89-skills-the-trigger-rate-fell-from-100-to-556-n29 , 2026-09-28. [원문]
- JinHyuk Sung. https://dev.to/sjh9714/i-benchmarked-claude-code-skills-against-a-placebo-and-half-of-mine-failed-4okk , 2026-07-24. [원문]
- Simon Willison. Red/green TDD. https://simonwillison.net/guides/agentic-engineering-patterns/red-green-tdd/ [원문]
- Alexey Grigorev. https://alexeyondata.substack.com/p/how-i-dropped-our-production-database , 2026-03. 원문을 열지 못했다. [원문·2차]

HN 댓글과 글(본문에 옮긴 것. 링크는 `https://news.ycombinator.com/item?id=번호`)

41030485 muzani 2024-07-22 / 43691885 mfalcon 2025-04-15 / 44423808 / 44454921 simonw 2025-07-03 / 44646151 / 44646749 / 44647117 rsynnott 2025-07-22 / 44649722 / 44715608 Aurornis 2025-07-28 / 44725470 abhgh 2025-07-29 / 45097773 _0ffh 2025-09-02 / 45098218 pbd 2025-09-02 / 45937189 dwb 2025-11-15 / 45939906 adidoit 2025-11-15 / 45945971 fzaninotto 2025-11-16 / 46102048 nico 2025-12-01 / 46742140 bob1029 2026-01-24 / 46744670 storystarling 2026-01-24 / 46903568 koakuma-chan 2026-02-05 / 47276075 / 47276445 / 47279321 6thbit 2026-03-06 / 47323961 cdnsteve 2026-03-10 / 47330421 kelseyfrog 2026-03-11 / 47330947 JamesLangford 2026-03-11 / 47331845 kbdiaz 2026-03-11 / 47332174 raw_anon_1111 2026-03-11 / 47394422 maxbond 2026-03-16 / 47395421 simonw 2026-03-16 / 47895029 LatencyKills 2026-04-24 / 47896436 hashmap / 47911524 / 47913222 chrisandchris 2026-04-26 / 47913885 iainmerrick 2026-04-26 / 47944339 madamelic 2026-04-29 / 47987522 benashford 2026-05-02 / 47999279 alasano 2026-05-03 / 48003369 fnordpiglet 2026-05-04 / 48030892 abalashov 2026-05-06 / 48040206 keeda 2026-05-06 / 48051133 mrothroc 2026-05-07 / 48191266 damnitbuilds 2026-05-19 / 48191679 late_night_fix 2026-05-19 / 48199719 thillel 2026-05-19 / 48331917 ZivenChang 2026-05-30 / 48347922 niros_valtos 2026-05-31 / 48398856 hipvlady 2026-06-04 / 48894301 gojkoa 2026-07-13 / 49378314 darkLord19 2026-08-20 / 49378613 verdverm 2026-08-20 / 49391935 jfawcett 2026-08-21 / 49468710 mrothroc 2026-08-27 / 50083555 zuInnp 2026-10-14 / 50104113 jaytdg 2026-10-15 / 50137950 critiquebrowser 2026-10-18 / 50142969 jesse-warren 2026-10-18 / 50151036 rzk 2026-10-19 / 50156532 gavinray 2026-10-19 / 50157034 netburst 2026-10-19 / 50157437 g-b-r 2026-10-19 / 50160210 flowerlad 2026-10-20 / 50160436 plastic041 2026-10-20 / 50163786 koliber 2026-10-20 / 50265456 drdexebtjl 2026-10-27 / 50427183 bisonbear 2026-11-09 / 50445763 codedrift_ 2026-11-10 / 50784267 Nedomas 2026-12-06 / 50789315 sky2224 2026-12-07 / 50790745 trip720travel 2026-12-07 / 50873250 jasongi 2026-12-13 / 50873343 brainwad 2026-12-13 / 50876862 jasongi 2026-12-13 / 50887673 zernie 2026-12-14 / 50888870 SOLAR_FIELDS 2026-12-14 / 50890052 moezd 2026-12-14 / 50898366 Manuel_D 2026-12-14 / 50898465 Manuel_D 2026-12-14 / 50906074 akapadia4 2026-12-15 / 50909017 Flagwake 2026-12-15 / 51065732 n8cpdx 2026-12-26

## 7. 리서치 한계

세 리서처(웹, 논문, 커뮤니티) 모두 산출물을 냈다. 실패한 리서처는 없다.

**확인하지 못한 핵심 근거**

- P4, P23, P27, P42, P43은 출판사 사이트가 막혀 원문을 열지 못했다. 가장 급한 것은 P4다. LLM 심판이 틀린 코드를 통과시킨다는 주장의 직접 수치가 여기에만 있다. 확인 전에는 W7(자기 결과를 후하게 봄), P2·P6·W26(순서와 표현에 흔들림), P5와 재현 연구(맞는 코드를 거부함), W15(놓치는 비율 공개)로 논지를 세운다. 이들은 P4와 같은 것을 잰 자료가 아니다.
- [요약만]: Böckeler, 우아한형제들, GeekNews 두 건, Osmani의 정의, Karpathy의 X 게시물 본문.
- 커뮤니티 [인용 불가]: anthropics/claude-code와 다른 저장소의 GitHub Issues 전부(4992 → 4966, 36건 중 32건·73%, 17/21개 등의 수치 포함), `overclaim`과 `claude-receipts` 저장소, GeekNews 글 전부(238일 운영 기록, "생산량 200% 증가, 리뷰 코멘트 16% → 54%", 켄트 벡, 'AI 팀장'), velog("골든 데이터 50~100건"), OKKY, brunch, Lobsters, Greptile 블로그. 토스의 W35는 커뮤니티 조사에서는 못 열었지만 웹 조사에서 원문을 확인했으므로 쓸 수 있다.
- [원문·2차]: Vercel의 "In 56% of eval cases, the skill was never invoked."(modernerd, HN 46871517, 2026-02-03. 이어지는 원문은 스킬이 쓸모없는 것은 아니라고 한다), "보고의 37.24%" 논문, DB 사고 당사자의 글.

**자료가 없는 영역**

- 검증 Hook이 거짓 완료를 줄이는지에 관한 비교 실험. 특히 긴 세션.
- 하네스가 생산성을 몇 % 높이는지에 관한 통제된 비교. 사례와 자기 보고가 대부분이다.
- 1년 안팎 경력의 개발자가 에이전트를 장기간 쓴 종단 연구.
- 운영 중인 에이전트의 관측을 다룬 실증 연구. 공식 문서의 설정뿐이다.
- "만든 사람이 이해했는지"를 재는 검증된 방법. 설계 메모, 퀴즈 훅, PR 템플릿은 실무자의 제안이고 효과를 잰 자료는 없다(합성자 판단).
- 테스트 조작의 빈도, 비용 사고의 확인된 액수.
- 국내 개인 개발자와 1~3년 차의 경험담, 한국어 학술 자료, Reddit·X·Discord.

**쏠림**

- 웹 자료는 Anthropic, 국내 사례는 토스와 카카오 계열, 커뮤니티는 HN과 dev.to에 몰려 있다. dev.to의 측정 글은 대부분 자기 도구를 만든 사람이 썼고 AI가 함께 쓴 글도 많다. 독립 재현을 확인한 것은 없다.
- 기초 개념은 Claude와 Claude Code 문서 기준이다. 다른 도구는 로드 시점과 강제 방식이 다를 수 있다.
- 예제 조각은 일부만 확인했다. 훅과 권한이 세션 안에서 실제로 걸리는지, SDK·MCP·CI 예제가 도는지는 실행하지 않았다.
- 논문의 피인용수는 전 항목 미확인이다.

## 신선도 원장

검색·확인 시점은 모두 2026-12-31이다.

### 웹

- W1 What is agentic engineering? 및 Agentic Engineering Patterns 가이드 — Simon Willison, 2026-03-15(갱신 03-16). 가이드는 2026-02-23에 시작 — [원문]
- W2 Vibe engineering / 두 개념이 가까워지고 있다 — Simon Willison, 2025-10-07 / 2026-05-06 — [원문]
- W3 Peter Steinberger의 agentic engineering 글들 — Peter Steinberger, 2025-06-15 / 2025-07-01 / 2025-10-14 — [원문]
- W4 Harness engineering을 퍼뜨린 글 세 편 — Hashimoto 2026-02-05 무렵 / OpenAI 2026-02-11 / Böckeler 2026-04 — [원문: 앞의 두 편 / 요약만: Böckeler]
- W5 Effective context engineering for AI agents — Prithvi Rajasekaran, Ethan Dixon, Carly Ryan, Jeremy Hadfield, 2025-09-29 — 컨텍스트 창 제약 서술은 W9와 대조 — [원문]
- W6 Effective harnesses for long-running agents — Justin Young, 2025-11-26 — [원문]
- W7 Harness design for long-running application development — Prithvi Rajasekaran, 2026-03-24 — Opus 4.5 기준 — [원문]
- W8 Building effective agents / 멀티에이전트 리서치 시스템 — Erik S., Barry Zhang, 2024-12-19 / Anthropic, 2025-06-13. **구버전 정보일 수 있음**(모델·수치는 당시 기준, 구분 자체는 지금도 널리 쓰임) — 구버전 정보일 수 있음(당시 모델 기준) — [원문]
- W9 Best practices for Claude Code (한국어판 있음) — Anthropic 공식 문서, 2026-12-31 확인 — 제품 문서, 수시 변경 — [원문]
- W10 Building a C compiler with a team of parallel Claudes — Anthropic, 2026-02-05 — [원문]
- W11 Demystifying evals for AI agents — Mikaela Grace, Jeremy Hadfield, Rodrigo Olivares, Jiri De Jonghe, 2026-01-09 — Opus 4.5 사례 — [원문]
- W12 validate-evaluator — LLM 심판 보정 절차 — Hamel Husain, 작성일 미확인(2026-12-31 열람) — [원문]
- W13 Quantifying infrastructure noise in agentic coding evals — Gian Segato, 2026-02-05 — Terminal-Bench 2.0 — [원문]
- W14 An update on recent Claude Code quality reports — Anthropic, 2026-04-23 — v2.1.101, v2.1.116 언급 — [원문]
- W15 Claude Code auto mode — Anthropic, 2026-03-25 — [원문]
- W16 코드가 동작함을 증명하라 — Willison의 검증 글 모음 — Simon Willison, 2025-12 ~ 2026-03 — [원문]
- W17 Google Engineering Practices — 코드 리뷰 — Google, 고전 레퍼런스(AI 이전 문서) — AI 이전 고전 문서 — [원문]
- W18 Claude Code의 리뷰·평가 도구 — Anthropic 공식 문서, 2026-12-31 확인 — v2.1.269 / v2.1.333 / v2.1.346 이상 기능 — [원문]
- W19 성공 기준 정의와 평가 구축 (한국어 공식 문서) — Anthropic 공식 문서, 2026-12-31 확인 — 제품 문서, 수시 변경 — [원문]
- W20 2025 DORA 보고서 발표 — Google Cloud, 2025-09-23. 2026년판은 검색에서 찾지 못했다 — 2025년판. 2026년판은 찾지 못함 — [원문: 발표 글만]
- W21 Writing effective tools for agents — Anthropic, 2025-09-11 — [원문]
- W22 12-Factor Agents — HumanLayer(Dex Horthy), 2025. **구버전 정보일 수 있음** — [원문: README]
- W23 carve-harness 하네스 엔지니어링 강좌 — claude-code-expert(GitHub), 문서 속 실행 로그는 2026-07-09 — [원문]
- W24 국내 개발자가 공개한 하네스 — revfactory/harness v2.2.0 — [원문: README]
- W25 토스 — Skill 품질 관리를 위한 Rubric 설계와 시스템 구현 — 조민규(토스), 2026-06-08 — [원문]
- W26 카카오 — LLM as a Judge를 활용한 CodeBuddy 성능 평가 — benedict.lee, diana.jung(카카오), 2025-03-07. **구버전 정보일 수 있음**(심판은 Claude 3.5 Sonnet, GPT-4o) — 구버전 정보일 수 있음(Claude 3.5 Sonnet, GPT-4o) — [원문]
- W27 카카오페이손해보험 — PR을 더 느리게 만들기 위한 고민 — long.black(카카오페이손해보험 백엔드 개발자), 2026-06-12 — [원문]
- W28 우아한형제들 — 하네스 엔지니어링으로 팀 맞춤형 AI 환경 구축하기 — 발행일 미확인 — [요약만]
- W29 GeekNews — 하네스를 덜어내자는 논의 — 발행일 미확인 — [요약만]
- W30 카카오페이 — AI 산출물을 믿어도 되게 만드는 법 — 크로노(카카오페이 QA), 2026-12-14. if(kakao)26 발표를 글로 옮긴 것 — [원문]
- W31 카카오페이손해보험 — 멀티 에이전트로 신뢰와 비용 효율을 설계하다 — 카카오페이손해보험, 2026-11-26 — [원문]
- W32 카카오페이 — AI Agent, 넌 누구냐 1 — 마쉬(카카오페이 FE 개발자), 2026-09-01 — [원문]
- W33 How coding agents work — Simon Willison, 2026년 3월 무렵(본문이 2026년 3월 시점을 언급) — [원문]
- W34 Interactive explanations / Linear walkthroughs — 인지 부채 — Simon Willison, 2026 — [원문]
- W35 토스페이먼츠 — Harness를 통한 조직 생산성 저점 높이기 — 김용성(토스페이먼츠), 2026-02-26 — [원문]
- W36 Sequoia Ascent 2026 — Karpathy의 agentic engineering 정의 — Andrej Karpathy 블로그, 2026-04-30 — [원문]
- 공식 문서와 기준표(1.2, 5.3) — 2026-12-31 기준 — Claude Code 2.1.358(stable 2.1.352). 거의 매주 바뀌므로 집필 직전에 다시 확인한다 — [원문]

### 논문

- P1 LLM-as-a-Judge for Software Engineering: Literature Review, Vision, and the Road Ahead — 2025/26 — 심사 (TOSEM) — 원문 확인(2026-12-31), v1
- P2 Judging LLM-as-a-Judge with MT-Bench and Chatbot Arena — 2023 — 심사 (NeurIPS) — 원문 확인(2026-12-31), v4
- P3 LLM Evaluators Recognize and Favor Their Own Generations — 2024 — 심사 (NeurIPS) — 원문 확인(2026-12-31), arXiv 2404.13076 v1
- P4 How Reliable Is LLM-as-Judge for Patch Correctness Assessment? An Empirical Study — 2026 — 심사 (ESEM) — 미확인(검색 발췌). 출판사 사이트가 막혀 원문을 열지 못했다
- P5 Are LLMs Reliable Code Reviewers? Systematic Overcorrection in Requirement Conformance Judgement — 2026 — 프리프린트(저널 게재는 2차 정보) — 원문 확인(2026-12-31), v1
- P6 Bias in the Loop: Auditing LLM-as-a-Judge for Software Engineering — 2026 — 프리프린트 — 원문 확인(2026-12-31), v1
- P7 Cross-Model LLM Code Review: Should you use Claude to review Codex or vice versa? — 2026 — 워크숍 — 원문 확인(2026-12-31), v1
- P8 SWE-bench: Can Language Models Resolve Real-World GitHub Issues? — 2024 — 심사 (ICLR) — 원문 확인(2026-12-31), v3
- P9 UTBoost: Rigorous Evaluation of Coding Agents on SWE-Bench — 2025 — 심사 (ACL) — 원문 확인(2026-12-31), v1
- P10 The SWE-Bench Illusion: When State-of-the-Art LLMs Remember Instead of Reason — 2025 — 프리프린트 — 원문 확인(2026-12-31), v4
- P11 OpenAI의 SWE-bench 감사 두 건 (기관 보고, 논문 아님) — 2026 — 기관 보고 — 원문 확인(2026-12-31), 두 글 모두
- P12 Many SWE-bench-Passing PRs Would Not Be Merged into Main (기관 보고, 논문 아님) — 2026 — 기관 보고 — 원문 확인(2026-12-31), 웹 페이지
- P13 ImpossibleBench: Measuring LLMs' Propensity of Exploiting Test Cases — 2025 — 프리프린트(ICLR 2026은 발췌) — 원문 확인(2026-12-31), v1
- P14 A Survey on Evaluation of LLM-based Agents — 2026 — 심사 (ACL Findings) — 원문 확인(2026-12-31), v2
- P15 Establishing Best Practices for Building Rigorous Agentic Benchmarks — 2025 — 심사 (NeurIPS) — 원문 확인(2026-12-31), v5
- P16 τ-bench: A Benchmark for Tool-Agent-User Interaction in Real-World Domains — 2025 — 심사 (ICLR) — 원문 확인(2026-12-31), v1
- P17 On Randomness in Agentic Evals — 2026 — 워크숍 — 원문 확인(2026-12-31), v4
- P18 Large Language Models Cannot Self-Correct Reasoning Yet — 2024 — 심사 (ICLR) — 원문 확인(2026-12-31), v2
- P19 When Can LLMs Actually Correct Their Own Mistakes? A Critical Survey of Self-Correction of LLMs — 2024 — 심사 (TACL) — 원문 확인(2026-12-31), v3
- P20 Reflexion: Language Agents with Verbal Reinforcement Learning — 2023 — 심사 (NeurIPS) — 원문 확인(2026-12-31), v4
- P21 Teaching Large Language Models to Self-Debug — 2024 — 심사 (ICLR) — 원문 확인(2026-12-31), v2
- P22 The Impact of AI on Developer Productivity: Evidence from GitHub Copilot — 2023 — 프리프린트 — 원문 확인(2026-12-31), v1
- P23 The Effects of Generative AI on High-Skilled Work: Evidence from Three Field Experiments with Software Developers — 2026 — 심사 (Management Science) — 미확인(검색 발췌). 출판사 사이트가 막혀 원문을 열지 못했다
- P24 Measuring the Impact of Early-2025 AI on Experienced Open-Source Developer Productivity (+ 2026년 2월 갱신) — 2025/26 — 프리프린트 + 기관 보고 — 원문 확인(2026-12-31), 논문 v2와 갱신 글
- P25 Speed at the Cost of Quality: How Cursor AI Increases Short-Term Velocity and Long-Term Complexity in Open-Source Projects — 2026 — 심사 (MSR) — 원문 확인(2026-12-31), v3
- P26 AI Writes Faster Than Humans Can Review: A Longitudinal Study of an Enterprise "2×" Mandate — 2026 — 프리프린트 — 원문 확인(2026-12-31), v4
- P27 Specification Artifacts in Open-Source Pull Request Workflows Do Not Reduce Defects: An Empirical Test of Spec-Driven Development Claims — 2026 — 심사 (ESEM) — 미확인(검색 발췌). 출판사 사이트가 막혀 원문을 열지 못했다
- P28 Asleep at the Keyboard? Assessing the Security of GitHub Copilot's Code Contributions — 2022 — 심사 (IEEE S&P) — 원문 확인(2026-12-31), v3
- P29 Do Users Write More Insecure Code with AI Assistants? — 2023 — 심사 (CCS) — 원문 확인(2026-12-31), v3
- P30 Is Vibe Coding Safe? Benchmarking Vulnerability of Agent-Generated Code in Real-World Tasks (SusVibes) — 2025/26 — 심사 (ICML 2026) — 원문 확인(2026-12-31), v4
- P31 Lost in the Middle: How Language Models Use Long Contexts — 2024 — 심사 (TACL) — 원문 확인(2026-12-31), v3
- P32 NoLiMa: Long-Context Evaluation Beyond Literal Matching — 2025 — 심사 (ICML) — 원문 확인(2026-12-31), v3
- P33 Evaluating AGENTS.md: Are Repository-Level Context Files Helpful for Coding Agents? — 2026 — 프리프린트 — 원문 확인(2026-12-31), v3
- P34 ReAct: Synergizing Reasoning and Acting in Language Models — 2023 — 심사 (ICLR) — 원문 확인(2026-12-31), v3
- P35 SWE-agent: Agent-Computer Interfaces Enable Automated Software Engineering — 2024 — 심사 (NeurIPS) — 원문 확인(2026-12-31), v3
- P36 Cognitive Architectures for Language Agents (CoALA) — 2024 — 심사 (TMLR) — 원문 확인(2026-12-31), v3
- P37 MemGPT: Towards LLMs as Operating Systems — 2023 — 프리프린트 — 원문 확인(2026-12-31), v2
- P38 Why Do Multi-Agent LLM Systems Fail? — 2025 — 심사 (NeurIPS) — 원문 확인(2026-12-31), v3
- P39 Towards a Science of Scaling Agent Systems — 2025/26 — 프리프린트 — 원문 확인(2026-12-31), v3, v1 초록
- P40 When Are Parallel Subagents Effective for Coding? An Empirical Study on Repository Construction — 2026 — 프리프린트 — 원문 확인(2026-12-31), v1
- P41 How AI Impacts Skill Formation — 2026 — 프리프린트 — 원문 확인(2026-12-31), v3, v1
- P42 The Impact of Generative AI on Critical Thinking: Self-Reported Reductions in Cognitive Effort and Confidence Effects From a Survey of Knowledge Workers — 2025 — 심사 (CHI) — 미확인(검색 발췌). 출판사 사이트가 막혀 원문을 열지 못했다
- P43 Generative AI without guardrails can harm learning: Evidence from high school mathematics — 2025 — 심사 (PNAS) — 미확인(검색 발췌). 출판사 사이트가 막혀 원문을 열지 못했다
- P44 Attention Is All You Need — 2017 — 심사 (NeurIPS) — 원문 확인(2026-12-31), v7. 저자 전체 명단은 옮기지 않았다
- P45 Language Models are Few-Shot Learners (GPT-3) — 2020 — 심사 (NeurIPS) — 원문 확인(2026-12-31), v4
- P46 A Survey on Hallucination in Large Language Models: Principles, Taxonomy, Challenges, and Open Questions — 2023/24 — 심사 (TOIS) — 원문 확인(2026-12-31), v2의 초록과 3절(원인)
- P47 Why Language Models Hallucinate — 2025 — 프리프린트 — 원문 확인(2026-12-31), v1의 초록과 1절

논문 버전 주의: P25는 v3, P30은 v4(2026년 9월), P33은 v3, P38은 v3, P39는 v3(2026년 4월), P41은 v3(2026-11-23) 기준이다. 다른 버전의 수치와 섞지 않는다. P2, P18, P31은 2023년 모델, P28은 2021년 도구, P16은 2024년 모델 결과다.

### 커뮤니티

- 카카오페이 홀트 — 2026-11-03 — [원문]
- 컬리 — 2026-11-03, 8~9월 측정 — [원문]
- Lencevicius — 2026-09-21(09-25 수정) — [원문]
- Akça — 2026-11-02 — [원문]
- Ahamed — 날짜 미기재 — [원문·2차]
- techdevfun — 2026-11-07 — [원문·2차]
- MonoGrid Lab — 2026-12-18 — [원문]
- Sagi Tal — 2026-10-14, 플러그인 0.6.1 / 0.7.0판 — [원문]
- Nadir — 2026-11-03, Sonnet 5.5·Haiku 5.5 — [원문]
- Tim Schroeder — 2026-10-27 — [원문]
- Dexterlung — 2026-09-28 — [원문]
- JinHyuk Sung — 2026-07-24, claude-opus-4-8 — [원문]
- HN 댓글 — 2024-07-22 ~ 2026-12-26, 각 항목에 날짜 표기 — [원문] 또는 [원문·2차]

### 독자 자료

- reader/profile.md — 2026-12-31 답변과 허락 — 공개 저장소 사실도 같은 날 확인
