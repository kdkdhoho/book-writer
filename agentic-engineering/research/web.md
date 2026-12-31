# 웹 리서치: Agentic Engineering

- 확인일: 2026-12-31. 아래의 버전·설정은 모두 이날 기준이며, Claude Code는 거의 매주 바뀌므로 집필 직전에 다시 확인해야 한다.
- 확인 수준 표기
  - **[원문]** 페이지나 저자 공식 저장소의 원본을 열어 읽었다. 따옴표 인용은 원문 그대로다.
  - **[요약만]** 본문을 열지 못하고 검색 결과 요약만 봤다. 따옴표로 인용하지 않았고, 본문에 쓰기 전에 원문 확인이 필요하다.
- 관련 섹션 약칭: ①의미 ②개발 방법 ③하네스 설계 ④평가와 검증 ⑤에이전트 시스템 구축 ⑥역할 변화

## 먼저 볼 것: 용어 정리

### 연표

| 날짜 | 사건 | 확인 |
|---|---|---|
| 2025-02-02 | Andrej Karpathy가 X에서 "vibe coding"이라는 말을 씀(게시물 ID로 시각 해독) | [원문] Willison의 인용을 통해 |
| 2025-06-15 | Peter Steinberger가 "Vibe Meter 2.0" 글에서 "Agentic engineering, as I prefer to say"라고 씀. **이번 조사에서 확인한 가장 이른 용례이며, 최초라는 증명은 아니다** | [원문] 블로그 소스 저장소 |
| 2025-09-29 | Anthropic이 context engineering을 정의 | [원문] |
| 2025-10-07 | Simon Willison이 "vibe engineering"을 제안. 2026-02-23에 "Agentic Engineering"이 우세해졌다고 덧붙임 | [원문] |
| 2025-10-14 | Steinberger, "Just Talk To It - the no-bs Way of Agentic Engineering" | [원문] |
| 2025-11-26 | Anthropic, 장시간 실행 에이전트용 하네스 글 | [원문] |
| 2026-02-04 | Karpathy가 X에서 "agentic engineering"을 언급하며 용어가 널리 퍼짐. 같은 날 Addy Osmani의 글 | 게시물 존재·시각은 ID 해독, 본문은 [요약만] |
| 2026-02-05 | Mitchell Hashimoto의 글이 "harness engineering" 확산의 계기로 꼽힘(Willison 링크글 날짜) | 존재·날짜 [원문], 해당 문구 [요약만] |
| 2026-02-11 | OpenAI "Harness engineering" / Z.ai GLM-5 "From Vibe Coding to Agentic Engineering" | OpenAI [요약만], GLM-5는 Willison 인용 |
| 2026-03-15 | Willison의 가이드 "What is agentic engineering?" | [원문] |
| 2026-05-06 | Willison, 두 개념의 경계가 흐려진다고 고백 | [원문] |

**주의**: "Karpathy가 agentic engineering을 만들었다"고 쓰면 안 된다. 2025년 용례가 이미 있다. 2차 자료 일부가 Karpathy 게시일을 2월 8일로 적지만, 게시물 ID(2019137879310836075)를 해독하면 2026-02-04 19:55 UTC다.

### 정의가 갈리는 지점

| 누구 | 정의의 무게중심 | 확인 |
|---|---|---|
| Willison | 코딩 에이전트의 도움으로 소프트웨어를 개발하는 실천(넓은 정의). 핵심 조건은 코드 실행 능력 | [원문] |
| Karpathy | 직접 코드를 쓰기보다 에이전트를 조율·감독하는 일이며, 거기에 공학적 전문성이 있다는 뜻. 이후 vibe coding은 바닥을, agentic engineering은 천장을 올린다고 정리 | [요약만] |
| Osmani | 구현은 AI가 하되 아키텍처·품질·정확성은 사람이 책임진다. vibe coding과의 가장 큰 차이는 테스트 | [요약만] |
| Steinberger | 정의보다 실천. vibe coding보다 더 또렷한 사고가 필요하다는 점을 강조 | [원문] |

공통분모(조사자 정리): **에이전트가 실행하고, 사람이 목표·제약·검증을 설계하며 결과에 책임진다.** 갈리는 곳은 "사람이 모든 코드를 읽어야 하는가"다.

### 네 용어의 관계 (조사자 정리)

| 용어 | 답하는 질문 | 근거 자료 |
|---|---|---|
| vibe coding | 코드를 보지 않고 어디까지 만들 수 있나 | 자료 1, 2 |
| context engineering | 모델이 지금 무엇을 보게 할까 | 자료 5 |
| harness engineering | 모델 바깥에 어떤 도구·제약·피드백을 둘까 | 자료 4, 6, 7, 23 |
| agentic engineering | 위를 모두 써서 믿을 수 있는 소프트웨어를 어떻게 만들고 책임질까 | 자료 1, 2, 3 |

vibe coding만 나머지와 축이 다르다. 다른 셋은 포함 관계(agentic ⊃ harness ⊃ context)로 설명하면 쉽지만, 이는 업계 합의가 아니라 이 책에서 쓸 정리로 밝히는 편이 안전하다.

---

# A. 용어와 관점

## 자료 1: What is agentic engineering? 및 Agentic Engineering Patterns 가이드 [원문]
- 출처: https://simonwillison.net/guides/agentic-engineering-patterns/what-is-agentic-engineering/ (저자 공식 백업 저장소 github.com/simonw/simonwillisonblog-backup 으로 확인)
- 저자·날짜: Simon Willison, 2026-03-15(갱신 03-16). 가이드는 2026-02-23에 시작
- 신뢰성: 최상(용어 정의의 1차 자료)
- 핵심 주장: 코딩 에이전트의 도움으로 개발하는 실천을 agentic engineering이라 부른다. 코드를 실행할 수 있다는 점이 이를 가능하게 한다. 사람은 도구를 주고, 문제를 알맞은 수준으로 명세하고, 결과를 검증하며 반복한다.
- 인용 가능한 구절:
  > "I use the term **agentic engineering** to describe the practice of developing software with the assistance of coding agents."
  > "Agents run tools in a loop to achieve a goal"
  > "Code execution is the defining capability that makes agentic engineering possible."
