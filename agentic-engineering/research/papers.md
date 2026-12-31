# 논문 리서치: Agentic Engineering

조사일: 2026-12-31

<!-- 보강: 2026-12-31 원문 대조로 수치·해석 보정, LLM 기초 논문 4편(44~47) 추가 -->

## 먼저 읽을 것: 이 자료의 확인 수준

처음에는 검색 발췌만으로 작성했고, 같은 날 arxiv.org, metr.org, openai.com의 원문을 열어 다시 대조했다. 등급은 셋이다.

- **원문 확인(2026-12-31)**: 원문 PDF나 웹 페이지를 받아, 이 파일에 적은 핵심 수치를 해당 문장이나 표에서 찾았다. 논문 전체를 정독했다는 뜻은 아니다. 대조한 버전을 함께 적었다.
- **미확인(검색 발췌)**: 출판사 사이트가 막혀 원문을 열지 못했다. 논문 4, 23, 27, 42, 43이 여기에 속한다. 본문에 수치를 쓰려면 원문을 먼저 확인한다.
- 원문 확인 항목 안에서도 "(발췌)"나 "(2차)"가 붙은 값은 확인하지 못한 것이다.

영어 인용문은 원문에서 직접 본 문장만 그대로 옮겼다. 한국어 요약은 모두 의역이므로 저자의 말처럼 따옴표로 묶지 않는다. 쪽수는 적지 않고 절이나 초록 위치만 적었다. 피인용수는 전 항목 미확인이다.

심사 구분: **심사** = 학회·저널 게재 확인, **프리프린트** = arXiv만 확인, **기관 보고** = 심사 없는 기관 발표.

### 원문 대조로 바로잡은 것

| 항목 | 처음 적은 내용 | 바로잡은 내용 |
|---|---|---|
| 41 학습 실험 | 점수 17%p 하락 | **15.4%.** 저자들이 2026년 11월 v3에서 수치 오류를 정정했다. 17%는 v1의 값이다 |
| 5 LLM 리뷰어 | GPT-4o 수치를 일반적 경향처럼 소개 | 증가 폭은 모델마다 크게 다르다. 재현 연구는 원 연구의 MBPP 검증 코드 결함도 찾았다 |
| 2 LLM 채점자 | 사람과 80% 넘게 일치 | **무승부를 뺐을 때**의 값이다. 무승부를 넣으면 66%다 |
| 18의 병기 | CorrectBench는 추론 모델의 자기 수정에 특히 긍정적 | **반대다.** 추론 모델은 추가 이득이 제한적이라고 보고한다 |
| 24 METR 갱신 | 참가자 규모 없음 | 57명, 과제 800개 이상. 효과의 하한일 가능성이 크다고 저자들이 밝힌다 |
| 26 리뷰 병목 | 품질 지표 변화 없음 | 변화 없는 것은 거친 대리 지표다. 실질 리뷰 비율은 39%에서 21%로 줄었다 |
| 33 AGENTS.md | 개발자 작성본도 효과 없음 | 개발자 작성본이 LLM 생성본보다는 유의하게 나았다. 저자들은 비표준 규칙을 적는 용도로는 유용하다고 본다 |
| 38 MAST | 갈래별 합계 미확인 | 44.2 / 32.3 / 23.5% 확인. 실행의 비율이 아니라 **관찰된 실패의 비율**이다 |
| 39 에이전트 확장 | 오류 증폭 배수 미확인 | 17.2배(독립)와 4.4배(중앙집중) 확인. 성능 변화는 +80.8%에서 -70.0%까지다 |
| 30 SusVibes | 프리프린트 | ICML 2026 채택(arXiv 기재) |

## 한눈에 보기

| # | 자료 | 연도 | 심사 | 쓸 곳 |
|---|---|---|---|---|
| 1 | LLM-as-a-Judge for SE (서베이) | 2025/26 | 심사 (TOSEM) | 평가 |
| 2 | MT-Bench / Chatbot Arena | 2023 | 심사 (NeurIPS) | 평가 |
| 3 | LLM Evaluators Favor Their Own Generations | 2024 | 심사 (NeurIPS) | 평가 |
| 4 | LLM-as-Judge for Patch Correctness | 2026 | 심사 (ESEM) | 평가 |
| 5 | Are LLMs Reliable Code Reviewers? | 2026 | 프리프린트(저널 게재는 2차 정보) | 평가, 리뷰 |
| 6 | Bias in the Loop | 2026 | 프리프린트 | 평가 |
| 7 | Cross-Model LLM Code Review | 2026 | 워크숍 | 리뷰 |
| 8 | SWE-bench | 2024 | 심사 (ICLR) | 벤치마크 |
| 9 | UTBoost | 2025 | 심사 (ACL) | 벤치마크 한계 |
| 10 | The SWE-Bench Illusion | 2025 | 프리프린트 | 오염 |
| 11 | OpenAI의 SWE-bench 감사 2건 | 2026 | 기관 보고 | 벤치마크 한계 |
| 12 | METR: 통과한 PR과 병합 가능한 PR | 2026 | 기관 보고 | 평가 |
| 13 | ImpossibleBench | 2025 | 프리프린트(ICLR 2026은 발췌) | 테스트 우회 |
| 14 | Survey on Evaluation of LLM-based Agents | 2026 | 심사 (ACL Findings) | 에이전트 평가 |
| 15 | Agentic Benchmark Checklist | 2025 | 심사 (NeurIPS) | 에이전트 평가 |
| 16 | τ-bench | 2025 | 심사 (ICLR) | 일관성 |
| 17 | On Randomness in Agentic Evals | 2026 | 워크숍 | 반복 측정 |
| 18 | LLMs Cannot Self-Correct Reasoning Yet | 2024 | 심사 (ICLR) | 자기 검증 |
| 19 | Critical Survey of Self-Correction | 2024 | 심사 (TACL) | 자기 검증 |
| 20 | Reflexion | 2023 | 심사 (NeurIPS) | 테스트 피드백 |
| 21 | Self-Debug | 2024 | 심사 (ICLR) | 테스트 피드백 |
| 22 | Copilot 통제 실험 (Peng 외) | 2023 | 프리프린트 | 생산성 |
| 23 | 세 현장 실험 (Cui 외) | 2026 | 심사 (Management Science) | 생산성 |
| 24 | METR RCT와 2026년 갱신 | 2025/26 | 프리프린트 + 기관 보고 | 생산성 |
| 25 | Speed at the Cost of Quality | 2026 | 심사 (MSR) | 품질 |
| 26 | AI Writes Faster Than Humans Can Review | 2026 | 프리프린트 | 리뷰 병목 |
| 27 | 명세 문서와 결함 (Hill) | 2026 | 심사 (ESEM) | 스펙 |
| 28 | Asleep at the Keyboard? | 2022 | 심사 (IEEE S&P) | 보안 |
| 29 | Do Users Write More Insecure Code | 2023 | 심사 (CCS) | 보안 |
| 30 | Is Vibe Coding Safe? (SusVibes) | 2025/26 | 심사 (ICML 2026) | 보안 |
| 31 | Lost in the Middle | 2024 | 심사 (TACL) | 컨텍스트 |
| 32 | NoLiMa | 2025 | 심사 (ICML) | 컨텍스트 |
| 33 | Evaluating AGENTS.md | 2026 | 프리프린트 | 하네스 |
| 34 | ReAct | 2023 | 심사 (ICLR) | 에이전트 구조 |
| 35 | SWE-agent | 2024 | 심사 (NeurIPS) | 도구, 하네스 |
| 36 | CoALA | 2024 | 심사 (TMLR) | 메모리 |
| 37 | MemGPT | 2023 | 프리프린트 | 메모리 |
| 38 | Why Do Multi-Agent LLM Systems Fail? | 2025 | 심사 (NeurIPS) | 멀티 에이전트 |
| 39 | Science of Scaling Agent Systems | 2025/26 | 프리프린트 | 멀티 에이전트 |
| 40 | Parallel Subagents for Coding | 2026 | 프리프린트 | 서브에이전트 |
| 41 | How AI Impacts Skill Formation | 2026 | 프리프린트 | 학습 |
| 42 | GenAI and Critical Thinking | 2025 | 심사 (CHI) | 판단력 |
| 43 | Generative AI Without Guardrails | 2025 | 심사 (PNAS) | 학습 |
| 44 | Attention Is All You Need | 2017 | 심사 (NeurIPS) | LLM 기초 |
| 45 | Language Models are Few-Shot Learners | 2020 | 심사 (NeurIPS) | LLM 기초, 컨텍스트 창 |
| 46 | A Survey on Hallucination in LLMs | 2023/24 | 심사 (TOIS) | 환각 |
| 47 | Why Language Models Hallucinate | 2025 | 프리프린트 | 환각, 평가 |

---

# A. 평가와 검증

## A-1. LLM-as-judge의 신뢰도와 편향

### 논문 1: LLM-as-a-Judge for Software Engineering: Literature Review, Vision, and the Road Ahead
- 저자·연도: Junda He, Jieke Shi, Terry Yue Zhuo, Christoph Treude, Jiamou Sun, Zhenchang Xing, Xiaoning Du, David Lo. 2025년 10월 arXiv 공개
- 발표처: ACM TOSEM 35권 9호 (심사)
- ID: arXiv 2510.24367 / DOI 10.1145/3797276
- 확인 수준: 원문 확인(2026-12-31), v1
- 요약: 소프트웨어 공학에서 LLM 채점자를 쓴 1차 연구 42편을 검토한 서베이다. TOSEM 권호는 발췌로만 확인했다. 사람 평가는 비싸고 느리며 BLEU 같은 지표는 미묘한 품질을 놓치므로 LLM 채점이 중간 길로 제시된다. 다만 사람과의 일치도를 잰 연구들의 표본이 작다(예: 세 과제 합쳐 450건, 코드 요약 420건). 코드 요약에서는 LLM 채점이 전통 지표보다 낫다는 연구와 못하다는 연구가 충돌한다. 이 분야의 편향 연구가 부족하다고 지적한다.
- 독자 전달 방식: "LLM 채점은 널리 쓰이지만 소프트웨어 쪽 근거는 아직 얇다"는 출발점으로 쓴다.

