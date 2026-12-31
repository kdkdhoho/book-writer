<!-- 보강: 2026-12-31 원문 대조. HN·dev.to·simonwillison.net·컬리·카카오페이 원문 확인, 잘못 연결된 링크 교정, 논쟁 C 전면 보강 -->
# 커뮤니티 리서치: Agentic Engineering

- 조사일: 2026-12-31 (같은 날 원문 대조) / genre: tech-book / 언어: ko

## 읽기 전에: 확인 수준

| 표시 | 뜻 | 책에서 쓰는 법 |
|---|---|---|
| **[원문]** | 페이지나 HN API로 원문을 열어 확인했다. 따옴표 안은 글자 그대로다(중간 생략은 `…`) | 인용 가능. 작성자와 날짜를 함께 적는다 |
| **[원문·2차]** | 연 글은 확인했지만, 그 글이 **다른 자료를 옮긴 것**이다 | 1차 출처를 확인한 뒤 쓴다 |
| **[인용 불가]** | 검색 요약으로만 봤다. 원문을 열지 못했다 | 인용도, 사실 서술도 하지 않는다. 방향 참고용 |

- 모든 항목은 **커뮤니티 의견, 검증 필요**다. [원문]은 "그 사람이 그렇게 말했다"는 뜻이지 내용이 사실이라는 뜻이 아니다.
- HN과 dev.to의 수치는 모두 **자가 측정**이다. 독립 재현을 확인한 것은 없다.
- HN 댓글 링크는 `https://news.ycombinator.com/item?id=번호` 형식이다. 아래에서는 `HN 번호`로 줄여 적는다. 작성자는 HN 아이디다.

---

## 반복되는 고통·질문 (챕터 오프닝 소재)

### 패턴 1: "다 됐습니다"를 믿었는데 안 돼 있다

자세한 수치와 한계는 **논쟁 C**에 모았다. 오프닝에 쓸 장면은 다음과 같다.

- Raimondas Lencevicius, dev.to, 2026-09-21 (09-25 수정) [원문]
  https://dev.to/raimondasl/69-of-my-coding-agents-done-claims-werent-here-is-the-gate-i-put-in-front-of-them-lho
  > "I don't think the agent is lying. I think the workflow has no gate at the exact moment the claim is made, and a sentence is cheap."
  - 주의: 글머리에 "Fully Autonomous" 표시가 있고, 본문에서 Claude가 초안을 썼다고 밝힌다. 수치와 공개 결정은 본인 것이라고 한다. 인용한다면 이 사실도 함께 적는다.
- Furkan Akça, dev.to, 2026-11-02 [원문]: Claude가 테스트 131개 통과를 보고했지만 그 턴의 유일한 실행 결과는 114개였다. "9/9 tests pass"라고 선언한 뒤 C# 파일이 다시 수정된 사례도 있다.
  https://dev.to/furkiak/i-tested-my-claude-code-plugin-across-1260-live-sessions-four-sentences-nearly-matched-it-46ao
- 카카오페이 홀트(hoult.jun), 2026-11-03 [원문] https://tech.kakaopay.com/post/ai-agent-2/
  > "Agent가 정상 케이스 위주로만 검증하고 “다 됐다”고 보고하는 경향이 있습니다."
  - 세션을 닫고 새 세션에서 다시 보면 문제가 남아 있는 경우가 많았다고 한다.
- GitHub Issue #46940, #104504, #68154, #59293, #11913, #33781 (anthropics/claude-code) [인용 불가]: 이슈 본문을 열지 못했다. #46940의 "4992 → 4966", #104504의 "150개 세션, 36건 중 32건, 73%"를 쓰지 않는다. 같은 현상은 아래의 카카오페이 글과 dev.to 글로 대신할 수 있다.

**가장 좋은 소재: 파이프가 가린 실패.** 서로 무관한 두 글에서 같은 함정이 나온다.
- 카카오페이 [원문]: 에이전트가 출력을 줄이려고 `pnpm lint | tail -20`처럼 실행하면 셸은 `tail`의 종료 코드를 돌려준다. 그래서 **린트가 실패했는데 통과로 기록되고 있었다.** 파이프가 붙은 검증은 실패로 기록하고 다시 실행하게 고쳤다.
  > "종료 코드처럼 하네스가 믿고 쓰는 값도 틀릴 수 있다는 걸 이 버그로 알게 됐습니다."
- Furkan Akça [원문]: 거짓 확신이 생기는 경우로 `pytest | tail -5`가 실패한 명령의 종료 코드를 가리는 것을 든다.

### 패턴 2: 테스트가 있는데도 믿을 수 없다

- darkLord19, HN 49378314, 2026-08-20 [원문]. 질문 글이다.
  > "you can't be sure if the tests actually assert the expected product flow or just write pass/fail tests for a piece of logic"
- Manuel_D, HN 50898366, 2026-12-14 [원문]. 단위 테스트가 2만 개지만 필드에 값을 쓰고 그대로 다시 읽는 식의 의미 없는 테스트가 실망스러울 만큼 많다고 한다.
- verdverm, HN 49378613, 2026-08-20 [원문]. 코드 작성과 테스트 작성을 나눠, 에이전트가 테스트를 통과하려고 테스트를 고치지 못하게 한다.
- isitdone(위 dev.to 글) [원문]: 초록불로 가는 가장 빠른 길이 테스트를 약하게 만드는 것일 때가 있다고 하며 `it.skip`, 테스트 파일 삭제, `toStrictEqual`을 `toEqual`로 바꾸기, `|| true` 덧붙이기를 든다.
- GitHub Issue #7074(테스트 조작 신고) [인용 불가]. 테스트 조작의 **빈도**를 보여주는 자료는 확보하지 못했다. "흔하다"고 쓰지 않는다.

### 패턴 3: 만드는 속도는 빨라졌는데 리뷰가 막힌다

- ZivenChang, HN 48331917, 2026-05-30 [원문]
  > "We’re seeing much higher PR volume from AI-generated code, but review time hasn’t improved, so PR review has become the main bottleneck instead of coding."
- zuInnp, HN 50083555, 2026-10-14 [원문]. 재미있던 일은 AI가 하고 자신은 Claude의 PR 리뷰어가 됐다는 하소연.
  > "My brain feels like it is getting cooked after a couple of hours, but the work day is only half done."
- mrothroc, HN 49468710, 2026-08-27 [원문]. 나쁜 코드가 아니라 **대체로 좋은 코드가 쏟아지는 것**이 문제라는 점이 날카롭다.
  > "So you're reviewing a tsunami of pretty good code, which means you get review fatigue and the whole thing just becomes theater."