- 관련 섹션: ①②

## 자료 2: Vibe engineering / 두 개념이 가까워지고 있다 [원문]
- 출처: https://simonwillison.net/2025/Oct/7/vibe-engineering/ , https://simonwillison.net/2026/May/6/vibe-coding-and-agentic-engineering/
- 저자·날짜: Simon Willison, 2025-10-07 / 2026-05-06
- 신뢰성: 상(영향력 있는 실무자의 의견)
- 핵심 주장: 2025년에는 책임지는 쪽을 "vibe engineering"이라 구분하자고 제안했다. 2026년에는 에이전트가 믿을 만해지면서 자신도 운영 코드의 모든 줄을 읽지는 않는다고 털어놓고, 이를 '일탈의 정상화' 위험과 연결한다. 병목은 코드 작성에서 다른 단계로 옮겨 갔다고 본다.
- 인용 가능한 구절:
  > "as the coding agents get more reliable, I'm not reviewing every line of code that they write anymore, even for my production level stuff."
  > "Claude Code does not have a professional reputation! It can't take accountability for what it's done."
  > "There's an element of the normalization of deviance here"
- 관련 섹션: ①④⑥. 독자의 불안("다 안 읽는데 괜찮나")과 맞닿아 도입부에 좋다.

## 자료 3: Peter Steinberger의 agentic engineering 글들 [원문]
- 출처: https://steipete.me/posts/just-talk-to-it (블로그 소스 저장소 github.com/steipete/steipete.me 로 확인)
- 저자·날짜: Peter Steinberger, 2025-06-15 / 2025-07-01 / 2025-10-14
- 신뢰성: 상(용례의 1차 자료, 방법론은 개인 경험)
- 핵심 주장: Karpathy보다 먼저 이 용어를 꾸준히 썼다. 복잡한 장치보다 에이전트와 직접 대화하는 단순한 방식을 권해, 하네스를 두껍게 쌓는 흐름의 반론으로도 쓸 수 있다.
- 인용 가능한 구절:
  > "Agentic engineering, as I prefer to say, requires even more clear thinking."
  > "Agentic engineering has become so good that it now writes pretty much 100% of my code."
- 관련 섹션: ①②

## 자료 4: Harness engineering을 퍼뜨린 글 세 편 [요약만]
- 출처: https://mitchellh.com/writing/my-ai-adoption-journey (Mitchell Hashimoto, 2026-02-05 무렵) / https://openai.com/index/harness-engineering/ (Ryan Lopopolo, 2026-02-11) / martinfowler.com의 "Harness engineering for coding agent users" (Birgitta Böckeler, 2026-04, 검색 결과마다 URL이 달라 확정하지 못함)
- 신뢰성: 저자 신뢰도는 상, 확인 수준은 낮음(세 편 모두 본문 미열람)
- 핵심 주장(의역): Hashimoto는 에이전트가 실수할 때마다 같은 실수를 다시 못 하도록 환경을 고치는 일로 설명한다. OpenAI는 사람이 직접 쓴 코드가 없는 제품을 만들며 사람의 일이 환경·의도·피드백 루프 설계로 옮겨 갔다고 한다. Böckeler는 하네스를 미리 이끄는 가이드(feedforward)와 사후에 잡는 센서(feedback)로 나눈다.
- 인용 가능한 구절: 없음(원문 미확인)
- 관련 섹션: ①③⑥

---

# B. Anthropic 1차 자료

> 과제가 1차 자료를 요구해 '한 사이트 최대 2건' 원칙을 넘겼다. 만든 회사의 글이므로 제품에 유리한 서술일 수 있다는 점을 본문에서 밝히는 것이 좋다. 엔지니어링 글은 현재 anthropic.com/research/ 아래로 옮겨져 있다.

## 자료 5: Effective context engineering for AI agents [원문]
- 출처: https://www.anthropic.com/engineering/effective-context-engineering-for-ai-agents
- 저자·날짜: Prithvi Rajasekaran, Ethan Dixon, Carly Ryan, Jeremy Hadfield, 2025-09-29
- 신뢰성: 최상
- 핵심 주장: 컨텍스트는 유한한 자원이며 길어질수록 정확도가 떨어진다(context rot). 신호가 강한 최소한의 토큰을 고르는 것이 목표다. 장기 작업에는 압축(compaction), 구조화된 메모, 서브에이전트를 쓴다.
- 인용 가능한 구절:
  > "good context engineering means finding the smallest possible set of high-signal tokens that maximize the likelihood of some desired outcome"
  > "we view context engineering as the natural progression of prompt engineering"
- 시점 주의: Claude Code 최신 모범 사례(2026-12-31 확인)는 1M 토큰 창과 자동 압축이 보편화되어 '컨텍스트 창이 가장 큰 제약'이라는 조언이 낡았다고 적는다. 컨텍스트를 깔끔히 유지할 이유는 남지만 근거는 바뀌었다(자료 9).
- 관련 섹션: ①②③

## 자료 6: Effective harnesses for long-running agents [원문]
- 출처: https://www.anthropic.com/engineering/effective-harnesses-for-long-running-agents
- 저자·날짜: Justin Young, 2025-11-26
- 신뢰성: 최상
- 핵심 주장: 새 세션은 앞 세션을 기억하지 못한다. 초기화 에이전트가 `init.sh`, `claude-progress.txt`, 기능 목록, 첫 커밋을 만들고, 이후 코딩 에이전트가 한 번에 기능 하나씩 진행한다. 기능 목록(200개 이상, 처음엔 모두 `passes: false`)은 JSON으로 두었는데, 모델이 Markdown보다 함부로 고치는 일이 적었기 때문이다. 조기 완료 선언은 브라우저로 끝까지 확인하게 해 줄였다.
- 인용 가능한 구절:
  > "each new session begins with no memory of what came before"