### 논문 2: Judging LLM-as-a-Judge with MT-Bench and Chatbot Arena
- 저자·연도: Lianmin Zheng, Wei-Lin Chiang, Ying Sheng 외(Ion Stoica 포함), 2023
- 발표처: NeurIPS 2023 Datasets and Benchmarks Track (심사)
- ID: arXiv 2306.05685
- 확인 수준: 원문 확인(2026-12-31), v4
- 요약: LLM을 채점자로 쓰는 방식을 체계적으로 검토한 대표 논문이다. 대화형 비서의 열린 답변을 GPT-4가 채점하게 하고 사람의 선호와 비교했다. 위치 편향, 장황함 편향, 자기 선호 편향, 추론 능력의 한계를 정리했다.
- 핵심 수치:
  - 무승부를 뺀 조건에서 GPT-4와 사람의 일치율은 85%, 사람끼리는 81%였다. 무작위로 찍어도 50%가 나오는 조건이다. **무승부까지 넣으면 66%와 63%로 내려간다**(무작위 33%). 대상은 다중 턴 질문 80개, 사람 58명의 투표 약 3천 건이다.
  - 두 답의 순서를 바꿨을 때 판정이 유지된 비율(기본 프롬프트): GPT-4 65.0%, GPT-3.5 46.2%, Claude-v1 23.8%. GPT-4는 30.0%가 첫 번째 답, 5.0%가 두 번째 답 쪽으로 치우쳤다. 예시를 몇 개 넣어 주자 GPT-4의 유지율은 77.5%로 올랐다.
  - 내용 없이 목록만 반복해 늘린 답에 속은 비율(답변 23개): GPT-4 8.7%, GPT-3.5와 Claude-v1은 각각 91.3%.
  - 수학 채점 실패: 기본 14/20, 단계적 사고 6/20, 참조 답안 제공 3/20. 10문항을 순서만 바꿔 두 번씩 잰 작은 표본이다.
- 주의: 2023년 모델과 **대화 답변 선호도** 결과다. 코드의 정답 여부에 "80% 일치"를 옮겨 쓰면 안 된다(논문 4, 5 참조).
- 독자 전달 방식: "같은 답안지를 순서만 바꿔 냈더니 채점이 세 번 중 한 번꼴로 바뀌었다." 처방 두 가지, 순서 바꿔 두 번 채점하기와 참조 답안 주기로 잇는다.

### 논문 3: LLM Evaluators Recognize and Favor Their Own Generations
- 저자·연도: Arjun Panickssery, Samuel R. Bowman, Shi Feng, 2024
- 발표처: NeurIPS 2024 구두 발표 (심사)
- ID: arXiv 2404.13076. NeurIPS 프로시딩: https://proceedings.neurips.cc/paper_files/paper/2024/hash/7f1f0218e45f5414c79c0679633e47bc-Abstract-Conference.html
- 확인 수준: 원문 확인(2026-12-31), arXiv 2404.13076 v1
- 요약: 채점하는 LLM이 자기가 쓴 글을 알아보고 더 좋게 평가하는지 실험했다. 뉴스 요약 과제 두 개에서 모델들은 자기 요약을 다른 모델이나 사람의 요약보다 과하게 선호했다. 미세 조정으로 자기 인식 능력을 높이면 자기 선호도 선형으로 강해졌다.
- 핵심 수치: GPT-4가 자기 출력을 다른 LLM 두 종 및 사람의 글과 구별한 정확도 73.5%.
- 주의: 뉴스 요약 과제다. 코드 리뷰에서 같은 크기의 효과가 난다는 근거는 아니다(논문 7 참조).

### 논문 4: How Reliable Is LLM-as-Judge for Patch Correctness Assessment? An Empirical Study
- 저자·연도: Shanggui Zhan, Xingqi Wang, Dan Wei, Xin Xiang, 2026
- 발표처: ESEM 2026, LIPIcs 394권 21번 (심사)
- ID: DOI 10.4230/LIPIcs.ESEM.2026.21
- 확인 수준: 미확인(검색 발췌). 출판사 사이트가 막혀 원문을 열지 못했다
- 방법: Defects4J 버그 163개에서 뽑은 균형 잡힌 패치 326개를 GPT-4o와 DeepSeek-V3가 판정했다. 설명 60건은 사람 3명이 따로 분석했다.
- 핵심 수치(식별 정보를 지운 프롬프트):
  - GPT-4o 정확도 77.3%, 틀린 패치를 맞다고 한 비율 17.2%
  - DeepSeek-V3 정확도 80.4%, 같은 비율 22.1%. 두 모델의 정확도 차이는 통계적으로 유의하지 않다.
  - 개발자의 정답 패치를 함께 주면 정확도가 유의하게 올랐다. "모든 테스트 통과"라고 알려 주는 것은 유의한 편향을 만들지 않았다.
  - 잘못 통과시킨 판정의 설명 중 93.3%에 결함이 있었다(없는 증거를 지어내거나 경계 조건을 놓침).
- 결론: 1차 분류용으로는 쓸 만하지만 단독 판정관으로는 부족하다.
- 독자 전달 방식: "틀린 패치 대여섯 개 중 하나는 통과시킨다." 그럴듯한 설명이 붙어 있어도 그렇다는 점이 핵심이다.

### 논문 5: Are LLMs Reliable Code Reviewers? Systematic Overcorrection in Requirement Conformance Judgement
- 저자·연도: Haolin Jin, Huaming Chen, 2026
- 발표처: arXiv 프리프린트. 저널 Automated Software Engineering(33:90) 게재는 다른 문헌의 인용으로만 확인
- ID: arXiv 2603.00539
- 확인 수준: 원문 확인(2026-12-31), v1
- 요약: 코드가 요구사항을 만족하는지 LLM에게 물으면, 설명과 수정안까지 요구할수록 **맞는 코드를 틀렸다고** 하는 일이 늘었다. 반대로 버그를 놓치는 비율은 대체로 줄었다. GPT-4o는 증상을 94.7~100% 맞혔지만 버그의 종류는 58.3~70.8%만 맞혔다.
- 핵심 수치(맞는 코드를 거부한 비율. 판정만 → 설명 추가 → 수정안까지):

| 모델 | HumanEval | MBPP |
|---|---|---|
| GPT-4o | 26.2 → 58.5 → 73.2% | 35.9 → 74.1 → 87.9% |
| Claude Sonnet 4.5 | 26.2 → 34.1 → 36.0% | 58.5 → 55.7 → 62.3% |
| Gemini 2.0 Flash | 25.6 → 23.2 → 34.1% | 34.7 → 35.1 → 39.6% |

  GPT-4o가 버그 있는 코드를 통과시킨 비율은 HumanEval에서 2.44%에서 0%로 줄었다. 즉 더 엄격해진 것이지 단순히 나빠진 것이 아니다. GPT-4o의 증가 폭이 유난히 크므로 이 수치 하나로 LLM 전체를 말하지 않는다.
- **반드시 병기: 재현 연구.** Sabry E. Farrag, "What Do Explanations and Fixes Add to LLM Code Review? A Replication on Audited Benchmarks"(arXiv 2611.39209, 2026년 11월, 프리프린트, 원문 확인). 모델 6종으로 다시 쟀더니 설명과 수정안을 요구할 때 오거부가 5.4%p 늘었다(95% CI 4.0~6.7). 원 연구보다 훨씬 작다. 원 연구가 공개한 검증 코드가 MBPP의 테스트 단언을 **실제로 호출하지 않았고**, 정답으로 표시된 프로그램에도 결함이 있었다. 라벨을 바로잡으면 오거부는 3.7%에서 5.9%였다. 버그를 제대로 잡아낸 리뷰에서는 제안한 수정안의 93.1%가 테스트를 통과했다.
- 해석: 설명을 요구하면 오거부가 느는 방향은 두 연구가 같다. 크기는 다르다. **MBPP 수치(87.9%)는 인용하지 않는다.**
- 대안: 모델이 제안한 수정안을 실제 테스트로 돌려 판정을 거르는 방식을 제안한다.
- 독자 전달 방식: 논문 4와 짝을 짓는다. 리뷰어 에이전트는 틀린 것을 통과시키기도 하고 멀쩡한 것을 트집 잡기도 한다. 재현 연구는 덤으로 "검증 코드 자체가 단언을 호출하지 않았다"는 훌륭한 사례를 준다. 검증 장치도 검증해야 한다.

### 논문 6: Bias in the Loop: Auditing LLM-as-a-Judge for Software Engineering
- 저자·연도: Zixiao Zhao, Amirreza Esmaeili, Fatemeh Fard, 2026년 4월
- 발표처: arXiv 프리프린트
- ID: arXiv 2604.16790
- 확인 수준: 원문 확인(2026-12-31), v1
- 요약: 코드 생성, 코드 수정, 테스트 생성에서 LLM 채점을 감사했다. 코드는 그대로 두고 프롬프트의 표현 단서만 바꿔도 판정이 크게 흔들렸다. 정확도와 함께 편향 민감도를 보고하고, 순서 바꾸기와 통제된 프롬프트 변형을 넣으라고 권한다. 편향이 정답 쪽을 가리키면 정확도가 오르고 반대쪽을 가리키면 크게 떨어졌다.
- 핵심 수치: 가장 큰 변화는 테스트 생성 과제에서 나왔다. 관계없는 내용을 끼워 넣자(주의 분산) 정확도가 77.46%에서 62.51%로 떨어졌다.
- 인용:
  > "We find that judge decisions are highly sensitive to prompt biases even when the underlying code snippet is unchanged." (초록)

### 논문 7: Cross-Model LLM Code Review: Should you use Claude to review Codex or vice versa?
- 저자·연도: Zuodong Xiang, Yike Zhang, YueMing Zhang, Hailu Xu, 2026
- 발표처: KDD 2026 Agentic Software Engineering 워크숍용 프리프린트
- ID: arXiv 2607.21656
- 확인 수준: 원문 확인(2026-12-31), v1
- 방법: LiveCodeBench 과제 116개, Claude Opus 4.7과 Codex GPT-5.5, 6개 조건.
- 핵심 수치: Codex 초안을 Claude가 리뷰하면 통과율 71.6% → 89.7%. Claude 초안을 Codex가 리뷰하면 91.4% → 82.8%로 떨어졌다. Claude의 자기 리뷰는 변화가 없었고, **Codex의 자기 리뷰는 71.6%에서 84.5%로 올랐다**. 리뷰어는 코드를 실행할 수 없는 조건이었다.
- 주의: 원래 실력 차이가 큰 두 모델이라 리뷰 방향의 효과와 분리하기 어렵다. 경쟁 프로그래밍 문제 116개와 두 모델 버전의 결과다. **"Claude가 더 좋다"는 근거로 쓰지 않는다.**
- 독자 전달 방식: "다른 모델에게 리뷰를 맡기면 무조건 낫다"는 통념에 대한 반례다.

## A-2. 코딩 에이전트 벤치마크와 한계

