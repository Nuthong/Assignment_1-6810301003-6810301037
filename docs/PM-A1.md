# Assignment 1 — Iteration 0

[GitHub Project — Assignment 1](https://github.com/users/Nuthong/projects/2/views/2) (team project).

## Product vision

Rotten Potatoes ช่วยให้คนดูเลือกหนังตามเรต ชื่อ และปีฉายได้ง่ายขึ้น คู่ของเรายังรอยืนยันเป้าหมายนี้ในบทบาท Customer Proxy

## Story backlog

ทีมมี 6 Stories แต่ละ Issue มีเกณฑ์รับงานและลิงก์ภาพ คะแนนและลำดับเป็นข้อเสนอของทีม

| Rank | Story | Points | Evidence and status |
| ---: | --- | ---: | --- |
| 1 | [US01 – Filter movies by rating](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/issues/2) | 2 | A1 domain filtering merged. UI story acceptance pending. |
| 2 | [US02 – Sort movies newest first](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/issues/3) | 2 | Existing sorting feature and tests. Story acceptance pending. |
| 3 | [US06 – Clear the rating filter](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/issues/7) | 1 | Show all in L3 Lo-Fi. Implementation and acceptance pending. |
| 4 | [US03 – Search by part of a movie title](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/issues/4) | 3 | Proposed story. Customer proxy confirmation pending. |
| 5 | [US04 – View movie details](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/issues/5) | 2 | Domain movie lookup scenarios merged in [PR #9](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/pull/9). Customer proxy acceptance and UI navigation verification are pending. |
| 6 | [US05 – Filter movies by release year](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/issues/6) | 3 | Proposed story. Customer proxy confirmation pending. |

**Proposed scope:** 13 points. **Confirmed Velocity:** 0 points recorded pending evidence of customer acceptance and passing happy/sad CI scenarios. No due date is recorded until the team confirms the current submission deadline.

## Kanban and ownership

Use the [Kanban board](https://github.com/users/Nuthong/projects/2/views/1) to track flow and [PM Backlog](https://github.com/users/Nuthong/projects/2/views/2) for issue owners, points and rank. The six story cards start in Icebox pending customer proxy confirmation. Set the issue assignee after the team agrees who will implement that story.

| Work item | Owner / reviewer | Completion evidence |
| --- | --- | --- |
| Six Lo-Fi storyboards and links | North prepared the drawings; pair checks the issue links. | Six storyboards on main and linked from issues #2–#7. |
| US04 domain scenarios | Nuthong opened PR #9; pair reviews the evidence. | PR #9 merged and both checks passed. UI navigation and customer acceptance are separate. |
| PM board and risk tracking | nanthakornamphanan ดูแลบอร์ดและตารางความเสี่ยง Nuthong ตรวจ PR #10 แล้ว | บอร์ดมีครบ 6 การ์ดพร้อมคะแนนและลำดับ คะแนนความเสี่ยงเป็นค่าที่เสนอไว้ |
| Customer proxy decisions | Nuthong and nanthakornamphanan. | Record who confirmed each story, when, what was agreed, and the evidence link. |
| README and AI log | Nuthong เปิด PR #11 สำหรับสรุปงานและ AI log ซึ่งรวมเข้า main แล้ว | README links work and CI, includes references and records actual velocity. |
| Cross-team review and presentation | Both partners; confirm who leads each part. | Review notes, follow-up actions, and presentation materials. |

## Responsibilities and evidence

| Item | State / evidence |
| --- | --- |
| Story owner and due date | ยังรอตกลงผู้รับผิดชอบและกำหนดส่งราย Story |
| Storyboards 01–06 | North prepared the drawings. [All six images](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/tree/main/docs/lofi) are on main and linked from Issues #2–#7. |
| Customer proxy | Our Assignment 1 pair serves as the customer proxy (Nuthong and nanthakornamphanan). Record which partner confirmed each story and its priority, the date, and an evidence link. Record final acceptance separately after reviewing the delivered story. |
| Happy and sad scenarios | [Filter](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/blob/main/src/test/resources/features/movie_filter.feature) and [sort](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/blob/main/src/test/resources/features/movie_sort.feature) and [movie details](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/blob/main/src/test/resources/features/movie_details.feature) are on main. [PR #9](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/pull/9) merged with two passing checks. [Six Lo-Fi storyboards](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/tree/main/docs/lofi) are linked from their respective issues. |
| Repo and CI | [Repository](https://github.com/Nuthong/Assignment_1-6810301003-6810301037), [A1 PR #1](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/pull/1), [GitHub Actions](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/actions), and [A1 critique](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/blob/main/docs/A1.md). |
| Cross-team review | ยังไม่มีผลรีวิวข้ามคู่ที่บันทึกใน repo |
| Project summary | [Iteration 0 summary, references and AI-use disclosure](../README.md) |

## Status rules

Icebox → Backlog once the customer proxy confirms the story and the team estimates it. Started when development begins. Finished after code and tests pass. Delivered after merge and passing CI. Accepted after the customer proxy accepts the result. Count only accepted stories with passing happy/sad scenarios for Velocity.

## Risk register

ให้คะแนนโอกาสเกิดและผลกระทบอย่างละ 1–3 (ต่ำ ปานกลาง สูง) แล้วคูณกัน คะแนน 1–2 คือความเสี่ยงต่ำ 3–4 คือปานกลาง และ 6–9 คือสูง คะแนนในตารางเป็นข้อเสนอของทีม

| Risk | Likelihood | Impact | Score | Proposed owner | Mitigation / trigger |
| --- | ---: | ---: | ---: | --- | --- |
| Customer proxy confirmation is delayed | 3 | 3 | **9 — High** | Both partners | Confirm the six stories and rank, and record the decision before moving cards to Backlog. |
| Cross-team review or presentation preparation slips | 2 | 3 | **6 — High** | Both partners | Agree on a review slot and share the repo, board, and storyboards before the meeting. |
| CI regresses after a later change | 2 | 3 | **6 — High** | PR author and reviewer | Run verify and check the latest commit's CI before merging. PR #9 already passed. |
| Storyboards and acceptance criteria diverge | 2 | 2 | **4 — Medium** | North and the pair | Compare each issue with its storyboard; record domain and UI coverage separately. |
| A reviewer cannot access the board | 1 | 3 | **3 — Medium** | Nuthong | Ask the reviewer to open the linked team board before the review. |

## References and AI use

Sources for this plan: Week 5 lecture and the instructor's updated six-story announcement; [A1 critique](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/blob/main/docs/A1.md); [L3 passport](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/blob/main/docs/L3.md). ChatGPT ช่วยร่างแผน PM คะแนนตั้งต้น และตารางความเสี่ยง ดูรายละเอียดใน [AI log](AI_LOG.md)