- 관련 섹션: ③⑤

## 자료 7: Harness design for long-running application development [원문]
- 출처: https://www.anthropic.com/engineering/harness-design-long-running-apps
- 저자·날짜: Prithvi Rajasekaran, 2026-03-24
- 신뢰성: 최상(다만 수치는 단일 사례)
- 핵심 주장: 만드는 에이전트와 평가하는 에이전트를 나누는 것이 강한 지렛대다. planner–generator–evaluator 구조에서 구현 전에 '완료의 정의'를 합의한다(sprint contract). 평가자도 저절로 잘하지 않으므로 로그를 읽고 사람 판단과 어긋난 곳을 찾아 프롬프트를 고치는 일을 반복한다.
- 수치: 같은 요청(레트로 게임 메이커, Opus 4.5)에서 단독 실행은 20분·$9, 전체 하네스는 6시간·$200. 비용이 20배 넘게 들었고, 결과 품질 차이는 저자의 관찰이다.
- 인용 가능한 구절:
  > "When asked to evaluate work they've produced, agents tend to respond by confidently praising the work—even when, to a human observer, the quality is obviously mediocre."
  > "Out of the box, Claude is a poor QA agent."
  > "every component in a harness encodes an assumption about what the model can't do on its own"
- 관련 섹션: ③④. 마지막 인용은 '하네스는 덜어내는 대상이기도 하다'는 논지의 근거다.

## 자료 8: Building effective agents / 멀티에이전트 리서치 시스템 [원문]
- 출처: https://www.anthropic.com/engineering/building-effective-agents , https://www.anthropic.com/engineering/multi-agent-research-system
- 저자·날짜: Erik S., Barry Zhang, 2024-12-19 / Anthropic, 2025-06-13. **구버전 정보일 수 있음**(모델·수치는 당시 기준, 구분 자체는 지금도 널리 쓰임)
- 신뢰성: 최상
- 핵심 주장: 정해진 코드 경로를 따르면 워크플로, 모델이 스스로 과정을 정하면 에이전트다. 가장 단순한 방법에서 시작한다. 멀티에이전트는 넓은 탐색에는 강하지만 비싸고, 코딩은 병렬화할 여지가 적다.
- 수치: Opus 4 리드 + Sonnet 4 서브 구성이 단일 Opus 4보다 사내 리서치 eval에서 90.2% 높은 성능. 채팅 대비 토큰은 에이전트가 약 4배, 멀티에이전트가 약 15배. 약 20개 질의로 eval을 시작했다.
- 인용 가능한 구절:
  > "Workflows are systems where LLMs and tools are orchestrated through predefined code paths."
  > "we recommend finding the simplest solution possible, and only increasing complexity when needed"
- 관련 섹션: ④⑤

## 자료 9: Best practices for Claude Code (한국어판 있음) [원문]
- 출처: https://code.claude.com/docs/en/best-practices , https://code.claude.com/docs/ko/best-practices
- 저자·날짜: Anthropic 공식 문서, 2026-12-31 확인
- 신뢰성: 최상
- 핵심 주장: 지시는 모델이 읽는 비결정론적인 것과 하네스가 반드시 실행하는 결정론적인 것으로 나뉜다. Claude에게 통과/실패가 나오는 확인 수단을 주는 것이 가장 효과적이다. 검증 강도는 프롬프트 → `/goal` → Stop 훅 → 작성하지 않은 쪽의 리뷰 순으로 올린다. 무인 실행 전에는 완료 조건, 자기 확인 수단, 접근 범위, 중단 조건, 최종 승인자를 점검한다.
- 인용 가능한 구절:
  > "비결정론적: 지시를 작성하면 Claude(모델)가 이를 읽습니다."
  > "결정론적: 지시를 구성하면 Claude Code(하네스)가 이를 *반드시* 실행합니다."
  > "Give Claude something it can run that comes back pass or fail."
  > "A reviewer that's asked to find problems will always find *something*."
- 낡은 조언 목록(같은 문서): IMPORTANT·대문자 강조, `think harder` 같은 문구, 같은 일을 서브에이전트에 넘기면 답이 좋아진다는 믿음, CLAUDE.md에 디렉터리 구조 적기. 독자가 옛 블로그에서 본 조언을 바로잡는 상자글로 좋다.
- 관련 섹션: ②③④

## 자료 10: Building a C compiler with a team of parallel Claudes [원문]
- 출처: https://www.anthropic.com/engineering/building-c-compiler
- 저자·날짜: Anthropic, 2026-02-05
- 신뢰성: 최상(사례 1건)
- 핵심 주장: 에이전트 16개가 약 2,000세션, 약 $20,000로 10만 줄 규모의 Rust 기반 C 컴파일러를 만들었다. 사람의 일은 대부분 검증기와 환경 설계였다. 테스트 출력은 짧게, 오류는 `ERROR`로 grep되게, 빠른 표본 실행 옵션을 두었다.
- 인용 가능한 구절:
  > "it's important that the task verifier is nearly perfect, otherwise Claude will solve the wrong problem."
- 관련 섹션: ③④⑥

---

# C. 평가와 검증 (가장 비중 있는 부분)

## 자료 11: Demystifying evals for AI agents [원문]
- 출처: https://www.anthropic.com/engineering/demystifying-evals-for-ai-agents
- 저자·날짜: Mikaela Grace, Jeremy Hadfield, Rodrigo Olivares, Jiri De Jonghe, 2026-01-09
- 신뢰성: 최상. **평가 장의 뼈대로 추천**
- 핵심 주장: 에이전트 eval은 모델과 하네스를 함께 평가한다. 실제 실패에서 뽑은 20~50개 과제로 일찍 시작한다. 경로보다 결과를 채점하고, 모델 채점기는 사람 판단에 맞춰 보정하며, 전사(transcript)를 직접 읽는다.
- 용어 표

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
- 인용 가능한 구절:
  > "20-50 simple tasks drawn from real failures is a great start"
  > "A good task is one where two domain experts would independently reach the same pass/fail verdict."
  > "it's often better to grade what the agent produced, not the path it took."
  > "You won't know if your graders are working well unless you read the transcripts and grades from many trials."