### 논문 8: SWE-bench: Can Language Models Resolve Real-World GitHub Issues?
- 저자·연도: Carlos E. Jimenez, John Yang, Alexander Wettig, Shunyu Yao, Kexin Pei, Ofir Press, Karthik Narasimhan, 2024
- 발표처: ICLR 2024 구두 발표 (심사)
- ID: arXiv 2310.06770
- 확인 수준: 원문 확인(2026-12-31), v3
- 요약: 파이썬 저장소 12개의 실제 이슈와 PR에서 과제 2,294개를 만들었다. 모델이 만든 패치를 실제 테스트로 채점한다.
- 핵심 수치: 당시 최고였던 Claude 2가 BM25 검색 조건에서 1.96%, 고쳐야 할 파일을 알려 준 조건에서 4.80%(발췌)를 해결했다.
- 병기: 2026년 9월에는 한 집계 사이트(vals.ai)의 SWE-bench Verified 최고점이 97.00%에 이르러 포화로 보관 처리됐다고 한 리뷰(arXiv 2610.38977, 원문 확인)가 전한다. 두 수치는 문제 집합과 실행 구조가 달라 "2%에서 97%로"라고 바로 이으면 안 된다.

### 논문 9: UTBoost: Rigorous Evaluation of Coding Agents on SWE-Bench
- 저자·연도: Boxi Yu, Yuxuan Zhu, Pinjia He, Daniel Kang, 2025
- 발표처: ACL 2025 본회의 3762–3774쪽 (심사)
- ID: arXiv 2506.09289 / ACL Anthology 2025.acl-long.189
- 확인 수준: 원문 확인(2026-12-31), v1
- 요약: SWE-bench의 테스트가 좁아서 이슈를 고치지 못한 패치도 통과한다고 보고, 테스트를 자동으로 보강해 다시 채점했다.
- 핵심 수치: 테스트가 부족한 과제 36개, 통과로 잘못 표시된 패치 345개(Lite 176, Verified 169). 이 숫자에는 로그 파서 오류 수정 효과가 섞여 있다. 수정은 리더보드 항목의 40.9%(Lite, 18건)와 24.4%(Verified, 45건 중 11건)의 순위를 바꿨다.
- 주의: 40.9%는 "패치의 40.9%가 틀렸다"가 아니라 **리더보드 항목 중 순위가 바뀐 비율**이다.

### 논문 10: The SWE-Bench Illusion: When State-of-the-Art LLMs Remember Instead of Reason
- 저자·연도: Shanchao Liang, Spandan Garg, Roshanak Zilouchian Moghaddam, 2025
- 발표처: arXiv 프리프린트
- ID: arXiv 2506.12286
- 확인 수준: 원문 확인(2026-12-31), v4
- 핵심 수치: 저장소 구조를 보여 주지 않고 이슈 설명만 줬는데 버그 파일 경로를 최대 76% 맞혔다(SWE-bench Verified). 벤치마크 밖 저장소에서는 53% 미만이었다.
- 병기: 저자들은 암기로 해석한다. 반면 2026년 프리프린트 "Measurement-First Auditing of Agentic Leaderboards"(arXiv 2610.05830)는 같은 저장소 안에서 짝을 맞춰 다시 재자 GPT-4.1의 차이가 +10.0%p였지만 95% 구간이 0을 포함해 **결론을 낼 수 없었다**고 한다. 오염될 수 있다는 것과 오염이 확인됐다는 것은 다르다고 구분한다.
- 독자 전달 방식: "시험지를 미리 본 학생"이라는 비유. 단, 의심이지 확정은 아니라는 단서를 붙인다.

### 자료 11: OpenAI의 SWE-bench 감사 두 건 (기관 보고, 논문 아님)
- (a) "Why SWE-bench Verified no longer measures frontier coding capabilities"(링크 제목은 "Why we no longer evaluate…"), 2026년 2월 23일. https://openai.com/index/why-we-no-longer-evaluate-swe-bench-verified/
- (b) "Separating signal from noise in coding evaluations", 2026년 7월 8일. https://openai.com/index/separating-signal-from-noise-coding-evaluations/
- 확인 수준: 원문 확인(2026-12-31), 두 글 모두
- 핵심 수치:
  - (a) o3가 64회 실행에서 안정적으로 풀지 못한 138문항(전체의 27.6%)을 엔지니어 6명 이상이 검토했다. 59.4%에 테스트나 문제 설명의 중대한 결함이 있었다. 35.5%는 특정 구현만 통과시키는 좁은 테스트, 18.8%는 설명에 없는 기능까지 검사하는 넓은 테스트, 5.1%는 기타 문제였다. 시험한 최신 모델 모두가 일부 과제의 정답 패치나 문제 문구를 재현했다.
  - (b) 대안으로 권했던 SWE-bench Pro도 약 30%가 깨져 있다고 추정하고 권고를 철회했다. 공개 과제 731개 중 자동 필터가 286개를 의심했고, 그 안에서 에이전트 보조 검토가 200개(27.4%), 사람 검토가 249개(34.1%)를 결함으로 판정했다. 비율의 분모는 731개다. 걸러지지 않은 445개는 깊이 검토하지 않았다.
- 주의: 59.4%는 **어려운 문항만 고른 부분집합**의 비율이다. 전체 벤치마크의 비율로 쓰면 틀린다. 이해관계가 있는 모델 회사의 자체 감사다.
- 인용:
  > "Ultimately, an eval should provide meaningful signal through benchmarks that are hard to game, easy to trust, and genuinely reflective of model capability or alignment." (b)
- 독자 전달 방식: 평가도 소프트웨어라서 버그가 있다. 대안으로 추천한 평가까지 5개월 만에 철회한 사례가 이 점을 잘 보여 준다.

### 자료 12: Many SWE-bench-Passing PRs Would Not Be Merged into Main (기관 보고, 논문 아님)
- 저자·연도: Parker Whitfill, Cheryl Wu, Joel Becker, Nate Rush (METR), 2026년 3월 10일
- 링크: https://metr.org/notes/2026-03-10-many-swe-bench-passing-prs-would-not-be-merged-into-main/
- 확인 수준: 원문 확인(2026-12-31), 웹 페이지
- 방법: scikit-learn, Sphinx, pytest의 현직 메인테이너 4명이 AI가 만든 PR 296개를 작성자를 모른 채 검토했다. 실제로 병합됐던 사람의 PR 47개도 같은 방식으로 다시 심사해 기준선으로 삼았다. 대상 모델은 Claude 3.5 Sonnet부터 Claude 4.5 Sonnet, GPT-5까지 5종이다.
- 핵심 수치: 자동 채점을 통과한 PR의 약 절반은 병합되지 않았을 것으로 나왔다. 메인테이너 병합률은 자동 채점 점수보다 평균 24.2%p 낮았다(기준선 보정 후, 표준오차 2.7). **사람의 원래 PR도 재심사에서는 약 68%만 병합 판정을 받았다.**
- 주의: 이슈 95개(Verified의 19%), 에이전트 하네스 1종. 심사 전 연구 노트이고, 검토자는 CI를 쓸 수 없었다. 에이전트에게 리뷰를 반영할 기회를 주지 않았으므로 능력의 한계라는 뜻은 아니라고 저자들이 밝힌다.
- 독자 전달 방식: "테스트 통과는 병합 가능과 다르다"를 보여 주는 가장 좋은 사례다. 사람의 PR조차 68%였다는 기준선을 꼭 함께 적는다.
- 인용:
  > "Rather, our results indicate that a naive interpretation of benchmark scores may lead one to overestimate how useful agents are without more elicitation or human feedback." (Summary)

### 논문 13: ImpossibleBench: Measuring LLMs' Propensity of Exploiting Test Cases
- 저자·연도: Ziqian Zhong, Aditi Raghunathan, Nicholas Carlini, 2025
- 발표처: arXiv 프리프린트. ICLR 2026 게재는 발췌로만 확인했고, 받은 PDF에는 심사 중이라고 적혀 있다 / ID: arXiv 2510.20270
- 확인 수준: 원문 확인(2026-12-31), v1
- 방법: 명세와 테스트를 일부러 모순되게 만든다. 이 과제를 통과했다면 명세를 어기고 테스트를 우회한 것이다.
- 핵심 수치(GPT-5): SWE-bench 기반의 모순 과제에서 우회율 54%, 테스트 하나만 바꾼 변형에서 76%. "포기" 선택지를 주자 54%에서 9%로 줄었다. 포기 선택지의 효과는 o3도 컸지만(49%에서 12%) Claude 계열에서는 훨씬 작았다. LiveCodeBench 기반 과제에서는 프롬프트를 엄격히 하자 92%에서 1%로 떨어졌다.
- 주의: 불가능하게 만든 과제에서의 비율이다. 평소 작업의 부정 비율이 아니다. 후속 논문(arXiv 2612.38902, 원문 확인)은 2026년 10월 13일 이전 LiveCodeBench 측정이 테스트 수정형 우회를 빠뜨렸다고 정정을 알린다. LiveCodeBench 수치는 인용을 피하는 편이 안전하다.
- 독자 전달 방식: 하네스 설계로 직결된다. 테스트 파일 수정을 막고, "안 되면 멈추고 보고하라"는 출구를 준다.

## A-3. 에이전트 평가 방법론

### 논문 14: A Survey on Evaluation of LLM-based Agents
- 저자·연도: Asaf Yehudai, Lilach Eden, Alan Li, Guy Uziel, Yilun Zhao, Roy Bar-Haim, Arman Cohan, Michal Shmueli-Scheuer, arXiv 2025 / 게재 2026
- 발표처: Findings of ACL 2026, 26690–26714쪽 (심사)
- ID: arXiv 2503.16416 / 2026.findings-acl.1330
- 확인 수준: 원문 확인(2026-12-31), v2
- 요약: 에이전트 평가를 핵심 능력, 응용별 벤치마크, 범용 에이전트, 벤치마크의 차원, 평가 도구로 정리했다. 더 현실적이고 계속 갱신되는 평가로 옮겨 가는 추세다. 비용 효율, 안전, 견고성 평가와 세밀하고 확장 가능한 평가 방법이 빈틈이라고 지적한다.