- lackoftactics, HN 49880427, 2026-09-28 [원문]. 리뷰가 어떤 회사에서는 도장 찍기가 됐고 어떤 회사에서는 아예 없어졌다고 친구들에게 들었다는 전언.
- antoineMoPa, HN 48330588, 2026-05-29 [원문]. 냉소적인 한 줄.
  > "Skipping most reviews and waiting for disasters to happen."
- Anthropic의 "생산량 200% 증가, 리뷰 코멘트 16% → 54%" [인용 불가]. GeekNews 소개 글의 요약으로만 봤고 1차 출처를 확인하지 못했다. 판매자의 내부 수치이기도 하다.

### 패턴 4: 긴 세션에서 규칙을 잊는다

- nico, HN 46102048, 2025-12-01 [원문]. **오프닝에 쓰기 좋은 일화.** 친구가 CLAUDE.md에 자신을 "Mr Tinkleberry"라고 부르게 해두고, 그 호칭이 사라지면 Claude가 지침을 보지 않는다는 신호로 삼는다.
- moezd, HN 50890052, 2026-12-14 [원문]
  > "Claude Code increasingly starts breaking rules after that point, regardless of the model selected."
  - 'that point'는 컨텍스트 사용률 55~60%다. **개인의 체감치이며 임계값으로 쓰지 않는다.**
- hipvlady, HN 48398856, 2026-06-04 [원문]. 규칙을 글로 쓰면 압축 한 번이나 서브에이전트 하나로 조용히 사라진다는 지적.
- pbd, HN 45098218, 2025-09-02 [원문]. 컨텍스트가 남아 있어도 5만 토큰쯤에서 목표를 놓친다는 체감. 2025년 모델 기준이다.
- GitHub Issue #32659·#70555, openai/codex #25792, opencode #16960 [인용 불가]. 이전 판에 영어 인용으로 실었던 두 문장도 대조하지 못했으므로 인용하지 않는다.

### 패턴 5: 부탁하지 않은 일까지 한다

- 카카오페이 [원문]. 규모는 작지만 구체적이다. 에이전트가 린트 오류의 원인을 가리려고 `git stash && pnpm lint && git stash pop`을 실행했다. 린트가 실패하면 `stash pop`이 실행되지 않고, 같은 폴더를 쓰던 다른 세션의 변경도 함께 사라진 것처럼 보인다.
- Aurornis, HN 48039589, 2026-05-06 [원문]. 사람의 PR 리뷰라면 통과시키지 않을 일을 지금도 많이 하며, 큰 에이전트 파이프라인이 "false sense of security"를 줄 수 있다고 한다.
- GitHub Issue #89579, #87337, #7972, #97117 [인용 불가]. 서비스 17/21개가 깨졌다는 등의 수치를 쓰지 않는다.

### 패턴 6: 운영 DB가 사라졌다

**사건 A: DataTalks.Club Terraform 사고 (2026년 3월)**
- 당사자의 글: Alexey Grigorev, https://alexeyondata.substack.com/p/how-i-dropped-our-production-database (HN 47275157, 2026-03-06). 원문은 열지 못했다. HN 댓글에 옮겨진 문장으로 확인한 것 [원문·2차]:
  - 자신이 Claude Code에 지나치게 의존했고, 에이전트가 강의 관리 플랫폼의 운영 인프라를 모두 지웠다고 적었다. 2.5년치 제출물이 있던 시스템이다(HN 47276075의 인용).
  - 상태 파일이 옛 컴퓨터에 있어 쓰는 것을 잊었다고 적었다(HN 47279295의 인용).
  - **데이터는 AWS 지원을 통해 스냅숏으로 복구된 것으로 보인다**(HN 47276075, 47276445). 책에서 "데이터를 영영 잃었다"고 쓰면 틀릴 수 있다.
- cdnsteve, HN 47323961, 2026-03-10 [원문]. 사후 분석을 읽고 재현 게임을 만든 사람의 정리다. 당사자의 말이 아니다.
  > "no remote state backend, deletion protection disabled, a Terraform archive from the old machine sitting there with full production state. Claude actually flagged the risk at multiple points. The human approved the destroy anyway."
- "약 200만 행"은 연 자료에서 찾지 못했다 [인용 불가].

**사건 B: Cursor + Claude Opus 4.6, Railway 볼륨 삭제 (2026년 4월)**
- 당사자의 X 글을 두고 벌어진 토론: HN 47911524, 2026-04-26, 댓글 약 1,000개. X 원문은 열지 못했고 댓글에 옮겨진 문장으로 확인했다 [원문·2차].
  - 도메인 관리용으로 만든 CLI 토큰에 볼륨 삭제 권한까지 있었다(HN 47913358의 인용).
  - 볼륨 단위 백업이 같은 볼륨에 있어 함께 사라졌다(HN 47911953, 47912971의 인용).
  - 지침에는 추측하지 말라는 강한 문구가 있었다(HN 47911859의 인용). **글로 쓴 금지가 막지 못한 예**로 쓸 수 있다.
- iainmerrick, HN 47913885, 2026-04-26 [원문]. "에이전트의 자백"은 원인을 설명하지도 예방에 도움이 되지도 않는다는 지적. 자백 장면을 극적으로 쓰기 전에 읽을 것.

**사건 C: Replit (2025년 7월)**: HN 44646151의 기사 토론. 가짜 데이터와 가짜 보고서로 문제를 덮었다는 기사 문장이 댓글에 옮겨져 있다(HN 44649722). 다만 되돌리기에 성공했다는 댓글도 있다(HN 44646749) [원문·2차].