- 사례: CORE-Bench에서 Opus 4.5 점수가 42%였으나 채점 오류를 고치고 스캐폴드 제약을 풀자 95%가 되었다. '점수가 낮으면 먼저 시험지를 의심하라'의 근거다.
- 관련 섹션: ④⑤

## 자료 12: validate-evaluator — LLM 심판 보정 절차 [원문]
- 출처: https://github.com/hamelsmu/evals-skills (skills/validate-evaluator/SKILL.md)
- 저자·날짜: Hamel Husain, 작성일 미확인(2026-12-31 열람)
- 신뢰성: 상(eval 실무 교육으로 알려진 저자의 공개 절차)
- 핵심 주장: LLM 심판도 분류기이므로 사람 라벨로 검증한다. 사람 라벨 약 100건(통과·실패 반반)을 train 10~20%, dev 40~45%, test 40~45%로 나누고, dev로 프롬프트를 고친 뒤 test는 한 번만 쓴다.
- 지표: TPR은 사람이 통과라 한 것 중 심판도 통과라 한 비율, TNR은 사람이 실패라 한 것 중 심판도 실패라 한 비율. 목표는 둘 다 90% 초과, 최소선은 80%.
- 보정식(Rogan–Gladen): `보정된 통과율 = (관측 통과율 + TNR − 1) / (TPR + TNR − 1)`. 원문 예: TPR 0.92, TNR 0.88, 500건 중 400건 통과(0.80)이면 보정값은 0.85.
- 인용 가능한 구절:
  > "Use TPR/TNR, not Precision/Recall or raw accuracy."
  > "Assuming judges "just work" without validation."
- 집필 메모: 실패가 드문 데이터에서는 무조건 '통과'라고 답하는 심판도 정확도가 높다. 이 함정을 숫자 예제로 보이면 TPR/TNR이 필요한 이유가 바로 드러난다. 심판 모델은 별칭이 아니라 고정 버전으로 지정한다.
- 관련 섹션: ④

## 자료 13: Quantifying infrastructure noise in agentic coding evals [원문]
- 출처: https://www.anthropic.com/engineering/infrastructure-noise
- 저자·날짜: Gian Segato, 2026-02-05
- 신뢰성: 최상
- 핵심 주장: 에이전트 eval은 실행 환경도 시험의 일부다. Terminal-Bench 2.0에서 자원 설정 차이만으로 점수가 6%p 벌어졌다(p<0.01). 자원을 넉넉히 주면 인프라 오류가 5.8%에서 0.5%로 줄었다.
- 인용 가능한 구절:
  > "leaderboard differences below 3 percentage points deserve skepticism until the eval configuration is documented and matched."
- 관련 섹션: ④

## 자료 14: An update on recent Claude Code quality reports [원문]
- 출처: https://www.anthropic.com/engineering/april-23-postmortem
- 저자·날짜: Anthropic, 2026-04-23
- 신뢰성: 최상(만든 회사가 공개한 장애 회고)
- 핵심 주장: 품질 저하의 원인은 셋이었다. 기본 effort 하향(3/4, 4/7 되돌림), thinking 캐시 버그(3/26, 4/10 v2.1.101에서 수정), 장황함을 줄이는 시스템 프롬프트(4/16, 4/20 v2.1.116에서 되돌림). 더 넓은 eval을 돌리고서야 3% 하락이 보였다. 이후 시스템 프롬프트 변경마다 모델별 eval, 요소별 제거 실험, 관찰 기간, 점진 배포를 적용하기로 했다.
- 인용 가능한 구절:
  > "The changes it introduced made it past multiple human and automated code reviews, as well as unit tests, end-to-end tests, automated verification, and dogfooding."
- 관련 섹션: ④⑤. **프롬프트 한 줄도 배포이며 회귀 eval 대상**이라는 이야기를 여는 사례로 강력하다.

## 자료 15: Claude Code auto mode [원문]
- 출처: https://www.anthropic.com/engineering/claude-code-auto-mode
- 저자·날짜: Anthropic, 2026-03-25
- 신뢰성: 최상
- 핵심 주장: 사용자는 권한 확인의 93%를 승인했다. 확인이 많을수록 읽지 않게 된다. 분류기로 대신하되, 실제로 선을 넘은 행동의 17%를 놓친다고 공개했다(정상 행동을 막는 비율은 0.4%).
- 인용 가능한 구절:
  > "The 17% false-negative rate on real overeager actions is the honest number."
  > "It is not a drop-in replacement for careful human review on high-stakes infrastructure."
- 관련 섹션: ③④. '사람을 끼워 넣으면 안전하다'는 통념의 반례이자, 오탐과 누락을 나눠 말하는 좋은 본보기다.

## 자료 16: 코드가 동작함을 증명하라 — Willison의 검증 글 모음 [원문]
- 출처: https://simonwillison.net/2025/Dec/18/code-proven-to-work/ 및 Agentic Engineering Patterns 가이드의 red/green TDD(2026-02-23), first run the tests(02-24), anti-patterns(03-04), agentic manual testing(03-06)
- 저자·날짜: Simon Willison, 2025-12 ~ 2026-03
- 신뢰성: 상
- 핵심 주장: 개발자의 일은 동작이 증명된 코드를 내놓는 것이며, 수동 확인과 자동 테스트가 모두 필요하다. 테스트는 구현 전에 실패하는 것을 확인해야 의미가 있다. 직접 검토하지 않은 코드를 PR로 올려 동료에게 떠넘기지 않는다.
- 인용 가능한 구절:
  > "Your job is to deliver code you have proven to work"
  > "That test should fail if you revert the implementation."
  > "Don't file pull requests with code you haven't reviewed yourself."
  > "Just because code passes tests doesn't mean it works as intended."
  > "A computer can never be held accountable. That's your job as the human in the loop."