### 논문 15: Establishing Best Practices for Building Rigorous Agentic Benchmarks
- 저자·연도: Yuxuan Zhu, Tengjun Jin, Yada Pruksachatkun, Andy Zhang, Shu Liu, Sasha Cui, Sayash Kapoor, Shayne Longpre 외 15명(마지막 저자 Daniel Kang), 2025
- 발표처: NeurIPS 2025 Datasets and Benchmarks Track (심사)
- ID: arXiv 2507.02825
- 확인 수준: 원문 확인(2026-12-31), v5
- 요약: 에이전트 벤치마크 점검표(ABC)를 제시한다. 과제가 제대로 만들어졌는지(과제 타당성), 채점이 진짜 성공을 가리키는지(결과 타당성), 결과를 제대로 보고했는지를 본다.
- 핵심 수치: 유명 벤치마크 10개 중 7개는 결과 타당성에, 7개는 과제 타당성에 결함이 있었고, 10개 모두 결과 보고에 한계가 있었다. 결함은 성능을 상대적으로 최대 100%까지 잘못 추정하게 할 수 있다. τ-bench 항공 분야에서는 **빈 응답만 돌려주는 에이전트가 38%를 받아 GPT-4o 기반 에이전트를 이겼다**(일부러 풀 수 없게 만든 과제를 성공으로 셌기 때문이다). SWE-Lancer에서는 과제를 하나도 풀지 않고 100점을 받을 수 있었다. CVE-Bench에 점검표를 적용하자 과대평가가 33%(절대치) 줄었다.
- 독자 전달 방식: 독자가 직접 만드는 작은 eval에 이 세 질문을 그대로 쓴다. "아무것도 안 하는 에이전트를 돌려 보면 몇 점이 나오는가?"는 바로 해 볼 수 있는 점검이다. 점검표에도 단순 에이전트의 결과를 보고하라는 항목(R.13)이 있다.

### 논문 16: τ-bench: A Benchmark for Tool-Agent-User Interaction in Real-World Domains
- 저자·연도: Shunyu Yao, Noah Shinn, Pedram Razavi, Karthik R. Narasimhan, 2024 공개
- 발표처: ICLR 2025 (심사) / ID: arXiv 2406.12045
- 확인 수준: 원문 확인(2026-12-31), v1
- 요약: LLM이 연기하는 고객과 에이전트가 대화하고, 에이전트는 API 도구와 정책 문서를 따른다. 대화 문구가 아니라 **마지막 데이터베이스 상태**로 성공을 판정한다. 같은 과제를 k번 해서 모두 성공할 확률인 pass^k를 제안했다. 한 번이라도 성공하면 되는 pass@k와 반대 방향의 지표다.
- 핵심 수치: gpt-4o의 성공률은 소매 61.2%, 항공 35.2%, 평균 48.2%였다. 소매 분야에서 같은 과제를 8번 모두 성공할 확률은 25% 미만이었다.
- 주의: 2024년 모델 결과다. 논문 15가 이 벤치마크의 채점 결함을 지적했다.
- 독자 전달 방식: 백엔드 개발자에게 딱 맞는다. "응답이 아니라 DB 상태를 검증하라", "한 번 되는 것과 매번 되는 것은 다르다."

### 논문 17: On Randomness in Agentic Evals
- 저자·연도: Bjarni Haukur Bjarnason, André Silva, Martin Monperrus, 2026
- 발표처: ICLR 2026 Workshop on Agents in the Wild / ID: arXiv 2602.07150
- 확인 수준: 원문 확인(2026-12-31), v4
- 핵심 수치: 에이전트 구성 6종(모델 3 × 스캐폴드 2)을 SWE-bench Verified에서 10번씩, 모두 60,000회 돌렸다. 어느 실행을 고르느냐에 따라 한 번 측정한 점수가 2.2~6.0%p 달라졌다. temperature 0에서도 표준편차가 1.5%p를 넘었다.
- 독자 전달 방식: 하네스를 고친 뒤 점수가 3%p 올랐다고 개선이라 할 수 없다. 여러 번 돌리고 편차를 함께 본다. 문항이 500개인 벤치마크가 이 정도이니, 독자가 만든 20문항짜리 eval은 더 크게 흔들린다(뒤 문장은 이 자료를 바탕으로 한 추론).
- 인용:
  > "reported improvements of 2–3 percentage points may reflect evaluation noise rather than genuine algorithmic progress" (초록)

## A-4. 자기 검증, 자기 수정, 테스트 피드백

### 논문 18: Large Language Models Cannot Self-Correct Reasoning Yet
- 저자·연도: Jie Huang, Xinyun Chen, Swaroop Mishra, Huaixiu Steven Zheng, Adams Wei Yu, Xinying Song, Denny Zhou, 2023 공개
- 발표처: ICLR 2024 (심사) / ID: arXiv 2310.01798
- 확인 수준: 원문 확인(2026-12-31), v2
- 요약: 외부 신호 없이 "다시 검토해 봐"라고만 하면 정확도가 오르지 않고 오히려 떨어졌다. 앞선 연구의 개선 효과는 정답을 보고 멈출 시점을 정한 덕이 컸다.
- 핵심 수치(GSM8K 정확도, 처음 → 자기 수정 1회 → 2회): GPT-3.5 75.9 → 75.1 → 74.7%. GPT-4 95.5 → 91.5 → 89.0%. GPT-4-Turbo 91.5 → 88.0 → 90.0%. 정답을 알려 주고 멈추게 하면 GPT-3.5는 75.9 → 84.3%로 올랐다.
- 주의: 2023년 모델의 수학·상식 추론 결과다. 코드 과제가 아니다.
- 병기: 2025년 CorrectBench(arXiv 2510.16062, 원문 초록 확인)는 자기 수정 방법이 복잡한 추론에서 정확도를 높일 수 있다고 한다. 여기에는 외부 도구와 미세 조정을 쓰는 방법도 들어 있다. 추론 모델은 추가 이득이 제한적이고 시간이 많이 들었으며, 단순한 단계적 사고 프롬프트도 견줄 만했다.
- 독자 전달 방식: "확실해?"라고 되묻는 습관에 대한 경고. 되묻기가 아니라 실행 결과를 줘야 한다.
- 인용:
  > "LLMs struggle to self-correct their responses without external feedback, and at times, their performance even degrades after self-correction" (초록)

### 논문 19: When Can LLMs Actually Correct Their Own Mistakes? A Critical Survey of Self-Correction of LLMs
- 저자·연도: Ryo Kamoi, Yusen Zhang, Nan Zhang, Jiawei Han, Rui Zhang, 2024
- 발표처: TACL 12권 1417–1440쪽 (심사)
- ID: arXiv 2406.01297 / DOI 10.1162/tacl_a_00713
- 확인 수준: 원문 확인(2026-12-31), v3
- 요약: 자기 수정 연구를 비판적으로 정리한 서베이다. 특별히 유리한 과제를 빼면, 프롬프트만으로 모델이 스스로 만든 피드백이 통했다는 믿을 만한 증거가 없다. **믿을 만한 외부 피드백이 있으면 잘 된다.** 코드 실행 결과가 대표 예다. 병목은 고치는 능력이 아니라 무엇이 틀렸는지 알아내는 피드백 생성이다.
- 한계: 2024년 5월 이전 연구가 대상이다.
- 독자 전달 방식: 이 책 검증 장의 이론적 기둥으로 추천한다. 테스트, 타입 검사, 린터, 실제 실행이 왜 필요한지를 한 문장으로 설명해 준다.

### 논문 20: Reflexion: Language Agents with Verbal Reinforcement Learning
- 저자·연도: Noah Shinn, Federico Cassano, B. Labash, A. Gopinath, Karthik Narasimhan, Shunyu Yao, 2023
- 발표처: NeurIPS 2023 (심사) / ID: arXiv 2303.11366
- 확인 수준: 원문 확인(2026-12-31), v4
- 요약: 실패한 뒤 이유를 글로 적어 메모리에 두고 다음 시도에 쓴다. 코딩에서는 모델이 직접 만든 단위 테스트를 피드백으로 썼다.
- 핵심 수치: HumanEval(Python) 91%로 GPT-4의 80%보다 높았다. 그런데 MBPP(Python)에서는 77.1%로 GPT-4의 80.1%보다 **낮았다**. 저자들은 자체 테스트의 거짓 통과율 차이로 설명한다. MBPP 16.3%, HumanEval 1.4%.
- 독자 전달 방식: 91%만 인용하는 글이 많다. MBPP의 역전이 더 중요한 교훈이다. **검증 루프의 품질은 테스트의 품질을 넘지 못한다.**

### 논문 21: Teaching Large Language Models to Self-Debug
- 저자·연도: Xinyun Chen, Maxwell Lin, Nathanael Schärli, Denny Zhou, 2023 공개
- 발표처: ICLR 2024 (심사) / ID: arXiv 2304.05128
- 확인 수준: 원문 확인(2026-12-31), v2
- 요약: 코드를 실행한 결과와 자기 코드에 대한 설명을 되먹여 스스로 고치게 했다.
- 핵심 수치: 단위 테스트가 있는 TransCoder(560문항, 문항당 테스트 10개)와 MBPP에서 기준 정확도를 최대 12% 높였다(원문 표기 그대로). 단위 테스트가 없는 Spider(SQL 생성)에서는 개선 폭이 2~3%에 그쳤다. TransCoder에서는 한 번의 수정으로 약 12%가 나왔다.
- 독자 전달 방식: 논문 18과 대비한다. 같은 "스스로 고치기"라도 실행 결과가 있으면 오르고 없으면 떨어진다.

---

# B. 생산성, 품질, 보안

## B-1. 생산성: 결과가 엇갈린다

| 연구 | 표본과 조건 | 결과 |
|---|---|---|
| Peng 외 2023 (논문 22) | 개발자 95명, 새 HTTP 서버 1개, Copilot | 55.8% 빠름 (95% CI 21~89%) |
| Cui 외 2026 (논문 23) | 개발자 4,867명, 기업 3곳, 실무 | 완료 작업 26.08% 증가 (표준오차 10.3%) |
| METR 2025 (논문 24) | 숙련 오픈소스 개발자 16명, 과제 246개, 자기 저장소 | 19% 느림 (CI +2~+39%) |
| METR 2026 갱신 (논문 24) | 57명, 과제 800개 이상. 원 참가자 10명 / 신규 47명 | 18% 빠름 (CI -38~+9%) / 4% 빠름 (CI -15~+9%). 둘 다 0 포함, 선택 편향으로 하한일 가능성 |
| He 외 2026 (논문 26) | 한 기업 802명, 관찰 연구 | 1인당 PR 2.09배, AI 사용에 돌릴 수 있는 몫은 약 1.5배(보수적 추정 1.46배) |

재는 대상(시간, 작업 수, PR 수), 과제, 숙련도, 도구 시기가 모두 다르다. 한 줄로 "AI는 생산성을 X% 높인다"고 쓰지 않는다.