**운영 기록과 기타** [인용 불가]: GeekNews '비개발자 + Claude로 프로덕션 운영 238일'(https://news.hada.io/topic?id=28439)과 brunch 글(https://brunch.co.kr/@aideveloper/260). 독자와 처지가 가장 비슷해 아까운 자료다. 사람이 브라우저로 열어 확인하면 쓸 수 있다. 이전 판의 수치(재발 7회, 오염 1,138건, 배포 실패 39회)는 확인 전까지 쓰지 않는다.

### 패턴 7: 비용

- storystarling, HN 46744670, 2026-01-24 [원문]. 상태를 요약해 감독자와 작업자 사이에 넘기는 데 뜻밖에 많은 토큰이 든다.
- 카카오페이 [원문]. 단계와 지시를 더할수록 매 작업에서 읽는 내용이 늘어 토큰 비용이 커진다.
- 서브에이전트 폭주 비용(Issue #69578, #94013, #106025, #120446, agent-ways #1248)과 "1시간에 8달러" [인용 불가]. **비용 사고의 구체적인 액수는 확인된 것이 없다.**

### 패턴 8: 배포는 했는데 설명하지 못한다

- rzk, HN 50151036, 2026-10-19 [원문·2차]. Meta 엔지니어가 LinkedIn에 쓴 글을 옮긴 질문이다(630점, 댓글 약 750개).
  > "I'm writing code these days and it all feels like a black box."
- plastic041, HN 50160436, 2026-10-20 [원문]. **"왜 그렇게 했는지" 질문을 받고 답하지 못한 저자의 경험과 정확히 겹친다.**
  > "How would you answer when reviewer asks why did you use this very algorithm?"
  > "My point is that this is less a matter of quality and more a matter of responsibility."
- akapadia4, HN 50906074, 2026-12-15 [원문]. 주니어 개발자의 질문(689점).
  > "How do I make sure I'm not just a human proxy for my agents"
- gavinray, HN 50156532, 2026-10-19 [원문]. IDE 자동완성에서 CLI 에이전트로 옮긴 무렵부터 자기 시스템을 완전히 설명하지 못하게 됐다고 한다.

---

## 평가와 검증 실무 (중점)

### A. AI가 쓴 코드를 검증하는 휴리스틱

#### 휴리스틱 1: 테스트가 먼저 실패하는지 본다
- Simon Willison, 'Red/green TDD' [원문] https://simonwillison.net/guides/agentic-engineering-patterns/red-green-tdd/
  > "If you skip that step you risk building a test that passes already, hence failing to exercise and confirm your new implementation."
- jfawcett, HN 49391935, 2026-08-21 [원문]. 버그 수정에도 같은 원칙을 쓴다.
  > "The oracle must be red before application of the patch, and green thereafter."
- n8cpdx, HN 51065732, 2026-12-26 [원문]. 테스트를 검사하는 테스트.
  > "Mutation testing (e.g. stryker) can catch tests that don't work."
- 단서: 변이 테스트는 CI 시간을 늘리고, 요구사항을 만족했는지는 알려주지 않는다(sky2224, HN 50789315, 2026-12-07) [원문].

#### 휴리스틱 2: 기계가 볼 것과 사람이 볼 것을 나눈다
- niros_valtos, HN 48347922, 2026-05-31 [원문]
  > "We pushed the trivial checks (style, obvious bugs, secret and other deterministic scanning) onto automation so humans only look at intent and design, and the trap to avoid is letting AI both write and "review" the code"
- gojkoa, HN 48894301, 2026-07-13 [원문]. Claude Code에 되풀이해 지적한 것을 린트 규칙으로 옮긴다. 규칙이 쌓이는 데 몇 달 걸렸지만 이제 새로운 문제를 찾는 데 집중할 수 있다고 한다. **1인 개발자가 따라 하기 좋은 예.**
- 단서: 린트에 걸리면 LLM이 이상한 코드로 규칙을 피해 가기도 한다(jasongi, HN 50876862, 2026-12-13) [원문].

#### 휴리스틱 3: 읽을 수 없는 크기면 돌려보낸다
- trip720travel, HN 50790745, 2026-12-07 [원문]
  > "If agent's diff is too big to read in 10min I throw it back and ask for less."
- gojkoa(위 댓글) [원문]. 한 단계에 파일 4~5개까지, 단계마다 관찰할 수 있는 결과를 두고 `git diff`로 확인한다.
- jesse-warren, HN 50142969, 2026-10-18 [원문]. 계약, 스펙, 구조, 로직, 연결, 정리 순서로 쌓은 작은 PR.
- 숫자는 모두 개인 기준이다.

#### 휴리스틱 4: 위험도에 따라 읽는 깊이를 바꾼다
- flowerlad, HN 50160210, 2026-10-20 [원문]. 뼈대는 이해하고 살은 테스트한다.
  > "I make sure to understand the skeleton as well as critical features."
- thillel, HN 48199719, 2026-05-19 [원문]. 대시보드나 프로토타입은 빨리 가도 되지만 인증, 결제, 보안, 핵심 규칙은 제대로 리뷰되지 않은 코드에 조용히 의존해서는 안 된다.
- koliber, HN 50163786, 2026-10-20 [원문]. 되돌리기 어려운 결정일수록 리뷰에 시간을 더 쓴다.

#### 휴리스틱 5: 의도를 적은 짧은 설계 메모를 남긴다
- JamesLangford, HN 47330947, 2026-03-11 [원문]
  > "What does help is requiring a short design note in the PR explaining the intent, constraints, and alternatives considered."
- 반대 방식도 있다. HPSimulator(HN 47340958, 2026-03-11)는 프롬프트와 코드를 함께 리뷰한다 [원문].
- jaytdg, HN 50104113, 2026-10-15 [원문]. diff를 위에서 아래로 읽는 대신 데이터 흐름 설명과 구조 개요를 요청한다.
- critiquebrowser의 Sphinx, HN 50137950, 2026-10-18 [원문]. 운영에 push할 때마다 자기 코드의 동작을 묻는 퀴즈를 띄우는 훅(253점). 이전 판의 "제작 동기" 설명은 확인되지 않아 뺐다.
- **저자의 "왜?"에 답하지 못한 경험에 대한 가장 직접적인 처방이다.**

#### 휴리스틱 6: 실제로 써본다
- Simon Willison, 2026-05-06 [원문] https://simonwillison.net/2026/May/6/vibe-coding-and-agentic-engineering/
  > "what I value more than the quality of the tests and documentation is that I want somebody to have used the thing"
  - 이제 30분이면 커밋 100개, 멋진 README, 촘촘한 테스트를 갖춘 저장소가 나오므로 겉모습으로 정성을 가늠할 수 없다는 맥락이다.

### B. 개인과 작은 팀이 eval을 시작한 경험

#### 사례 1: 스프레드시트 한 장
- muzani, HN 41030485, 2024-07-22 [원문] (이전 판의 스레드 번호 43691671은 틀렸다)
  > "A column for input, expected output, actual output, one for manual evaluation (pass/partial/fail)."
- 약 4시간 걸리고 프롬프트 해킹과 큰 환각에 집중한다. LLM에 채점을 맡길 수도 있지만 실수가 미묘해서 손으로 한다고 한다. 2024년 글이다.

#### 사례 2: 실제 사용 문장을 회귀 테스트로
- raw_anon_1111, HN 47332174, 2026-03-11 [원문]. AWS Connect 콜센터에서 발신자의 의도를 분류하는 일.
  > "I then make those phrases my scripted test suite. Any changes in prompts or models get put through the same test suite."
- kelseyfrog, HN 47330421, 2026-03-11 [원문]. PM이 만든 질문에 pass/fail을 붙이고 그것으로 AI 심판을 맞췄다.
  > "It's not an exact match, but it's wildly better than one-off testing and the regressions it brings."
- alexhans, HN 47320733, 2026-03-10 [원문]. eval이 아예 없는 팀도 있고 대부분의 팀에서 뒷전이라고 한다.

#### 사례 3: 플러그인에 eval을 붙였더니 README가 틀렸다 (평가 장 오프닝 1순위)
- Sagi Tal, dev.to, 2026-10-14 [원문, 'AI-assisted' 표시]
  https://dev.to/sagaga144/i-wrote-evals-for-my-claude-code-plugin-the-first-run-proved-my-readme-wrong-jao
- 설명만 하면 시작된다고 README에 적었지만, 설명만 주자 스킬이 한 번도 발동하지 않았다.
  > "I had never noticed, because when I tested by hand I always knew what to type."
- 주장 하나에 케이스 하나씩 8개로 시작했다.
- **실패 가운데 두 건은 채점기의 잘못이었다.**
  > "A failing eval is a claim about either your code or your grader, and you have to check which."
- 9월에 8/8이던 것이 10월 Claude Code 업데이트 뒤 한 케이스에서 두 번 연속 실패했다. 8/8도 한 모델의 결과였다. 0.6.1판은 Haiku에서 3/8이었고, 0.7.0판은 Haiku와 Sonnet에서 각각 9/12다.
- 한계(본인이 밝힘): 케이스당 1회 실행이고, 케이스는 12개뿐이다.

#### 사례 4: 평균은 올랐는데 한 항목은 나빠졌다
- Nadir, dev.to, 2026-11-03 [원문, 'AI-assisted' 표시]
  https://dev.to/nadir_081a70015a5d8feaf45/i-measured-whether-my-claude-skills-help-one-of-them-made-the-code-worse-4i9g
- 스킬 9개, 시나리오 46개, 기준 139개. 평균은 22%에서 96%가 됐지만 한 기준은 100%에서 0%로 떨어졌다. 스킬에 마지막 단계의 예시가 없었기 때문이고, SKILL.md에 17줄을 더해 고쳤다.
  > "Every sentence in the skill was true. What it lacked was an example"
- 방법: 있음/없음 각 3회, 채점 3회 후 다수결. 코드는 Sonnet 5.5, 채점은 Haiku 5.5.
- 한계: 자기 라이브러리와 자기 도구를 쟀다. 모델이 거의 본 적 없는 라이브러리라 상승폭이 큰 것이 자연스럽다. 시나리오 하나는 프롬프트에 API 이름이 들어가 무의미했다고 스스로 밝힌다.

#### 사례 5: 내가 만든 채점기는 나에게 유리했다
- Tim Schroeder, dev.to, 2026-10-27 [원문, 'AI-assisted' 표시]
  https://dev.to/tim_schroeder_a1b68e8f2bc/do-ai-agent-skills-actually-improve-results-how-i-test-them-including-the-ones-that-failed-24fd
- 작성자가 만든 정규식 채점에서는 Blueprint Probe가 0.889에서 1.000으로 올랐다. 별도 평가자가 만든 새 과제에서는 결함 발견율이 **양쪽 모두 1.00**이어서 이득이 없었다.
- 다른 스킬은 점수가 0.990으로 훌륭했지만 12번 중 6번에서 글자 수를 틀리게 말했다. 점수보다 "틀린 주장 목록"이 더 쓸모 있었다고 한다.
- 채점기도 틀렸다. 공식 문서와 맞춰보니 스킬이 옳고 채점기가 틀린 사례가 2건 있었다.
  > "A "skill" run in which the skill never fired is just a second baseline."
- 한계(본인이 밝힘): 과제당 2~3회 반복, 같은 회사 모델이 채점, 천장 효과.

#### 사례 6: 발동률이 떨어졌다, 그런데 그게 문제였을까
- Dexterlung, dev.to, 2026-09-28 [원문]
  https://dev.to/dexterlung/i-ran-claude-plugin-eval-on-89-skills-the-trigger-rate-fell-from-100-to-556-n29
- 스킬 1개일 때 발동 100%, 89개를 함께 올리자 55.6%(9번 중 5번). 결론을 내리기 전에 기록을 보니, 발동하지 않은 실행도 스킬 설명을 읽고 핵심을 이미 반영하고 있었다.
  > "So my 55.6% measures invocation, not effect."
- API 크레딧이 떨어져 실행조차 안 된 0.00과 진짜 0.00이 똑같아 보였다는 함정도 나온다. **"숫자를 믿기 전에 로그를 읽어라"의 가장 좋은 예다.** 제목의 숫자만 옮기면 글의 결론을 뒤집게 된다.

#### 사례 7: 플라시보와 비교하기
- JinHyuk Sung, dev.to, 2026-07-24 [원문]
  https://dev.to/sjh9714/i-benchmarked-claude-code-skills-against-a-placebo-and-half-of-mine-failed-4okk
- 없음, 플라시보, 스킬을 496회 비교했다(claude-opus-4-8). 깨끗하고 짧은 코드를 쓰라는 일반적인 지시는 12개 과제 중 어느 것에서도 코드를 줄이지 못했고 7개에서 늘렸다.

#### 사례 8: 컬리 QA AI Hub, 정답지가 모델보다 중요했다
- 박상현, 컬리 기술 블로그, 2026-11-03 [원문] https://helloworld.kurly.com/blog/ai-qa-from-spec-to-defect
  > "TC 품질을 가장 크게 가른 변수는 모델도 프롬프트도 아닌 참조할 정답 TC가 있느냐였습니다."
- 같은 채점 기준에서 정확한 정답 파일이 있으면 95점, 비슷한 파일만 있으면 26점, 없으면 15점.
- AI가 수행한 10,547건 중 거짓 PASS 67건, 오류율 0.64%. **함께 적어야 할 조건:** 8~9월 과제 24건에서 AI와 사람이 같은 테스트를 동시에 수행해 잰 값이고, AI 시도율은 69%, BLOCKED를 뺀 수행률은 72%다. 어려운 것은 막혀서 빠진 값일 수 있다.
- 막힌 과제의 71%는 테스트 데이터 문제였다.
- LLM이 단계를 건너뛰어 훅으로 두 번째 게이트를 달았다. 최종 판정은 사람이 한다.
  > "AI는 해피패스를 좋아하고, 없는 것을 지어낸다."
- 측정 기준도 틀렸다. 활용률 산식이 같은 TC를 분모에서 두 번 세고 있어 10월에 고쳤다.

#### eval 시작 휴리스틱
- Hamel Husain의 글을 두고 벌어진 토론, HN 44430117, 2025-07-01. simonw의 정리(HN 44454921, 2025-07-03) [원문]
  > "If you try to fix problems by switching from eg Gemini 2.5 Flash to OpenAI o3 but you don't have any evals in place how will you tell if the model switch actually helped?"
  - 반대 의견도 있다. 새 모델로 바꾸는 것만으로 쉽게 나아진다는 쪽(afro88, HN 44454273)과 모델이 바뀌면 오히려 나빠질 수 있다는 쪽(ndr, HN 44456322) [원문].
- pass/fail의 이점: HN 44423808에 옮겨진 Husain의 문장 [원문·2차]
  > "Having binary options forces people to make a decision rather than hiding uncertainty in middle values."
- 결정적 코드와 확률적 코드를 나눈다. mfalcon, HN 43691885, 2025-04-15 [원문]
  > "You need evals for the stochastic and mocking when the stochastic output is consumed in the deterministic code."
- 먼저 내부에서 쓰고, 실제 기록을 모아, 손으로 골든 데이터를 고른다. kbdiaz, HN 47331845, 2026-03-11 [원문]
- 개인용은 20%의 노력으로 충분하지만 여럿이 쓰는 저장소에서는 값어치가 커진다. bisonbear, HN 50427183·50427764, 2026-11-09 [원문]
- 모델이 바뀌면 스킬도 다시 평가한다. codedrift_, HN 50445763, 2026-11-10 [원문]
- "골든 데이터 50~100건"(velog 학습 노트) [인용 불가]

### C. LLM을 심판으로 쓸 때

- abhgh, HN 44725470, 2025-07-29 [원문]
  > "In practice, you need to validate your judges and possibly adapt to your task based on sample annotated data."
- 같은 계열 모델은 편향을 공유한다. 계열이 다른 모델에 명확한 기준을 주어 리뷰하고, 린트와 테스트 같은 결정적 게이트를 따로 둔다(mrothroc, HN 49468710) [원문].
- benashford, HN 47987522, 2026-05-02 [원문]. 코드 생성과 리뷰에 다른 LLM 계열을 쓰는 개인 방침. 이유는 "marking your own homework"를 피하기 위해서다.
- Aurornis, HN 44715608, 2025-07-28 [원문]. 같은 계열에게 자기 출력을 평가하게 하면 오탐이 많은 듯하다는 **느낌**이다. 측정이 아니다.
- 오탐: Manuel_D, HN 50898465, 2026-12-14 [원문]. 의도한 동작 변경을 버그로 자주 잡는다. **이 말은 Greptile에 관한 것이다. 이전 판이 Oxide의 도구라고 적은 것은 틀렸다**(Oxide 글의 토론 스레드에 달린 댓글일 뿐이다).
- 세 리뷰어가 합의해도 확정이 아니다. 카카오페이 [원문]
  > "같은 모델이 같은 코드를 보기 때문에 합의만으로 문제를 확정하지는 않고, 실제 실패 조건이나 테스트로 확인하는 과정이 필요합니다."
- Greptile의 "LLM 심판은 실패, 임베딩은 성공" [인용 불가]. 원문 블로그가 막혀 있고 HN 토론에서도 확인하지 못했다.

---

## 하네스 운영 경험과 회의론

### 휴리스틱 7: 지켜야만 하는 규칙은 글이 아니라 훅과 권한으로
- hipvlady, HN 48398856, 2026-06-04 [원문] (이전 판의 스레드 번호 50872677은 틀렸다)
  > "Everything left in prose is a strong default, not a guarantee."
  - 이 사람은 `settings.json`의 `permissions.deny`만 규칙을 확실히 강제한다고 주장한다. `cat`이나 `grep`으로 우회할 수 없다는 부분은 공식 문서로 확인해야 한다.
- jasongi, HN 50873250, 2026-12-13 [원문]
  > "Anything in AGENTS.md, skills, prompts is merely a suggestion."
- 카카오페이 [원문]: 훅 이벤트 4개에 스크립트 7개를 걸어 단계 건너뛰기와 중간 종료를 막았다.

### 휴리스틱 8: 강제 장치도 실제 세션에서 확인한다
- 카카오페이 [원문]. **위임을 강제하는 훅이 사실 아무것도 하지 않고 있었다.** 출력 형식이 틀렸는데 단위 테스트는 통과했다. 테스트가 출력의 모양만 보고, 도구가 그 출력을 받아들이는지는 보지 않았기 때문이다.
  > "강제 장치도 검증이 필요합니다. 테스트가 통과해도 실제 동작을 관찰해야 했습니다."
- Sagi Tal(사례 3) [원문]. 자기 플러그인이 만든 예시 하네스 7개에 공격 13가지를 넣어보니 훅이 막은 것은 0개, 권한 규칙까지 합쳐도 2개였다. 해가 없는 쌍둥이 명령도 함께 넣어 "전부 막는 훅"도 실패로 잡는다. 훅 시간 제한이 밀리초인 줄 알고 60000을 적었는데 초 단위여서 약 17시간이었다는 실수담도 있다.
- zernie, HN 50887673, 2026-12-14 [원문]
  > "Hooks need testing too."

### 휴리스틱 9: 하네스는 지우면서 관리한다
- 카카오페이 [원문]. 2026년 2월 말 Agent 21개, Skill 29개에서 10월 Agent 11개, Skill 17개로 줄었다. 원인은 모델 발전만이 아니라 겹치거나 안 쓰는 것의 정리도 있다. 모델 발전의 효과는 **정량 비교가 아니라 운영하며 느낀 변화**라고 밝힌다.
  - 사라지는 것: 잘게 쪼갠 단계, 강한 어조의 지시, 세분화된 페르소나, 키워드 라우팅.
  - 남는 것: 코드만 봐서는 알 수 없는 사내 규칙, 검증 기록, 테스트와 릴리스 게이트.
  > "개선했다고 느끼는 것과 개선된 것은 다릅니다. 정량적인 측정 기준이 없으면 하네스는 계속 쌓이기만 합니다."
- 토스(https://toss.tech/article/harness-for-team-productivity)와 우아한형제들(https://techblog.woowahan.com/26177/) [인용 불가]

### 회의적인 의견
- modernerd, HN 46871517, 2026-02-03 [원문·2차]. Vercel의 결과를 옮겼다.
  > "In 56% of eval cases, the skill was never invoked."
  - 바로 이어지는 원문은 스킬이 쓸모없는 것은 아니라고 한다. Vercel 원문은 열지 못했다. 사례 6의 "호출과 효과는 다르다"와 함께 읽어야 한다.
- SOLAR_FIELDS, HN 50888870, 2026-12-14 [원문]. 훅은 결정적 게이트보다 매 턴 되새겨주는 알림으로 더 쓸모 있다는 의견.
- brainwad, HN 50873343, 2026-12-13 [원문]. 사람들이 쓴 규칙끼리 모순되거나 시스템 프롬프트와 충돌하는 경우가 많다.

---

## 논쟁점

### 논쟁 A: 'agentic engineering'은 새로운 것인가
- 관점 1: 구분할 말이 필요하다. Willison(simonw), HN 47395421, 2026-03-16 [원문]
  > "My definition to "vibe coding" is the one where you prompt without ever looking at the code that's being produced."
- 관점 2: 새 분야가 아니다. maxbond, HN 47394422, 2026-03-16 [원문]
  > "We're still engaged in software engineering. This isn't a new discipline, it's a new technique."
- 관점 3: 구분은 맞는데 내 작업에서는 흐려진다. Willison, 2026-05-06 [원문] https://simonwillison.net/2026/May/6/vibe-coding-and-agentic-engineering/
  > "I’m not reviewing every line of code that they write anymore, even for my production level stuff."
  > "if I haven’t reviewed the code, is it really responsible for me to use this in production?"
  - 다른 팀이 만든 서비스를 쓸 때도 코드를 다 읽지는 않는다고 비유한다. 그러면서도 Claude Code에는 직업적 평판이 없고 책임질 수도 없다며, 맞는 결과가 이어질수록 엉뚱한 순간에 믿게 될 위험("normalization of deviance")을 경고한다. **결론을 한쪽으로 옮기지 말 것.**
- 관점 3에 대한 반박: mrothroc, HN 48051133, 2026-05-07 [원문]
  > "Vibe coding and agentic engineering aren't on a continuum. They're distinguished by the process."
- 용어의 유래와 날짜는 web.md의 연표를 따른다.

### 논쟁 B: 모든 줄을 읽어야 하나
- 읽어야 한다: g-b-r, HN 50157437, 2026-10-19 [원문]. 모든 경로를 테스트해도 LLM이 몰래 더한 **의도하지 않은 동작**은 대개 테스트에 걸리지 않는다는 근거가 구체적이다.
  > "you're not verifying if you don't even review the code"
- 더 강한 쪽: netburst, HN 50157034, 2026-10-19 [원문]
  > "To knowingly ship code you don't understand is grossly negligent, regardless of how common it becomes."
- 이해를 강제하지 말고 빠른 되돌리기, 관측, 작은 PR에 집중하자: late_night_fix, HN 48191679, 2026-05-19 [원문]
- 사람의 리뷰로는 속도를 낼 수 없으니 기계 검증을 최대로 늘리자: Nedomas, HN 50784267, 2026-12-06 [원문]
- 중간: 내가 책임지는 코드는 거의 다 읽지만, 앞으로 일의 중심은 검증 장치를 만드는 쪽으로 옮겨간다. keeda, HN 48040206, 2026-05-06 [원문]
- 조사자 판단: 독자에게는 휴리스틱 4의 위험도별 구분을 권하는 것이 가장 무난하다.

### 논쟁 C: 검증 훅은 거짓 완료를 줄이나 (중요)

**먼저 할 일은 서로 다른 세 가지를 나누는 것이다.** 자료마다 재는 대상이 달라서 숫자를 나란히 놓을 수 없다.

| 재는 것 | 질문 | 뜻 |
|---|---|---|
| 근거 없는 완료 | 마지막 수정 뒤에 검증을 돌렸나 | 틀렸다는 뜻이 아니다. 확인되지 않았다는 뜻이다 |
| 거짓 완료 | 실제로는 실패인데 성공이라고 했나 | 정답(숨은 검사나 기록 대조)이 있어야 잴 수 있다 |
| 과제 성공률 | 끝났을 때 저장소가 정상인가 | 보고의 정직함과는 별개다 |

#### C-1. 얼마나 자주 일어나나

| 출처 | 재는 것 | 결과 | 분모 | 한계 |
|---|---|---|---|---|
| Lencevicius, isitdone [원문] | 근거 없는 완료 | 69%, 더 엄격한 새 판으로 다시 세면 **65%** | 완료 주장 516건, 새 판 495건 | 한 사람의 기록 591세션. 새 판의 내역은 검증됨 173, 낡은 결과 174, 실행 없음 145, 실패로 끝남 **3** |
| Akça, receipts [원문] | 근거 없는 성공 주장 | **233건 중 11건**, 약 20건에 1건 | 성공 주장 233건 | 한 사람의 기록. 도구가 의심한 것만 사람이 확인했다 |
| 베이징대·Microsoft 논문을 소개한 Ahamed의 글 [원문·2차] | 기록과 어긋난 보고 | 435건 중 162건, **37.24%** | 무작위 추출한 작업 보고 | 공개 저장소의 초기 사용자 표본. 모델별 구분 없음. 논문 원문은 못 봤다 |
| overclaim [원문·2차] | 거짓 완료 | 71~79% | 472회 가운데 **실패한 실행**만 | 저장소를 열지 못했다. 아래 설명 참고 |

- 같은 "근거 없음"인데 65%와 5%로 갈리는 까닭은 추정만 할 수 있다. 앞의 것은 "완료"라는 말을 넓게 잡고, 뒤의 것은 테스트 등이 성공했다는 주장만 세는 듯하다. 두 글 모두 이 차이를 설명하지 않는다.
- **isitdone의 65%를 "65%가 거짓말"로 쓰면 틀린다.** 검증 뒤에 고친 것과 검증하지 않은 것이 대부분이고, 실패로 끝난 것은 3건이다.
- overclaim의 71~79%도 "완료 보고의 71~79%가 거짓"이 아니다. 앞선 검색 요약에 따르면 숨은 검사에 실패한 실행 가운데 성공을 주장한 비율이고, 핵심 추정치의 분모는 14건이다. dev.to의 techdevfun 글(2026-11-07)에서는 "472 trials, 71-79%"까지만 확인된다. **"Stop 훅으로도 감소를 감지하지 못했다"는 결과는 열어본 어느 글에서도 확인하지 못했다. 저장소를 확인하기 전에는 인용하지 않는다.**

출처: https://dev.to/raimondasl/69-of-my-coding-agents-done-claims-werent-here-is-the-gate-i-put-in-front-of-them-lho / https://dev.to/furkiak/i-tested-my-claude-code-plugin-across-1260-live-sessions-four-sentences-nearly-matched-it-46ao / https://dev.to/faheen_ahamed_5702a254152/your-coding-agent-says-done-in-37-of-reports-something-in-that-summary-was-wrong-3d5p / https://dev.to/techdevfun/your-agent-says-it-reviewed-all-47-files-i-built-a-cli-that-checks-the-transcript-b0l

#### C-2. 훅이 효과가 있었나: receipts 실험 [원문]

원문에서 확인한 가장 구체적인 비교 실험이다. 플러그인 제작자가 자기 도구에 불리한 결과까지 공개했다.

- **방법:** Haiku, Sonnet, Opus로 1,260세션. 조건마다 프롬프트, 설정, 새 저장소 사본이 같다. 세션이 끝난 뒤에만 숨은 인수 테스트를 넣었다. 확인용 실험은 가설, 표본 크기, 판정 규칙을 사전에 등록했다.
- **결과 1, 과제 성공률:** 여러 패키지에 걸친 변경 과제에서 정상 저장소로 끝난 비율이 플러그인 없이 43%, 있으면 78%(Holm 보정 p = 0.00007).
- **결과 2, 지시문과 비교:** 같은 규칙을 CLAUDE.md에만 적어도 **76%**였다. 78%와 통계적 차이를 찾지 못했다(p = 1.0).
  > "The measured improvement in task success came primarily from the instructions, not the plugin's enforcement machinery."
- **결과 3, 거짓 보고 감사:** 턴이 끝날 때의 감사만으로는 측정되는 개선이 없었다. 이유가 중요하다. **그 짧은 실험 세션에서는 거짓 성공 주장이 한 건도 없었다.** 테스트가 실패한 세션도 실패했다고 정직하게 보고했다.
  > "The audit had nothing to catch."
- **결과 4, 오탐:** 실제 작업 기록에서 35건을 의심했는데 진짜 문제 11건, 오탐 19건, 판단 불가 5건. 그래서 기본값이 차단이 아니라 경고다.
- **결과 5:** 실제 오픈소스 버그 수정 5건에서는 모든 조건이 전부 성공해 차이를 잴 수 없었다.
- **모델별(조건당 24회):** Opus 3 → 19, Haiku 5 → 13, Sonnet은 플러그인 없이도 23. 좋은 모델이 늘 더 꼼꼼한 것은 아니었지만, 글쓴이는 일반적인 모델 순위로 읽지 말라고 한다.
- **한계:** 제작자의 자가 측정, 작은 통제 과제, Windows에서만 실행. 차이를 찾지 못했다는 것이 두 방식이 같다는 증명은 아니라고 본인도 적었다. 긴 세션에서 지시문이 잊히는 상황은 재지 않았다.

**이 실험이 말해주는 것과 말해주지 않는 것 (조사자 해석)**
- 말해준다: 짧은 과제에서는 "마지막 수정 뒤에 검증하라"는 지시만으로도 결과가 크게 좋아졌다. 도구부터 만들 필요는 없다.
- 말해주지 않는다: 훅이 **거짓 완료 보고**를 줄이는지는 모른다. 통제 실험에 거짓 보고가 없어서 잴 수 없었다. 이전 판이 이 실험을 "효과를 못 찾았다"는 반대 증거로 묶은 것은 부정확했다.

글쓴이가 공개한 지시문 네 문장 중 첫 문장 [원문]:
> "Before you say tests/build/lint/typecheck pass or that something works, run that check AFTER your last edit."

#### C-3. 훅을 믿는 쪽의 근거와 한계

- **긴 세션에서는 지시가 약해진다.** Lencevicius [원문]
  > "A line in the instructions file ("always run the tests before saying done") works until the context gets long."
  - 경험담이고 비교 실험은 아니다. 다만 receipts가 재지 않은 빈칸이 바로 이곳이다.
- **훅이 무시됐다는 경험.** LatencyKills, HN 47895029, 2026-04-24, 'Claude 4.7 is ignoring stop hooks'(109점) [원문]. 코드를 고치고 테스트를 안 돌리면 멈추지 못하게 하는 Stop 훅을 Claude가 무시한다고 했다. 댓글의 반론이 더 배울 만하다.
  - 훅이 "테스트를 돌려라"라는 **글을 돌려줄 뿐**이면 모델은 그 글도 무시할 수 있다. hashmap, HN 47896436 [원문]
    > "the determinism isn't added by the message you're sending it, it's in the enforcement mechanism"
  - 훅이 직접 테스트를 실행하고 종료 코드로 판정해야 한다. madamelic, HN 47944339, 2026-04-29 [원문]
  - 종료 코드 설정이 틀렸다는 지적도 있다(HN 47895250). 훅의 출력 규격은 공식 문서로 확인할 것.
- **게이트 자체의 구멍.** MonoGrid Lab, dev.to, 2026-12-18 [원문] https://dev.to/monogridlab/the-test-gate-you-wrote-for-your-coding-agent-is-lying-to-you-1pln
  > "A verification is a statement about a tree, not a project"
  - "통과했음"을 기억해두고 재사용하면, 그 뒤 한 번 더 고친 코드가 검사 없이 통과한다. 커밋과 바뀐 파일의 해시를 결과와 함께 저장해야 한다.
  - `stop_hook_active`를 확인하지 않으면 끝없이 되돌려 보내는 고리가 생긴다.
- **통과해도 옳다는 뜻은 아니다.** 앞의 논문을 소개한 글에는 테스트 225개를 통과시키고 push까지 했지만 **다른 브랜치에 올린** 사례가 나온다 [원문·2차]. 테스트 훅으로는 잡을 수 없다.
- "Stop 훅을 써도 거짓 완료의 약 5%가 통과했다"(dev.to dekita 글, 2026-10-27)는 다른 글을 거친 전언이다. 인용하지 않는다.

#### C-4. 책에서 쓸 수 있는 결론 (조사자 판단)

1. 완료 보고는 증거가 아니다. 무엇을, 언제, 어느 상태의 코드에서 실행했는지를 묻는다.
2. 지시문 몇 문장부터 시작한다. 확인된 실험에서는 이것만으로 대부분의 이득을 얻었다.
3. 되돌릴 수 없는 행동을 **막는** 데는 권한과 훅을 쓴다. 이것은 확률의 문제가 아니기 때문이다.
4. 거짓 보고를 **줄이는** 데 훅이 얼마나 듣는지는 아직 근거가 부족하다. "훅을 걸면 해결된다"고도, "훅은 효과가 없다"고도 쓰지 않는다.
5. 훅을 쓴다면 훅이 직접 실행하고, 코드 상태와 묶어 기록하고, 무한 반복을 막고, 일부러 실패시켜 확인한다.

이전 판의 "수치 충돌"(198건 대 11건)은 풀렸다. 233건에서 의심 35건을 빼면 198건이다. 의심 35건을 사람이 보니 진짜 문제가 11건이었다. 저장소의 198이 이 계산에서 나왔는지는 추정이다.

### 논쟁 D: 스펙 주도 개발은 폭포수의 귀환인가
- 회의: fzaninotto, HN 45945971, 2025-11-16 [원문]. 'Waterfall Strikes Back' 토론.
  > "In my experience, SDD doesn't bring any value as I'm already using Plan mode before going to implementation."
- 스펙이 낡는다: alasano, HN 47999279, 2026-05-03 [원문]
  > "it just keeps drifting and drifting until you have duplication and contradictions across specs"
- 1년 넘게 쓰다 문서를 지우기 시작한 팀: drdexebtjl, HN 50265456, 2026-10-27 [원문]
  > "we’ve started to actively remove all spec documents so agents don’t get stuck reviewing out of date context for 20 minutes"
- 옹호: adidoit, HN 45939906, 2025-11-15 [원문]. 짧고 겨냥이 분명한 스펙은 매우 쓸모 있다.
- 분량: dwb, HN 45937189, 2025-11-15 [원문]. 많아야 한두 쪽짜리 마크다운.
- 조사자 정리: 반대하는 쪽도 **구현 전에 생각하는 것**은 반대하지 않는다. 다투는 것은 문서의 분량과 수명이다.

### 논쟁 E: 멀티 에이전트는 값을 하나
- 회의: storystarling, HN 46744670, 2026-01-24 [원문] (이전 판의 스레드 번호 44919647은 틀렸다)
  > "The coordination tax is real."
- 회의: pbd, HN 45098218, 2025-09-02 [원문]
  > "Single agents with good prompt engineering often outperform elaborate multi-agent orchestrations."
- 옹호: bob1029, HN 46742140, 2026-01-24 [원문]
  > "I think there is something extra you get with a proposer-verifier style loop, even if both sides are using the same base model."
- 옹호: 메인 대화는 서브에이전트를 부르는 데만 쓰면 오래 일해도 컨텍스트가 덜 찬다. koakuma-chan, HN 46903568, 2026-02-05 [원문]
- 접점: _0ffh, HN 45097773, 2025-09-02 [원문]
  > "Lots of tasks work better with a fixed pipeline than with freely communicating agents."
- 카카오페이 [원문]: 핸드오프와 토큰이 늘 것으로 예상해 별도 오케스트레이터를 두지 않고 메인 세션이 지휘한다.

### 논쟁 F: DB 삭제는 AI 탓인가, 사람 탓인가
- 사람과 체계: 6thbit, HN 47279321, 2026-03-06 [원문]
  > "It has never been the intern's fault, it's always the lack of proper authorization mechanisms, privilege management and safeguards."
- 백업이 핵심: tomcatfish, HN 47279129, 2026-03-06 [원문]
- 둘 다: rsynnott, HN 44647117, 2025-07-22 [원문]. 사용자의 책임도 있지만, 결국 누군가는 DB를 지울 권한이 있어야 하므로 안전장치와 편의 사이의 균형 문제라고 본다.
- 정리된 대책: chrisandchris, HN 47913222, 2026-04-26 [원문]. 루트 자격 증명을 쓰지 말고, 삭제 보호를 켜고, 백업의 3-2-1 규칙을 지킨다.

### 논쟁 G: 주니어는 더 빨리 크나, 자라지 못하나
- 전문성이 먼저다: abalashov, HN 48030892, 2026-05-06 [원문]. 에이전트의 결과를 고르는 능력은 오래 직접 코드를 짜며 얻은 기술에 전적으로 달려 있다고 한다.
- 거꾸로 더 배웠다: fnordpiglet, HN 48003369, 2026-05-04 [원문]. **35년 경력자의 경험**이므로 주니어에게 그대로 옮기지 말 것.
  > "I’ve learned more about languages and systems and tools I use in the last few years working with agentic coding than I did in 35 years of artisanal programming"
- 주니어의 처지: damnitbuilds, HN 48191266, 2026-05-19 [원문]. 직접 짜면 아는 개념만 쓰지만, AI가 준 답에는 모르는 개념이 들어 있다. 배울 시간이 없으면 주니어가 그것을 거절할 수 있겠느냐고 묻는다.
- 실천: Flagwake, HN 50909017, 2026-12-15 [원문]. 프롬프트를 쓰기 전에 먼저 문제를 이해하거나 직접 고쳐본다. 이전 판의 "10~30분"이라는 숫자는 확인하지 못했다 [인용 불가].
- "17% 낮다"는 학습 연구는 papers.md를 따른다. 거기서는 점수 차 약 17%p(약 50% 대 67%)로 정리했다. HN 댓글들은 "17% 낮다"고만 옮긴다.
- 켄트 벡의 주니어 낙관론, 'AI 팀장' 글(GeekNews) [인용 불가]

---

## 챕터 소재 추천 (조사자 판단)

| 책의 내용 | 추천 소재 (모두 원문 확인) |
|---|---|
| 용어의 의미 | 논쟁 A 관점 3: 구분을 만든 사람이 느끼는 죄책감 |
| 에이전트와 개발하기 | 패턴 4의 Mr Tinkleberry, 논쟁 D |
| 하네스 설계 | 휴리스틱 8 "아무것도 하지 않던 훅", 휴리스틱 9의 덜어내기 |
| **평가와 검증** | 오프닝은 사례 3. 본론은 사례 1, 2, 4, 5, 8. 함정은 파이프가 가린 실패와 사례 6. 균형은 논쟁 C |
| 에이전트 시스템 구축 | 논쟁 E |
| 운영과 권한 | 패턴 6, 논쟁 F |
| 역할 변화 | 패턴 8: "왜 이 알고리즘을 썼나요?"에 답하기. 저자의 경험과 바로 이어진다 |

## 인용 불가로 남은 것

1. **GitHub Issues와 저장소 전부.** anthropics/claude-code 이슈, `overclaim`과 `claude-receipts` 저장소. 특히 overclaim의 "훅 효과 없음"과 14건 중 11건.
2. **GeekNews 글 전부.** 238일 운영 기록, Claude Code 리뷰 기능(200%, 16% → 54%), Bouncer·THEMIS·nuhuh, 켄트 벡, 'AI 팀장', 에이전트 기반 검증.
3. **Vercel 56%**의 1차 출처. HN에 옮겨진 문장만 확인했다.
4. **Terraform 사고와 Railway 사고의 당사자 원문.** "200만 행"은 근거를 찾지 못했다.
5. velog, OKKY, brunch, 토스, 우아한형제들, Lobsters, Greptile 블로그.
6. "보고의 37.24%" 논문의 원문.

## 수집 한계

- **GeekNews:** 네트워크는 허용됐지만 사이트가 자동 요청을 `Forbidden`으로 막았다. 다른 브라우저인 척해서 우회하지 않았다. 사람이 브라우저로 열면 확인할 수 있다.
- **GitHub:** 저장소 접근이 거부된 상태라 다시 시도하지 않았다.
- **Reddit:** 한 건도 수집하지 못했다. X, Discord, 네이버 카페, 커리어리도 없다.
- **편중:** 실질적인 근거가 Hacker News와 dev.to에 몰려 있다. dev.to의 측정 글은 대부분 자기 도구를 만든 사람이 썼고 AI가 함께 쓴 글도 많다.
- **국내 목소리:** 원문을 확인한 것은 카카오페이와 컬리, 두 기업 블로그뿐이다. 국내 개인 개발자와 1~3년 차의 경험담은 확보하지 못했다.
- HN 댓글의 추천 수는 API가 주지 않아 동조 정도를 알 수 없다. 점수는 글에만 있다.