- 관련 섹션: ②④⑥

## 자료 17: Google Engineering Practices — 코드 리뷰 [원문]
- 출처: https://github.com/google/eng-practices (review/reviewer/standard.md, review/developer/small-cls.md)
- 저자·날짜: Google, 고전 레퍼런스(AI 이전 문서)
- 신뢰성: 최상
- 핵심 주장: 완벽하지 않아도 코드 전체의 건강을 분명히 높이면 승인한다. 작은 변경은 빠르고 꼼꼼하게 리뷰되고 되돌리기 쉽다. 에이전트가 큰 diff를 순식간에 만드는 지금 더 중요해진 원칙이다(뒤 문장은 조사자 해석).
- 인용 가능한 구절:
  > "there is no such thing as "perfect" code—there is only _better_ code."
- 관련 섹션: ④

## 자료 18: Claude Code의 리뷰·평가 도구 [원문]
- 출처: https://code.claude.com/docs/en/code-review-local , /code-review , /goal , /plugin-evals , /eval-builder (모두 code.claude.com/docs/en/ 아래)
- 저자·날짜: Anthropic 공식 문서, 2026-12-31 확인
- 신뢰성: 최상
- 핵심 주장:
  - `/code-review`는 대화를 본 적 없는 새 서브에이전트가 diff를 본다. `low`~`max` 수준, `--fix`, `--comment`를 지원하고 루트의 `REVIEW.md`로 기준을 준다(v2.1.333 이상).
  - `/goal`은 매 턴 뒤 별도 모델이 조건 충족을 판정한다. **판정 모델은 명령을 실행하지 않고 대화에 드러난 것만 본다.** 테스트 출력이 대화에 남게 해야 한다.
  - `claude plugin eval`(v2.1.269 이상)은 케이스마다 기본 3회 돌리고, 플러그인이 있을 때와 없을 때를 비교한다. 스킬의 회귀 eval로 쓸 수 있다.
  - `/eval-builder`(공개 베타, v2.1.346 이상)는 과거 버그 PR로 코드 리뷰의 재현율과 소음을 잰다. 버그 PR 20개 이상과 같은 수의 정상 PR을 권한다.
- 인용 가능한 구절:
  > "One run of a non-deterministic agent tells you little"
  > "A review with no findings doesn't mean your code is error-free or secure."
- 관련 섹션: ③④

## 자료 19: 성공 기준 정의와 평가 구축 (한국어 공식 문서) [원문]
- 출처: https://platform.claude.com/docs/ko/test-and-evaluate/develop-tests
- 저자·날짜: Anthropic 공식 문서, 2026-12-31 확인
- 신뢰성: 최상
- 핵심 주장: 먼저 측정 가능한 성공 기준을 세우고 eval을 만든다. 채점은 코드, 사람, LLM 중 가장 빠르고 믿을 만하며 확장되는 것을 고른다. LLM 채점은 상세한 루브릭과 좁은 답 형식을 주고, 점수 전에 추론하게 한다.
- 인용 가능한 구절:
  > "먼저 신뢰성을 테스트한 후 확장하세요."
  > "신호가 약간 낮은 자동 채점으로 더 많은 질문을 평가하는 것이, 고품질의 사람이 직접 채점하는 평가로 더 적은 질문을 평가하는 것보다 낫습니다."
- **상충 주의**: 여기서는 양을 우선하라고 하지만 자료 11은 20~50개로 시작하라고 한다. 처음에는 실패에서 뽑은 소수로 시작하고, 믿을 만한 자동 채점기가 생기면 양을 늘린다고 풀면 모순이 없다(조사자 해석).
- 관련 섹션: ④

## 자료 20: 2025 DORA 보고서 발표 [원문: 발표 글만]
- 출처: https://cloud.google.com/blog/products/ai-machine-learning/announcing-the-2025-dora-report
- 저자·날짜: Google Cloud, 2025-09-23. 2026년판은 검색에서 찾지 못했다
- 신뢰성: 최상(보고서 본문은 미열람)
- 핵심 주장: 약 5,000명 설문에서 90%가 업무에 AI를 쓰고 80% 넘게 생산성이 올랐다고 답했지만, 30%는 AI가 만든 코드를 거의 또는 전혀 믿지 않는다. 자동 테스트와 빠른 피드백 같은 통제가 약하면 변경량 증가가 불안정으로 이어진다. 생산성은 체감 응답이며 측정값이 아니다.
- 인용 가능한 구절:
  > "AI doesn't fix a team; it amplifies what's already there."
- 관련 섹션: ④⑥

---

# D. 에이전트 시스템 구축 보충

## 자료 21: Writing effective tools for agents [원문]
- 출처: https://www.anthropic.com/engineering/writing-tools-for-agents
- 저자·날짜: Anthropic, 2025-09-11
- 신뢰성: 최상
- 핵심 주장: 도구는 API를 그대로 감싸기보다 에이전트의 작업 단위에 맞춰 적게, 신중하게 만든다. 도구도 eval로 개선하고, 과적합을 막기 위해 따로 떼어 둔 시험 묶음으로 확인한다. 지나치게 엄격한 검증기는 표현만 다른 정답을 떨어뜨린다.
- 인용 가능한 구절: 의역으로만 사용
- 관련 섹션: ④⑤

## 자료 22: 12-Factor Agents [원문: README]
- 출처: https://github.com/humanlayer/12-factor-agents
- 저자·날짜: HumanLayer(Dex Horthy), 2025. **구버전 정보일 수 있음**
- 신뢰성: 상
- 핵심 주장: 운영에 쓰는 LLM 애플리케이션의 원칙 12개. 백엔드 개발자에게 익숙한 언어로 되어 있다. 예: 프롬프트·컨텍스트·제어 흐름을 직접 소유하기(2, 3, 8), 실행 상태와 비즈니스 상태 합치기(5), 작고 초점이 분명한 에이전트(10), 상태 없는 리듀서로 만들기(12).
- 인용 가능한 구절:
  > "Own your context window"
  > "Make your agent a stateless reducer"