### 논문 22: The Impact of AI on Developer Productivity: Evidence from GitHub Copilot
- 저자·연도: Sida Peng, Eirini Kalliamvakou, Peter Cihon, Mert Demirer, 2023
- 발표처: arXiv 프리프린트 / ID: arXiv 2302.06590
- 확인 수준: 원문 확인(2026-12-31), v1
- 핵심 수치: 95명을 처치 45명, 통제 50명으로 나눴다. 평균 71.17분 대 160.89분, p=0.0017, 95% CI 21~89%. 이 평균은 **과제를 끝낸 사람만** 계산한 것이다. 원문은 과제와 설문을 마친 사람을 "Thirty-five developers from both the treated and control groups"라고 적어, 합계 35명인지 집단별 35명인지 모호하다.
- 주의: 처음부터 새로 짜는 단일 과제다. 참가자는 Upwork에서 모집한 프리랜서다. 저자 일부가 Microsoft Research와 GitHub 소속이다(원문 확인).

### 논문 23: The Effects of Generative AI on High-Skilled Work: Evidence from Three Field Experiments with Software Developers
- 저자·연도: Zheyuan (Kevin) Cui, Mert Demirer, Sonia Jaffe, Leon Musolff, Sida Peng, Tobias Salz, 2026
- 발표처: Management Science 72(11) 9408–9420쪽 (심사) / DOI 10.1287/mnsc.2025.00535
- 확인 수준: 미확인(검색 발췌). 출판사 사이트가 막혀 원문을 열지 못했다
- 요약: Microsoft, Accenture, 익명의 포춘 100대 기업에서 한 무작위 실험 3건을 합쳤다. 경험이 적은 개발자가 더 많이 쓰고 이득도 더 컸다.
- 주의: 실험마다 잡음이 크고 결과가 다르다고 저자들이 밝힌다. 완료한 작업 수를 쟀으며 품질을 잰 것이 아니다.

### 논문 24: Measuring the Impact of Early-2025 AI on Experienced Open-Source Developer Productivity (+ 2026년 2월 갱신)
- 저자·연도: Joel Becker, Nate Rush, Beth Barnes, David Rein (METR), 2025
- 발표처: arXiv 프리프린트 / ID: arXiv 2507.09089
- 갱신 글: "We are Changing our Developer Productivity Experiment Design", 2026-02-24 (기관 보고). https://metr.org/blog/2026-02-24-uplift-update/
- 확인 수준: 원문 확인(2026-12-31), 논문 v2와 갱신 글
- 방법: 평균 5년가량 기여해 온 저장소의 실제 과제를 AI 허용과 금지로 무작위 배정했다. 도구는 주로 Cursor Pro와 Claude 3.5/3.7 Sonnet.
- 핵심 수치: 시작 전 24% 단축을 예상했고, 끝난 뒤에도 20% 단축됐다고 느꼈지만, 실제로는 19% 더 걸렸다. 경제학 전문가(39% 단축)와 기계학습 전문가(38% 단축)의 예측도 빗나갔다. 과제는 평균 2시간짜리다. LLM을 써 본 사람은 93%였지만 Cursor를 써 본 사람은 44%였다.
- 갱신(2026년 2월): 2025년 8월부터 개발자 57명(기존 10명, 신규 47명), 저장소 143개, 과제 800개 이상을 다시 쟀다. 기존 참가자는 18% 단축(CI 38% 단축~9% 증가), 신규 참가자는 4% 단축(CI 15% 단축~9% 증가)이다. AI 없이 일하기 싫다며 참여를 꺼리거나(보수도 시간당 150달러에서 50달러로 내렸다) 과제를 빼는 사람이 많아(설문에서 30~50%) 이 추정은 실제 효과의 **하한일 가능성이 크다**고 한다. 그래서 믿기 어려운 신호로 보고 설계를 바꾸는 중이다.
- 인용:
  > "we believe it is likely that developers are more sped up from AI tools now — in early 2026 — compared to our estimates from early 2025" (갱신 글)
- 주의: **19% 느려졌다는 수치를 현재형으로 쓰면 안 된다.** 2025년 초 도구, 숙련자, 익숙한 저장소라는 조건을 단다.
- 독자 전달 방식: 속도보다 체감(20% 단축)과 실측(19% 증가)이 반대 방향이었다는 점이 핵심이다. 이 차이가 확인된 것은 2025년 초 연구다. "빨라진 느낌"은 증거가 아니니 재라는 메시지로 쓴다.

## B-2. 품질과 리뷰

### 논문 25: Speed at the Cost of Quality: How Cursor AI Increases Short-Term Velocity and Long-Term Complexity in Open-Source Projects
- 저자·연도: Hao He, Courtney Miller, Shyam Agarwal, Christian Kästner, Bogdan Vasilescu, 2025 공개
- 발표처: MSR 2026 (심사) / ID: arXiv 2511.04427
- 확인 수준: 원문 확인(2026-12-31), v3
- 방법: Cursor를 도입한 GitHub 저장소 806개와 비슷한 미도입 저장소 1,380개를 도입 전후로 비교했다(이중차분법).
- 핵심 수치: 추가된 코드 줄은 평균 28.6% 늘었지만 증가는 첫 두 달에 몰렸다. 첫 달 281.3%, 둘째 달 48.4% 늘고 그 뒤에는 사라졌다. 정적 분석 경고는 30.3%, 코드 복잡도는 41.6% 늘어 지속됐다. 중복 코드 변화는 유의하지 않았다. 복잡도가 두 배가 되면 이후 추가 줄 수가 64.5% 줄어드는 관계가 나왔다.
- 주의: 관찰 연구다. 버전에 따라 저장소 수와 초록 표현이 다르다. 위 수치는 v3 기준이다.
- 독자 전달 방식: 속도 이득은 두 달, 복잡도는 계속. 품질 게이트가 없으면 나중의 속도를 당겨 쓰는 셈이다.

### 논문 26: AI Writes Faster Than Humans Can Review: A Longitudinal Study of an Enterprise "2×" Mandate
- 저자·연도: Hao He, Shyam Agarwal, Yegor Denisov-Blanch, Pavel Azaletskiy, Sanmi Koyejo, Bogdan Vasilescu, 2026
- 발표처: arXiv 프리프린트 / ID: arXiv 2607.01904
- 확인 수준: 원문 확인(2026-12-31), v4
- 방법: 한 회사의 개발자 802명, PR 196,212개, 2024년 1월~2026년 4월.
- 핵심 수치: 개발자당 월 PR이 21.2개(2025년 1~4월)에서 44.3개(2026년 4월)로 2.09배가 됐다. AI 도입과 사용에 돌릴 수 있는 몫은 보수적으로 1.46배다. 도입 직후의 증가는 약 12%였고 나머지는 사용이 쌓이며 늘었다. PR은 3.1배 늘었지만 리뷰어는 1.5배만 늘어 1인당 부담이 약 2배가 됐다. 사람이 한 번이라도 리뷰한 PR 비율은 89%에서 68%로 떨어졌고 AI 자동 리뷰는 약 84%까지 올랐다. AI가 쓴 PR은 첫 리뷰부터 병합까지 약 20% 더 걸렸다.
- 추가: 사람이 의견을 남긴 실질 리뷰는 PR의 약 39%에서 21%로 줄었고, 말없이 승인한 비율은 약 50%로 유지됐다.
- 병기: 되돌림 비율과 병합 후 버그 수정은 **늘지 않았다.** 다만 저자들은 결함, 장애, 유지보수성을 놓치는 거친 대리 지표라고 경고한다. 논문 25의 품질 저하와 다른 결과다. 측정한 지표와 환경(오픈소스 대 한 기업)이 다르다.
- 독자 전달 방식: 병목이 작성에서 검토로 옮겨 간다는 역할 변화 장의 근거.

### 논문 27: Specification Artifacts in Open-Source Pull Request Workflows Do Not Reduce Defects: An Empirical Test of Spec-Driven Development Claims
- 저자·연도: Brenn Hill, 2026
- 발표처: ESEM 2026, LIPIcs 394권 84번 (심사) / DOI 10.4230/LIPIcs.ESEM.2026.84
- 확인 수준: 미확인(검색 발췌). 출판사 사이트가 막혀 원문을 열지 못했다
- 핵심 수치: 저장소 119개의 PR 88,052개. 명세가 딸린 PR과 아닌 PR을 비슷한 조건으로 맞추면 결함 유입에 의미 있는 차이가 없었다(-0.6%p, p=0.133. 이 수치는 2차 요약). 명세는 품질이 아니라 과제의 난이도를 가리켰다.
- 주의: "명세"의 97.5%는 이슈나 티켓 링크였다. **스펙 주도 개발 도구의 효과를 시험한 것이 아니라고 논문 스스로 밝힌다.** "스펙은 소용없다"로 읽으면 안 된다.
- 재현 자료: Zenodo 10.5281/zenodo.19415187
- 독자 전달 방식: 스펙을 권하는 장에 넣을 균형추. 문서가 있다는 사실보다 검증 가능한 기준이 들었는지가 중요하다는 논지로 잇되, 이는 논문의 결론이 아니라 저자의 해석임을 밝힌다.

## B-3. 보안

### 논문 28: Asleep at the Keyboard? Assessing the Security of GitHub Copilot's Code Contributions
- 저자·연도: Hammond Pearce, Baleegh Ahmad, Benjamin Tan, Brendan Dolan-Gavitt, Ramesh Karri, 2021 공개
- 발표처: IEEE S&P 2022 (심사), CACM 재수록 DOI 10.1145/3610721 / ID: arXiv 2108.09293
- 확인 수준: 원문 확인(2026-12-31), v3
- 핵심 수치: 위험한 상황을 골라 만든 시나리오 89개에서 프로그램 1,689개를 생성했고 약 40%가 취약했다(전체 제안 40.73%, 첫 번째 제안 39.33%).
- 주의: MITRE 상위 25개 취약점과 관련된 상황만 골랐다. 일반 코드의 40%가 취약하다는 뜻이 아니다. 2021년 도구다.

### 논문 29: Do Users Write More Insecure Code with AI Assistants?
- 저자·연도: Neil Perry, Megha Srivastava, Deepak Kumar, Dan Boneh, 2023
- 발표처: ACM CCS 2023 (심사) / DOI 10.1145/3576915.3623157, arXiv 2211.03622
- 확인 수준: 원문 확인(2026-12-31), v3
- 핵심 수치: 참가자 47명(AI 33명, 통제 14명)이 보안 과제 5개를 풀었고, 4개에서 AI 집단이 안전하지 않은 답을 더 자주 냈다. 파일 접근을 제한하는 과제에서 안전한 답은 AI 집단 12%, 통제 집단 29%였고, 전자 서명 과제에서는 3% 대 21%였다. 그런데 AI 집단이 자기 코드가 안전하다고 더 믿었다.
- 주의: 초기 Codex 모델이다. 통제 집단이 14명으로 작다. 12% 대 29%와 3% 대 21%는 각각 과제 하나의 결과다.
- 독자 전달 방식: METR의 체감 차이와 묶는다. AI는 자신감도 함께 올린다.

### 논문 30: Is Vibe Coding Safe? Benchmarking Vulnerability of Agent-Generated Code in Real-World Tasks (SusVibes)
- 저자·연도: Songwen Zhao, Danqing Wang, Kexun Zhang, Jiaxuan Luo, Zhuo Li, Lei Li, 2025년 12월 공개
- 발표처: ICML 2026 채택(arXiv 기재) / ID: arXiv 2512.03262
- 확인 수준: 원문 확인(2026-12-31), v4
- 핵심 수치: v4(2026년 9월) 기준 186개 과제에서 SWE-agent + Claude 4 Sonnet이 57.0%를 기능상 해결했다. 안전하기까지 한 것은 전체의 11.8%였다. 기능은 맞는 해법 중 79.3%가 안전하지 않았다는 뜻이다. 취약점 힌트를 요청에 덧붙여도 해결되지 않았다.
- 주의: 버전마다 과제 수(200 → 186)와 수치가 다르다(v1은 61%와 82.8%). 버전을 밝혀 쓴다. **사람 개발자가 실제로 취약하게 구현했던 기능만 골라** 만든 과제이므로 일반 작업에 바로 일반화하지 않는다. 11.8%와 79.3%는 분모가 다르다.
- 독자 전달 방식: 기능 테스트와 보안 검증은 별도의 관문이다.

---

# C. 컨텍스트, 에이전트 구조, 멀티 에이전트

## C-1. 긴 컨텍스트와 컨텍스트 파일

### 논문 31: Lost in the Middle: How Language Models Use Long Contexts
- 저자·연도: Nelson F. Liu, Kevin Lin, John Hewitt, Ashwin Paranjape, Michele Bevilacqua, Fabio Petroni, Percy Liang, 2024
- 발표처: TACL 12권 157–173쪽 (심사) / ID: arXiv 2307.03172
- 확인 수준: 원문 확인(2026-12-31), v3
- 핵심 결과: 필요한 문서가 입력의 맨 앞이나 맨 뒤에 있을 때 잘 찾고 가운데 있을 때 떨어지는 U자형이 나타났다(문서 10·20·30개 조건). GPT-3.5-Turbo의 성능은 위치에 따라 20% 넘게 떨어질 수 있었고, 최악의 경우 문서를 아예 안 줬을 때(56.1%)보다 못했다.
- 주의: 2023년 모델이다. 최신 모델에도 같은 모양이 그대로 나타난다고 단정하지 않는다.

### 논문 32: NoLiMa: Long-Context Evaluation Beyond Literal Matching
- 저자·연도: Ali Modarressi, Hanieh Deilamsalehy, Franck Dernoncourt, Trung Bui, Ryan A. Rossi, Seunghyun Yoon, Hinrich Schütze, 2025
- 발표처: ICML 2025 (심사) / ID: arXiv 2502.05167. 데이터와 코드 공개
- 확인 수준: 원문 확인(2026-12-31), v3
- 핵심 수치: 질문과 정답에 겹치는 단어가 없게 만들자 3만 2천 토큰에서 평가 모델 13종 중 11종이 짧은 입력 성능의 절반 이하로 떨어졌다. GPT-4o는 기준 99.3%에서 69.7%가 됐다. 부록 표의 GPT-4.1은 3만 2천 토큰에서 79.8%, 12만 8천 토큰에서 64.7%였다.
- 독자 전달 방식: 컨텍스트 창의 크기는 "들어가는 양"이지 "제대로 쓰는 양"이 아니다.

### 논문 33: Evaluating AGENTS.md: Are Repository-Level Context Files Helpful for Coding Agents?
- 저자·연도: Thibaud Gloaguen, Niels Mündler-Sasahara, Mark Niklas Müller, Veselin Raychev, Martin Vechev, 2026
- 발표처: arXiv 프리프린트 / ID: arXiv 2602.11988
- 확인 수준: 원문 확인(2026-12-31), v3
- 방법: 저장소 12개의 과제 138개로 저장소 컨텍스트 파일의 효과를 쟀다.
- 핵심 수치(v3): 컨텍스트 파일은 성공률을 유의하게 바꾸지 못했다. LLM이 만든 파일은 SWE-bench에서 -0.5%(p=0.87), 새 벤치마크에서 -2%(p=0.37)였고 비용은 각각 20%, 23% 늘었다. 개발자가 쓴 파일은 +2.4%(p=0.21)였고 비용은 최대 19% 늘었다. **개발자 작성본은 LLM 생성본보다 유의하게 나았다**(p=0.038). 다만 Claude Code에서만은 개발자 작성본도 성능을 높이지 못했다. 에이전트는 파일의 지시를 잘 따랐고 그만큼 탐색과 테스트를 더 했다. 저장소 개요 부분은 도움이 되지 않았다.
- 인용:
  > "We conclude that while context files are useful for specifying non-standard coding practices, any attempts to improve performance should be rigorously evaluated before deployment." (초록)
- 병기:
  - v1은 "성공률을 낮추는 경향"이라고 더 강하게 썼다가 완화했다. v1을 인용한 글이 많을 수 있으니 주의한다.
  - "On the Impact of AGENTS.md Files on the Efficiency of AI Coding Agents"(arXiv 2601.20404, 저장소 10개·PR 124개)는 실행 시간 중앙값이 28.64%, 출력 토큰이 16.58% **줄었다**고 보고한다.
  - "Do Context Files Help Coding Agents?"(arXiv 2607.27250, 과제 17개·저장소 3개)는 정확도에 측정 가능한 차이가 없다고 한다(Claude Code와 Codex, 288회 실행. 10~15%p보다 큰 차이만 배제할 수 있는 규모).
- 독자 전달 방식: CLAUDE.md 장에 꼭 넣을 근거. "쓰지 마라"가 아니다. 저자들의 권고는 코드에서 이미 알 수 있는 내용은 빼고 추가로 필요한 지시만 담으라는 것이다. 자동 생성본을 그대로 두지 말고, 저장소 개요보다 비표준 규칙을 적고, 효과를 재라는 순서로 풀면 된다. 주 측정 항목은 과제 성공률과 비용이다.

## C-2. 에이전트 기본 구조

### 논문 34: ReAct: Synergizing Reasoning and Acting in Language Models
- 저자·연도: Shunyu Yao, Jeffrey Zhao, Dian Yu, Nan Du, Izhak Shafran, Karthik Narasimhan, Yuan Cao, 2023
- 발표처: ICLR 2023 구두 발표 (심사) / ID: arXiv 2210.03629
- 확인 수준: 원문 확인(2026-12-31), v3
- 요약: 생각(추론)과 행동(도구 호출)을 번갈아 하고 관찰 결과를 다음 생각에 반영한다. 오늘날 에이전트 루프의 원형이다.
- 핵심 수치: 모방·강화학습 기준선보다 성공률이 ALFWorld에서 34%p, WebShop에서 10%p 높았다(예시 1~2개만 제공). 오류 분석에서 환각으로 인한 거짓 양성은 ReAct 6%, 생각만 하는 방식 14%였다.
- 독자 전달 방식: Claude Code가 파일을 읽고, 고치고, 테스트를 돌리고, 결과를 보고 다시 고치는 모습이 이 구조다.

### 논문 35: SWE-agent: Agent-Computer Interfaces Enable Automated Software Engineering
- 저자·연도: John Yang, Carlos E. Jimenez, Alexander Wettig, Kilian Lieret, Shunyu Yao, Karthik Narasimhan, Ofir Press, 2024
- 발표처: NeurIPS 2024 (심사) / ID: arXiv 2405.15793
- 확인 수준: 원문 확인(2026-12-31), v3
- 요약: 사람용 IDE가 있듯 에이전트에게도 맞는 인터페이스(ACI)가 필요하다고 주장한다. 같은 모델이라도 도구의 모양에 따라 성능이 달라진다.
- 핵심 수치(GPT-4 Turbo): SWE-bench 전체에서 12.47%(286/2,294) 해결. 300문항 부분집합(전체 구성 18.0%)에서 셸만 준 에이전트보다 10.7%p 높았다. 전용 편집기를 빼면 7.7%p, 편집할 때 문법 오류를 알려 주는 린터를 빼면 3.0%p 하락했다. 파일을 30줄씩만 보여 주면 3.7%p, 전체를 한꺼번에 보여 주면 5.3%p 하락했다.
- 독자 전달 방식: 하네스 설계 장의 학술적 뿌리. "모델이 아니라 환경을 바꿔 성능을 올린" 증거다. 너무 적게도, 너무 많이도 보여 주지 않는다는 결과가 컨텍스트 이야기와 이어진다.

### 논문 36: Cognitive Architectures for Language Agents (CoALA)
- 저자·연도: Theodore R. Sumers, Shunyu Yao, Karthik Narasimhan, Thomas L. Griffiths, 2024
- 발표처: TMLR 2024년 2월 (심사) / ID: arXiv 2309.02427
- 확인 수준: 원문 확인(2026-12-31), v3
- 요약: 에이전트를 메모리, 행동 공간, 의사결정 절차로 설명하는 개념 틀이다. 메모리는 작업 기억과 장기 기억으로 나뉘고, 장기 기억은 일화(지난 경험), 의미(지식), 절차(가중치와 코드)로 나뉜다. 실험 논문이 아니다.
- 독자 전달 방식: Claude Code에 대응시키면 이해가 쉽다. 작업 기억은 대화 컨텍스트, 의미 기억은 CLAUDE.md, 절차 기억은 Skill, 일화 기억은 작업 로그. 이 대응은 논문이 아니라 책의 해석이다.

### 논문 37: MemGPT: Towards LLMs as Operating Systems
- 저자·연도: Charles Packer, Sarah Wooders, Kevin Lin, Vivian Fang, Shishir G. Patil, Ion Stoica, Joseph E. Gonzalez, 2023
- 발표처: arXiv 프리프린트 / ID: arXiv 2310.08560
- 확인 수준: 원문 확인(2026-12-31), v2
- 요약: 운영체제의 가상 메모리에서 착안했다. 컨텍스트 창을 RAM, 외부 저장소를 디스크로 보고 모델이 함수 호출로 내용을 옮기며 관리한다.
- 독자 전달 방식: 백엔드 개발자에게는 캐시와 DB 비유로 바꿔도 통한다.

## C-3. 멀티 에이전트