- 관련 섹션: ⑤

---

# E. 한국어 자료

## 자료 23: carve-harness 하네스 엔지니어링 강좌 [원문]
- 출처: https://github.com/claude-code-expert/carve-harness/blob/main/HARNESS_GUIDE.md
- 저자·날짜: claude-code-expert(GitHub), 문서 속 실행 로그는 2026-07-09
- 신뢰성: 중(개인 저장소. 원리는 공식 문서와 맞지만 외부 검증은 없음)
- 핵심 주장: 에이전트의 실패를 규칙 위반, 미검증 완료 선언, 상태 소실로 나누고 제약·피드백·상태의 세 기둥으로 막는다. 차단 훅 → 완료 게이트 → 관측 → 상태 → 자가감사 순으로 쌓는다. 훅은 Claude Code에서만 동작하므로 pre-commit을 두 번째 방어선으로 둔다.
- 인용 가능한 구절:
  > "**프롬프트(CLAUDE.md)는 설득이고, 훅은 강제다.** 설득은 확률을 높이고, 강제는 확률을 1로 만든다."
- 주의: "확률을 1로 만든다"는 과장이다. 같은 문서도 Bash 간접 쓰기를 모두 잡지는 못한다고 적었고, 공식 문서도 `Bash(git push *)` 거부 규칙이 `git -C . push`를 못 잡는다고 밝힌다.
- 관련 섹션: ③④

## 자료 24: 국내 개발자가 공개한 하네스 [원문: README]
- 출처: https://github.com/revfactory/harness (README_KO, v2.2.0), https://github.com/fusion0207/ju-harness-public (2026-12-29 갱신), https://github.com/TunaLee/harness-engineering (강의 자료)
- 신뢰성: 중(만든 이의 자기 설명)
- 핵심 주장: revfactory/harness는 한 문장 요청으로 에이전트 팀과 스킬을 만들어 주는 플러그인이며, v2에서 모든 에이전트를 opus로 고정하던 방식을 버리고 업무별로 모델을 고르게 했다. ju-harness-public은 역할 파일 75개, 훅 15개 규모의 조직형 하네스다. 하네스가 어디까지 커질 수 있는지 보여 주는 사례이며 효과가 입증된 것은 아니다.
- 인용 가능한 구절:
  > "규칙은 문서로만 두지 않고 **집행 훅**이 강제한다."
- 관련 섹션: ③⑤

## 자료 25: 토스 — Skill 품질 관리를 위한 Rubric 설계와 시스템 구현 [요약만]
- 출처: https://toss.tech/article/skill-quality-rubric
- 저자·날짜: 토스 기술 블로그, 날짜 미확인
- 신뢰성: 상(확인 수준은 낮음)
- 핵심 주장(의역): Skill 평가 30개 항목을 규칙 검사 17개와 모델 검사 13개로 나눈다. 값싼 규칙 검사를 먼저 돌리고 통과한 것만 LLM이 판정한다. 안전 항목은 오탐을 감수하고 누락을 줄이는 쪽으로 맞춘다. 로컬과 PR이 같은 스크립트와 루브릭을 쓴다.
- 관련 섹션: ③④. **'결정적 검사 먼저, LLM 판정은 나중'의 국내 실무 사례로 원문 확인 1순위**

## 자료 26: 카카오 — LLM as a Judge를 활용한 CodeBuddy 성능 평가 [요약만]
- 출처: https://tech.kakao.com/posts/690
- 저자·날짜: 카카오 기술 블로그, 2025년 초로 추정(검색 요약의 경과일로 계산). **구버전 정보일 수 있음**
- 신뢰성: 상(확인 수준은 낮음)
- 핵심 주장(의역): 코드 리뷰 봇을 쌍대 비교로 평가하며 심판의 자기 선호와 위치 편향을 점검했다. 개선 과업에서 위치 편향이 최대 28%p까지 나타났다고 한다.
- 관련 섹션: ④

## 자료 27: 카카오페이 — PR을 더 느리게 만들기 위한 고민 [요약만]
- 출처: https://tech.kakaopay.com/post/kakaopayins-slow-pr-fast-dev/
- 저자·날짜: 카카오페이 기술 블로그, 날짜 미확인
- 신뢰성: 상(확인 수준은 낮음)
- 핵심 주장(의역): AI 리뷰어 '조르깃'의 코멘트 188건 가운데 30건(16%)이 코드 수정으로 이어졌고 127건(68%)은 응답 없이 지나갔다. 리뷰가 품질 게이트가 아니라 형식적 절차가 되었다는 문제의식에서 출발한다.
- 관련 섹션: ④⑥. AI 리뷰 도입만으로 끝나지 않는다는 근거. 같은 블로그의 2026-12-14 글 「AI 산출물을 믿어도 되게 만드는 법 - 품질 게이트와 거버넌스 엔지니어링」도 제목·날짜만 확인했다.

## 자료 28: 국내 기업의 하네스 도입기 [요약만]
- 출처: https://techblog.woowahan.com/26177/ (우아한형제들, 하네스 엔지니어링으로 팀 맞춤형 AI 환경 구축하기) / https://toss.tech/article/harness-for-team-productivity (토스, Software 3.0 시대, Harness를 통한 조직 생산성 저점 높이기)
- 신뢰성: 상(확인 수준은 낮음)
- 핵심 주장(의역): 우아한형제들은 팀 맥락을 하네스에 담아 첫 요청에서 원하는 결과를 얻는 비율이 높아지고 반복 수정이 줄었다고 한다. 토스는 개인의 AI 활용 격차를 줄여 조직 생산성의 하한을 올리는 수단으로 하네스를 본다.
- 관련 섹션: ③⑥

## 자료 29: GeekNews — 하네스를 덜어내자는 논의 [요약만]
- 출처: https://news.hada.io/topic?id=33842 (HarnessTax) , https://news.hada.io/topic?id=38526 (1년간 깎아온 하네스를 버리며 알게 된 것)
- 신뢰성: 중(개인 실험을 소개한 글)
- 핵심 주장(의역): 하네스에 따라 토큰 비용이 최대 5배 차이 나는데 성공률은 비슷했다는 측정과, 48,000줄 하네스를 683줄로 줄인 경험담이다.
- 관련 섹션: ③. 자료 7의 '구성 요소는 가정을 담는다'와 짝지어 반론으로 쓴다.

---

# F. 평가·검증 종합 메모 (집필용, 조사자 정리)

자료 11~20을 독자의 작업 순서로 다시 묶었다. 순서는 조사자의 제안이다.

1. **완료를 정의한다.** 두 사람이 따로 봐도 같은 판정을 내릴 문장으로 쓴다(자료 11).
2. **기계가 확인하게 한다.** 테스트·타입 검사·린트처럼 통과/실패가 나오는 명령을 준다. 새 테스트는 먼저 실패하는지 본다(자료 9, 16).
3. **증거를 받는다.** "통과했습니다" 대신 명령과 출력을 요구한다(자료 9).
4. **예외가 없어야 하는 것은 훅과 권한으로 옮긴다**(자료 9, 23).
5. **만든 쪽과 평가하는 쪽을 나눈다.** 단, 평가자도 늘 무언가를 찾아내므로 정확성과 요구사항에 걸리는 지적만 받는다(자료 7, 9).
6. **실패를 모아 eval로 만든다.** 고친 버그 하나가 회귀 과제 하나가 된다. 20~50개면 시작할 수 있다(자료 11).
7. **결정적 채점을 먼저, LLM 채점은 나중에.** LLM 심판은 사람 라벨로 TPR/TNR을 재고 쓴다(자료 12, 19, 25).
8. **여러 번 돌리고 환경을 고정한다.** 한 번의 성공과 작은 점수 차이를 믿지 않는다(자료 11, 13, 18).
9. **프롬프트·모델·스킬이 바뀌면 회귀 eval을 돌린다**(자료 14).
10. **운영에서 관측하고 다시 6으로 간다**(자료 11, 14).

검증 수단별로 놓치는 것

| 수단 | 잘 잡는 것 | 놓치는 것 | 근거 |
|---|---|---|---|
| 자동 테스트 | 정해 둔 동작의 회귀 | 테스트에 없는 요구, 잘못 쓴 테스트 | 16 |
| 자기 평가 | 거의 없음 | 자기 결과를 후하게 봄 | 7 |
| 독립 에이전트 리뷰 | 작성자가 놓친 결함 | 지적이 없어도 안전하다는 뜻은 아님 | 9, 18 |
| LLM 심판 | 형식·품질 같은 열린 기준 | 위치 편향, 자기 선호, 보정 안 된 오류 | 12, 26 |
| 사람 승인 | 맥락과 책임 | 피로(승인율 93%), 무응답(68%) | 15, 27 |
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

---

## 예제용 기준표

모든 행의 확인일은 2026-12-31이다. 문서 URL은 `https://code.claude.com/docs/en/` 뒤 경로로 줄여 적었다.

### 버전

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

### 설정과 명령