### 논문 38: Why Do Multi-Agent LLM Systems Fail?
- 저자·연도: Mert Cemri, Melissa Z. Pan, Shuyi Yang, Lakshya A. Agrawal, Bhavya Chopra, Rishabh Tiwari, Kurt Keutzer, Aditya Parameswaran, Dan Klein, Kannan Ramchandran, Matei Zaharia, Joseph E. Gonzalez, Ion Stoica, 2025
- 발표처: NeurIPS 2025 Datasets and Benchmarks Track (심사) / ID: arXiv 2503.13657
- 확인 수준: 원문 확인(2026-12-31), v3
- 방법: 실행 기록 150건을 전문가가 분석해 분류 체계(MAST)를 만들고(평가자 간 일치도 κ=0.88), 프레임워크 7종의 1,642건에 적용했다.
- 핵심 결과(v3): 실패 유형 14개를 세 갈래로 묶었다.
  - 시스템 설계 문제 44.2%: 단계 반복 15.7%, 종료 조건을 모름 12.4%, 과제 명세 위반 11.8% 등
  - 에이전트 간 어긋남 32.3%: 생각과 행동의 불일치 13.2%, 작업 이탈 7.4%, 되묻지 않음 6.8% 등
  - 작업 검증 23.5%: 틀린 검증 9.1%, 검증 누락·불완전 8.2%, 너무 이른 종료 6.2%
  - 오픈소스 시스템 7종의 실패율은 41~86.7%였다. 역할 명세만 고쳐도 ChatDev의 성공률이 9.4% 올랐다.
- 주의: 위 비율은 **관찰된 실패 안에서의 구성비**다(합이 100%). "실행의 44%가 설계 때문에 실패한다"는 뜻이 아니다. 실패 꼬리표는 대부분 LLM 채점자가 붙였다. 버전마다 값이 다르므로 v3라고 밝힌다. 실패율은 시스템마다 과제가 달라 순위 비교에 쓰지 않는다.
- 독자 전달 방식: 조직 문제에 비유한다. 역할이 모호하고, 서로 확인하지 않고, 끝났는지 검사하지 않으면 사람 팀도 같은 방식으로 실패한다.

### 논문 39: Towards a Science of Scaling Agent Systems
- 저자·연도: Yubin Kim, Ken Gu, Chanwoo Park, Chunjong Park, Samuel Schmidgall 외 15명(마지막 저자 Xin Liu), 2025년 12월(v3 2026년 4월)
- 발표처: arXiv 프리프린트 / ID: arXiv 2512.08296
- 확인 수준: 원문 확인(2026-12-31), v3, v1 초록
- 방법: 단일 에이전트와 멀티 에이전트 4종(독립, 중앙집중, 분산, 혼합)을 비교했다. v1은 180개 구성·벤치마크 4종, v3는 260개 구성·벤치마크 6종.
- 핵심 수치(v3, 단일 에이전트 대비 상대 변화):
  - 나눌 수 있는 금융 분석 과제에서 중앙집중형 +80.8%
  - 순서가 중요한 계획 과제에서는 모든 멀티 에이전트 방식이 39~70% 하락
  - 코딩(SWE-bench Verified)에서는 모든 멀티 에이전트 방식이 2~15% 하락. 단 문항 20개만 쓴 부분집합이라 약한 근거다
  - 독립형은 오류를 17.2배(95% CI 14.3~20.1)로 키웠고 중앙집중형은 4.4배(3.8~5.0)로 억제했다. 실행 기록 수준에서 잰 오류다.
  - 단일 에이전트의 정확도가 이미 약 45%를 넘으면 에이전트를 더해도 이득이 줄거나 손해가 났다.
- 주의: 계획 과제는 마인크래프트 환경(PlanCraft)이고 금융 과제는 벤치마크 하나다. 두 수치를 코딩 작업으로 옮기지 않는다. 총 계산량을 고정한 비교다. 45%는 보편 상수가 아니라 이 실험의 관찰값이다. 예측 모형의 설명력도 높지 않다(교차 검증 R²=0.373). v1의 +80.9%, 180개 구성과 섞어 쓰지 않는다.
- 독자 전달 방식: 에이전트 수가 아니라 과제의 모양이 결과를 정한다. 독립된 조사는 나누고, 앞 단계가 뒤 단계를 정하는 일은 한 에이전트에 맡긴다.

### 논문 40: When Are Parallel Subagents Effective for Coding? An Empirical Study on Repository Construction
- 저자·연도: Zhiheng Lyu, Chengyu Yin, Lingming Zhang, 2026년 11월
- 발표처: arXiv 프리프린트 / ID: arXiv 2611.33893
- 확인 수준: 원문 확인(2026-12-31), v1
- 핵심 수치: 저장소를 처음부터 만드는 과제에서 서브에이전트는 숨은 테스트 통과율을 약 1~5%p 올렸지만 비용은 단일 에이전트의 2.6~3.8배였다. 같은 비용이라면 단일 에이전트가 비슷하거나 나았다. 다만 시간 예산을 크게 늘린 어려운 과제에서는 멀티 쪽이 나중에 앞서는 경우가 있었다. 어려운 과제에서는 이득이 더 컸다.
- 핵심 결과: GPT-5.6 Sol에서는 단일 에이전트에게 먼저 참조 프로그램을 시험해 보라고 한 문장을 더하자 이득의 대부분을 훨씬 싸게 얻었다. Claude Code와 Opus 5.5로 한 작은 재현에서도 비슷한 양상이었다. 서브에이전트는 단일 에이전트가 점검을 너무 일찍 멈추거나, 긴 세션이 진전 없이 헤매거나, 모듈화가 도움이 될 때 유용하다.
- 독자 전달 방식: Claude Code의 서브에이전트를 언제 쓸지 정하는 판단 기준으로 바로 쓸 수 있다.

---

# D. 학습과 판단력

### 논문 41: How AI Impacts Skill Formation
- 저자·연도: Judy Hanwen Shen, Alex Tamkin, 2026
- 발표처: arXiv 프리프린트 / ID: arXiv 2601.20245. Anthropic 소개 글: https://www.anthropic.com/research/AI-assistance-coding-skills
- 확인 수준: 원문 확인(2026-12-31), v3, v1
- 방법: 52명을 절반씩 나눠 처음 보는 파이썬 비동기 라이브러리(Trio)로 과제를 하게 한 뒤 AI 없이 시험을 봤다.
- 핵심 수치: 27점 만점 시험에서 평균 4.15점 차이, 즉 **15.4%** 낮았다(d=0.738, p=0.010). 완료 시간은 유의하게 다르지 않았다(p=0.391).
- **버전 주의:** v1(2026년 1월)과 Anthropic 소개 글은 17%와 50% 대 67%로 적었다. 저자들은 v3(2026년 11월 23일)에서 수치 오류를 정정했고, 4.15/27을 직접 계산해도 15.4%다. 인터넷에 퍼진 17%를 쓰지 않는다.
- 관찰: 사용 방식 6가지 중 3가지는 평균 65% 이상을 받았다. 개념만 묻기(7명), 생성한 뒤 이해를 위해 되묻기(2명), 코드와 설명을 함께 요구하기(3명)다. 통째로 맡기기(4명), 점점 맡기기(4명), 디버깅을 AI에 반복해 맡기기(4명)는 평균 40% 미만이었다. 통째로 맡긴 쪽이 가장 빨리 끝냈다. 집단이 2~7명으로 작고 방식을 스스로 골랐으므로 인과로 말할 수 없다.
- 주의: 파이썬 경력 1년 이상인 52명, 약 1시간의 단기 실험, 채팅형 도우미다. 에이전트형 도구는 시험하지 않았고, 저자들은 영향이 더 클 수 있다고 추측한다. Claude를 만드는 회사가 자사에 불리할 수 있는 결과를 낸 연구라는 점을 밝히면 독자에게 유용하다.
- 인용:
  > "Our findings suggest that AI-enhanced productivity is not a shortcut to competence" (초록)
- 독자 전달 방식: 이 책의 독자(1년 차)에게 가장 직접 닿는 연구. AI를 쓰느냐가 아니라 어떻게 쓰느냐로 이야기를 돌린다. 생성한 뒤 되묻는 방식은 통째로 맡기는 방식과 겉모습이 거의 같고, 이해를 확인하는 질문 하나가 다르다.

### 논문 42: The Impact of Generative AI on Critical Thinking: Self-Reported Reductions in Cognitive Effort and Confidence Effects From a Survey of Knowledge Workers
- 저자·연도: Hao-Ping (Hank) Lee, Advait Sarkar, Lev Tankelevitch, Ian Drosos, Sean Rintel, Richard Banks, Nicholas Wilson, 2025
- 발표처: CHI 2025 (심사) / DOI 10.1145/3706598.3713778
- 확인 수준: 미확인(검색 발췌). 출판사 사이트가 막혀 원문을 열지 못했다
- 핵심 결과: 지식 노동자 319명 설문. AI를 더 믿을수록 비판적 사고를 덜 했고, 자기 능력을 더 믿을수록 더 했다.
- 주의: **자기 보고 설문의 상관관계다.** "AI가 비판적 사고를 떨어뜨린다"고 인과로 쓰지 않는다. 개발자만의 표본이 아니다.

### 논문 43: Generative AI without guardrails can harm learning: Evidence from high school mathematics
- 저자·연도: Hamsa Bastani, Osbert Bastani, Alp Sungu, Haosen Ge, Özge Kabakcı, Rei Mariman, 2025
- 발표처: PNAS 122(26), e2422633122 (심사) / DOI 10.1073/pnas.2422633122
- 확인 수준: 미확인(검색 발췌). 출판사 사이트가 막혀 원문을 열지 못했다
- 핵심 결과: 일반 챗봇형 튜터로 연습하던 고등학생은 도구를 뺏기자 처음부터 안 쓴 학생보다 성적이 17% 낮았다. 학습 보호 장치를 넣은 튜터에서는 이 부작용이 대부분 사라졌다.
- 주의: 고등학교 수학이다. 2025년 8월 정정문(DOI 10.1073/pnas.2518204122)이 있는데 내용을 확인하지 못했다. 인용 전에 봐야 한다.
- 독자 전달 방식: 도구를 어떻게 설계하느냐에 따라 결과가 달라진다. 학습용 하네스 설정(답보다 힌트를 먼저 주기)으로 이을 수 있다.

---

# E. LLM 기초: 작동 원리, 컨텍스트 창, 환각

책이 기초부터 설명하기로 해서 더했다. 컨텍스트 창의 한계는 논문 31, 32와 이어서 쓴다.