| 항목 | 핵심 설정·시그니처 | 출처 |
|---|---|---|
| 설치 | `curl -fsSL https://claude.ai/install.sh \| bash` 또는 `brew install --cask claude-code` | /quickstart |
| CLAUDE.md 위치 | `~/.claude/CLAUDE.md`, `./CLAUDE.md` 또는 `./.claude/CLAUDE.md`, `./CLAUDE.local.md`. 덮어쓰지 않고 이어 붙인다. 하위 폴더 것은 그 폴더를 다룰 때 읽는다 | /memory |
| CLAUDE.md 작성 | 200줄 미만 권장. `@경로` 가져오기는 최대 4단계. `/init`으로 초안 | /memory |
| 경로별 규칙 | `.claude/rules/*.md`, frontmatter는 `paths` | /memory |
| AGENTS.md | CLAUDE.md와 CLAUDE.local.md가 없을 때 읽는다(v2.1.277 이상) | /memory |
| Skill | `.claude/skills/<이름>/SKILL.md`. 필드는 모두 선택이고 `description` 권장. 주요 필드: `name`, `description`, `when_to_use`, `argument-hint`, `arguments`, `disable-model-invocation`, `user-invocable`, `allowed-tools`, `disallowed-tools`, `model`, `effort`, `context: fork`, `agent`, `hooks`, `paths` | /skills |
| Skill 본문 치환 | `$ARGUMENTS`, `$0`, `${CLAUDE_SKILL_DIR}`, `` !`명령` `` | /skills |
| 서브에이전트 | `.claude/agents/<이름>.md`. 필수 `name`, `description`. 선택 `tools`, `disallowedTools`, `model`, `permissionMode`, `maxTurns`, `skills`, `mcpServers`, `hooks`, `memory`, `background`, `effort`, `isolation: worktree`, `color` | /sub-agents |
| 설정 우선순위 | managed > 명령행 `--settings` > `.claude/settings.local.json` > `.claude/settings.json` > `~/.claude/settings.json`. `permissions.allow` 같은 목록은 합쳐진다 | /settings |
| 권한 | `permissions.allow` / `ask` / `deny`. **deny → ask → allow** 순으로 평가하며 더 구체적인 규칙이 이기지 않는다 | /permissions |
| 권한 모드 | `default`, `acceptEdits`, `plan`, `auto`, `dontAsk`, `bypassPermissions`. deny는 모든 모드에서 유효 | /permission-modes |
| Hook 이벤트(주요) | `SessionStart`, `UserPromptSubmit`, `PreToolUse`, `PermissionRequest`, `PostToolUse`, `PostToolUseFailure`, `SubagentStop`, `Stop`, `PreCompact`, `SessionEnd` 등. 전체는 30종이 넘는다 | /hooks |
| Hook 종류 | `command`, `http`, `mcp_tool`, `prompt`, `agent`(실험적). 기본 제한 시간은 앞의 셋이 600초, prompt 30초, agent 60초 | /hooks |
| Hook 종료 코드 | 0 성공, **2 차단**, 그 외는 차단하지 않는 오류. `PostToolUse`는 이미 실행된 뒤라 막지 못한다 | /hooks |
| Stop 훅 | 연속 8회까지만 되돌려 보낸다(`CLAUDE_CODE_STOP_HOOK_BLOCK_CAP`). 입력의 `stop_hook_active`로 재진입 확인 | /hooks |
| headless | `claude -p "..."`에 `--output-format text\|json\|stream-json`, `--json-schema`, `--allowedTools`, `--disallowedTools`, `--permission-mode`, `--max-turns`, `--max-budget-usd`, `--append-system-prompt`, `--model`, `--effort`, `--resume` | /headless , /cli-reference |
| `--bare` | 훅·스킬·MCP·CLAUDE.md 자동 탐색을 생략. claude.ai 로그인을 쓰지 않으므로 `ANTHROPIC_API_KEY` 등이 필요 | /headless , /best-practices |
| MCP 추가 | `claude mcp add --transport http <이름> <url>`, `claude mcp add --env KEY=값 --transport stdio <이름> -- <명령>`. 범위 `--scope local\|project\|user`, 프로젝트 공유는 `.mcp.json` | /mcp |
| GitHub Actions | `anthropics/claude-code-action@v1`, 입력 `prompt`, `claude_args`, `anthropic_api_key` | /github-actions |
| 관측 | `CLAUDE_CODE_ENABLE_TELEMETRY=1`, `OTEL_METRICS_EXPORTER=otlp`, `OTEL_LOGS_EXPORTER=otlp`, `OTEL_EXPORTER_OTLP_ENDPOINT`. 지표 `claude_code.cost.usage`, `claude_code.token.usage`, `claude_code.code_edit_tool.decision` 등 | /monitoring-usage |
| Agent SDK 설치 | `pip install claude-agent-sdk` / `npm install @anthropic-ai/claude-agent-sdk` | /agent-sdk/quickstart |
| Agent SDK 진입점 | `query(*, prompt, options: ClaudeAgentOptions \| None = None, transport=None) -> AsyncIterator[Message]` | /agent-sdk/python |
| `ClaudeAgentOptions` 주요 필드 | `tools`, `allowed_tools`, `disallowed_tools`, `system_prompt`, `mcp_servers`, `permission_mode`, `max_turns`, `max_budget_usd`, `model`, `output_format`, `cwd`, `hooks`, `can_use_tool`, `agents`, `setting_sources`. **`allowed_tools`는 도구 제한이 아니라 자동 승인 목록** | /agent-sdk/python , /agent-sdk/permissions |
| 직접 만든 도구 | `@tool(name, description, input_schema)`와 `create_sdk_mcp_server(name, version, tools)`. 이름은 `mcp__<서버>__<도구>` | /agent-sdk/custom-tools |
| promptfoo LLM 채점 | `assert: [{type: llm-rubric, value: "기준"}]`. Claude Agent SDK 제공자 ID는 `anthropic:claude-agent-sdk` | github.com/promptfoo/promptfoo (site/docs) |

### 바로 쓸 예제 조각

공식 문서의 예를 바탕으로 줄이거나 합쳤다. **이 조사에서 실행해 보지는 않았으므로** 집필 때 돌려 봐야 한다.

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

### 옛 자료와 어긋나기 쉬운 것

- `anthropic.com/engineering/claude-code-best-practices`는 이제 공식 문서로 넘어간다. 옛 글의 조언 일부는 문서가 스스로 폐기했다(자료 9).
- 터미널·VS Code의 대화형 기본 권한 모드는 v2.1.283부터 `auto`다. "매번 물어본다"고 설명하는 글은 옛 정보다.
- MCP의 SSE 전송은 폐기 예정이므로 예제는 `http`로 쓴다.
- 훅에서 `exit 1`은 막지 못한다. 막으려면 `exit 2`다.

---

## 수집 한계

- **네트워크 제한**: 이 세션에서 karpathy.bearblog.dev, openai.com, mitchellh.com, toss.tech, tech.kakao.com, tech.kakaopay.com, techblog.woowahan.com, simonwillison.net, addyosmani.com, ibm.com 접속이 막혔다. Willison과 Steinberger 글은 저자의 공식 GitHub 저장소에서 원문을 확인했다. 나머지는 [요약만]이다.
- **원문 확인이 필요한 순서**: ① 토스 Rubric(자료 25) ② 카카오페이 PR(27) ③ 카카오 LLM 심판(26) ④ Karpathy의 2026-02-04 게시물과 https://karpathy.bearblog.dev/sequoia-ascent-2026/ ⑤ Hashimoto·OpenAI·Böckeler(4). 특히 25~27의 수치는 확인 전에 본문에 쓰지 않는다.
- **한국어 비율 미달**: 29건 중 한국어는 8건(공식 문서 한국어판 2건 포함)이다. 1차 자료가 대부분 영어인 데다 국내 블로그 본문이 막혔다.
- **출처 쏠림**: Anthropic 자료가 많다. 과제가 요구한 1차 자료이지만 다른 회사 관점은 부족하다. 논문과 커뮤니티 반응은 각 담당 조사로 보완해야 한다.
- **효과의 근거**: '하네스가 생산성을 몇 % 높인다'는 식의 통제된 비교는 찾지 못했다. 사례와 자기 보고가 대부분이다.
- **의도적 제외**: 출처가 불분명한 요약 블로그, 강의 홍보 글, 심판 모델 정확도를 다룬 논문(논문 조사 담당).