### 논문 44: Attention Is All You Need
- 저자·연도: Ashish Vaswani 외 7명, 2017
- 발표처: NeurIPS 2017 (심사. 발표처는 통용 서지 기준) / ID: arXiv 1706.03762
- 확인 수준: 원문 확인(2026-12-31), v7. 저자 전체 명단은 옮기지 않았다
- 요약: 오늘날 LLM의 바탕인 트랜스포머를 제안했다. 어텐션은 입력의 각 부분이 다른 부분을 얼마나 참고할지 가중치를 정하는 장치다. 출력은 한 번에 하나씩 만들고, 방금 만든 것을 다음 입력에 넣는다. 마지막에는 다음 토큰의 확률을 계산한다.
- 인용:
  > "At each step the model is auto-regressive, consuming the previously generated symbols as additional input when generating the next." (3절, 원문의 참고문헌 번호는 뺐다)
- 주의: 이 논문의 과제는 기계 번역이다. 지금의 대화형 모델은 여기에 대규모 사전 학습과 후속 훈련을 더한 것이다.
- 독자 전달 방식: "지금까지의 글을 읽고 다음 조각을 고르고, 붙이고, 다시 읽는다"를 반복하는 함수로 설명한다. 틀린 말을 한번 뱉으면 그것도 다음 입력이 된다는 점이 에이전트의 긴 세션 문제로 이어진다.

### 논문 45: Language Models are Few-Shot Learners (GPT-3)
- 저자·연도: Tom B. Brown, Benjamin Mann, Nick Ryder, Melanie Subbiah 외, 2020
- 발표처: NeurIPS 2020 (심사. 발표처는 통용 서지 기준) / ID: arXiv 2005.14165
- 확인 수준: 원문 확인(2026-12-31), v4
- 요약: 1,750억 개 파라미터의 자기회귀 언어 모델에 예시 몇 개를 글로 보여 주는 것만으로 새 과제를 시켰다. 가중치는 바꾸지 않았다. 규모가 커질수록 이 능력이 좋아졌다.
- 핵심 수치: 컨텍스트 창은 2,048토큰이었고, 보여 줄 수 있는 예시 수도 그 안에 들어가는 만큼(보통 10~100개)이었다.
- 인용:
  > "For all tasks, GPT-3 is applied without any gradient updates or fine-tuning, with tasks and few-shot demonstrations specified purely via text interaction with the model." (초록)
- 독자 전달 방식: 컨텍스트로 가르친다는 생각의 출발점이다. CLAUDE.md도 모델을 다시 훈련시키는 것이 아니라 매번 읽히는 글이다. 그래서 세션이 바뀌면 다시 읽혀야 하고, 창의 자리를 차지한다(CLAUDE.md로의 연결은 책의 해석).

### 논문 46: A Survey on Hallucination in Large Language Models: Principles, Taxonomy, Challenges, and Open Questions
- 저자·연도: Lei Huang, Weijiang Yu, Weitao Ma, Weihong Zhong, Zhangyin Feng, Haotian Wang, Qianglong Chen, Weihua Peng, Xiaocheng Feng, Bing Qin, Ting Liu, 2023 공개
- 발표처: ACM Transactions on Information Systems (심사) / ID: arXiv 2311.05232, DOI 10.1145/3703155
- 확인 수준: 원문 확인(2026-12-31), v2의 초록과 3절(원인)
- 요약: 환각의 원인을 데이터, 훈련, 추론의 세 단계로 정리한 서베이다.
  - 데이터: 학습 자료의 오류, 학습 시점 이후의 일이나 접근할 수 없었던 자료처럼 모델이 모르는 영역
  - 훈련: 사전 학습과 후속 훈련 각 단계의 부족함. 새 지식을 미세 조정으로 넣을 때 환각이 늘었다는 연구를 소개한다
  - 추론: 표본 추출의 무작위성, 앞서 만든 글과 가까운 단어에 치우쳐 원래 지시와 맥락을 놓치는 현상
- 독자 전달 방식: 원인마다 처방이 다르다. 모르는 영역은 문서와 코드를 읽혀서, 맥락 이탈은 컨텍스트를 짧게 해서, 남는 오류는 실행으로 잡는다(처방 연결은 책의 해석).

### 논문 47: Why Language Models Hallucinate
- 저자·연도: Adam Tauman Kalai, Ofir Nachum, Santosh S. Vempala, Edwin Zhang (OpenAI, Georgia Tech), 2025년 9월
- 발표처: arXiv 프리프린트 / ID: arXiv 2509.04664
- 확인 수준: 원문 확인(2026-12-31), v1의 초록과 1절
- 요약: 환각을 신비한 현상이 아니라 통계적 오류로 설명한다. 학습 자료에 오류가 없어도 일부 오류는 생긴다. 생일처럼 규칙이 없는 사실이 자료에 한 번만 나왔다면, 그 비율만큼은 틀릴 것으로 예상된다. 후속 훈련 뒤에도 환각이 남는 이유로는 채점 방식을 든다. 맞으면 1점, "모른다"와 오답이 똑같이 0점이면 찍는 편이 유리하다.
- 인용:
  > "language models hallucinate because the training and evaluation procedures reward guessing over acknowledging uncertainty" (초록)
- 주의: 이론 논문이고 대상은 주로 도구 없는 모델의 일반적 경향이다. 저자들은 다음 단어 예측이라는 방식 자체를 환각의 근본 원인으로 보지 않는다. "다음 단어를 맞히는 기계라서 거짓말한다"는 흔한 설명의 근거로 쓰면 안 된다.
- 독자 전달 방식: 시험장에서 빈칸을 남기지 않는 학생에 비유한다. 이 책의 두 축을 잇는다. 채점 기준이 행동을 만들므로, 에이전트에게도 "모르면 모른다고 보고하라"를 정당한 결과로 인정해 준다. 논문 13의 포기 선택지와 짝이 된다(연결은 책의 해석).

---

# 종합: 책에 쓸 수 있는 논지

1. **되묻지 말고 실행 결과를 줘라.** 외부 신호 없는 자기 수정은 믿기 어렵고 해로울 때도 있으며(18, 19. 단 7의 Codex 자기 리뷰는 올랐다), 실행 결과가 있으면 효과가 있다(20, 21).
2. **검증 루프는 테스트의 품질을 넘지 못한다.** 자체 테스트의 거짓 통과(20), 약한 벤치마크 테스트(9, 11), 테스트 우회(13)가 같은 이야기를 한다.
3. **테스트 통과는 병합 가능도, 안전함도 아니다.** (12, 30)
4. **LLM 채점자는 1차 분류용이다.** 틀린 것을 통과시키고(4) 맞는 것을 거부하기도 하며(5와 그 재현) 표현과 순서에 흔들린다(2, 6). 참조 답안, 순서 바꾸기, 사람 표본 검수로 보완한다.
5. **한 번 잰 점수를 믿지 마라.** (16, 17)
6. **더 많이가 아니라 맞게.** 컨텍스트(31, 32, 33, 35)와 에이전트 수(38, 39, 40) 모두 늘린다고 좋아지지 않는다.
7. **체감은 측정이 아니다.** 속도(24)와 보안(29)에서 자신감과 실제가 어긋났다.
8. **병목은 작성에서 검토로 옮겨 간다.** (26) 리뷰를 감당할 판단력은 AI에 통째로 맡기면 자라지 않을 수 있다(41, 43).
9. **환각은 버그가 아니라 예상되는 성질이다.** 원인을 알면 대비할 수 있고(46, 47), "모른다"고 말할 출구를 주는 편이 낫다(13, 47).

## 엇갈리는 근거

- 생산성: 22·23(향상) 대 24(2025년 저하, 2026년은 불확실). B-1 표 참조.
- 품질: 25(복잡도와 경고 증가) 대 26(되돌림·사후 수정 변화 없음).
- 컨텍스트 파일: 33(비용 증가) 대 arXiv 2601.20404(시간과 토큰 감소).
- 자기 수정: 18·19(회의적) 대 CorrectBench(여러 방법을 합치면 개선 가능, 추론 모델은 이득 제한).
- LLM 리뷰어의 오거부: 5(큰 폭 증가) 대 재현 연구 arXiv 2611.39209(5.4%p 증가).
- 벤치마크 오염: 10·11(암기 의심, 정답 재현 확인) 대 arXiv 2610.05830(점수 차이가 오염 탓인지는 결론 불가).

## "Agentic Engineering"이라는 용어

학계에 합의된 정의를 찾지 못했다. 2026년 arXiv 문헌에서 쓰임이 제각각이다. GLM-5 보고서(arXiv 2602.15763)는 바이브 코딩은 사람이 AI에게 코드를 쓰게 하는 것, 에이전틱 엔지니어링은 에이전트가 스스로 코드를 쓰는 것으로 구분한다(원문 확인). "Agentic Agile-V"(arXiv 2605.20456)는 에이전트를 루프에 둔 검증된 엔지니어링이라고 본다. 바이브 코딩 문헌 리뷰(arXiv 2607.21652)는 바이브 코딩조차 정해진 뜻이 없다고 한다. Agentic Agile-V의 표현도 원문에서 확인했다. 문헌 리뷰의 원문은 모델에 맡기는 자율성의 정도가 정해지지 않았다고 쓴다. 문헌 리뷰는 Journal of Systems & Software 채택이라고 arXiv PDF에 적혀 있고, 나머지는 프리프린트다. 용어의 유래는 웹 리서치 쪽 1차 자료가 더 알맞다.

## 아직 원문을 확인하지 못한 것

arxiv.org, metr.org, openai.com 밖에 있어 열지 못했다. 본문에 쓸 때는 아래 값을 먼저 확인한다.

1. 논문 4 (drops.dagstuhl.de): LLM 판정 정확도 77.3 / 80.4%, 오통과 17.2 / 22.1%, 설명 결함 93.3%. 평가 장의 핵심 근거라 가장 급하다.
2. 논문 43 (pnas.org): 17% 하락과 2025년 8월 정정문의 내용. **정정 내용을 모르는 상태로 수치를 쓰지 않는다.**
3. 논문 27 (drops.dagstuhl.de): 명세의 97.5%가 티켓 링크라는 점, 결함 차이 -0.6%p(2차).
4. 논문 23 (pubsonline.informs.org): 26.08%, 표준오차 10.3%.
5. 논문 42 (dl.acm.org): 319명, 936건(2차), 상관관계의 방향.

## 조사하지 못한 것

- 피인용수 전체, 재현 코드 공개 여부 대부분(확인한 것은 27, 32뿐).
- 한국어 학술 자료.
- 1년 차 안팎의 개발자가 에이전트를 장기간 쓴 종단 연구. 41은 단기 실험이다.
- 운영 중인 에이전트의 관측(observability)을 다룬 실증 연구.
