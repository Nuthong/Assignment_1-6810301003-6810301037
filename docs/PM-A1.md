# Assignment 1 — Iteration 0

[GitHub Project — Assignment 1](https://github.com/users/Nuthong/projects/2/views/2) (team project).

## Product vision

Rotten Potatoes helps movie viewers find titles in a catalog by rating, release date, and title so they can decide what to watch. This is the team's draft vision. Nuthong confirmed all six stories and their backlog order in team chat on 2026-12-18. The decisions are recorded in issues #2–#7.

## Story backlog

Six user stories. Points are team estimates. Nuthong confirmed the backlog order. Each issue contains acceptance criteria and a storyboard reference.

| Rank | Story | Points | Evidence and status |
| ---: | --- | ---: | --- |
| 1 | [US01 – Filter movies by rating](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/issues/2) | 2 | A1 domain filtering merged. UI story acceptance pending. |
| 2 | [US02 – Sort movies newest first](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/issues/3) | 2 | Existing sorting feature and tests. Story acceptance pending. |
| 3 | [US06 – Clear the rating filter](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/issues/7) | 1 | Show all in L3 Lo-Fi. Implementation and acceptance pending. |
| 4 | [US03 – Search by part of a movie title](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/issues/4) | 3 | Requirements confirmed. See the team board for the assigned story owner. |
| 5 | [US04 – View movie details](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/issues/5) | 2 | Domain movie lookup scenarios merged in [PR #9](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/pull/9). Customer proxy acceptance and UI navigation verification are pending. |
| 6 | [US05 – Filter movies by release year](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/issues/6) | 3 | Requirements confirmed. See the team board for the assigned story owner. |

**Proposed scope:** 13 points. **Confirmed Velocity:** 0 points recorded pending evidence of customer acceptance and passing happy/sad CI scenarios. No due date is recorded until the team confirms the current submission deadline.

## Kanban and ownership

Use the [Kanban board](https://github.com/users/Nuthong/projects/2/views/1) to track flow and [PM Backlog](https://github.com/users/Nuthong/projects/2/views/2) for issue owners, points and rank. All six cards are in Backlog after confirmation. Order: US01 → US02 → US06 → US03 → US04 → US05. Story owners in GitHub Projects: Nuthong tracks US01, US02 and US05; nanthakornamphanan tracks US03, US04 and US06.

| Work item | Owner / reviewer | Completion evidence |
| --- | --- | --- |
| Six Lo-Fi storyboards and links | North prepared the drawings; pair checks the issue links. | Six storyboards on main and linked from issues #2–#7. |
| US04 domain scenarios | nanthakornamphanan took on Feature 3 (US04); Nuthong opened PR #9. | PR #9 merged and both checks passed. UI navigation and customer acceptance are separate. |
| PM board and risk tracking | nanthakornamphanan manages the Kanban board and risk register. Nuthong approved PR #10. | Six cards with estimates and rank; risk scores are proposed for team review. |
| Customer proxy decisions | Nuthong and nanthakornamphanan. | Nuthong confirmed all six stories and their original order in team chat on 2026-12-18. |
| README and AI log | Nuthong opened PR #11 for README; nanthakornamphanan opened PR #13 for PM AI disclosure. Both PRs merged. | README links work and CI, includes references and records actual velocity. |
| Cross-team review and presentation | Both partners; confirm who leads each part. | Review notes, follow-up actions, and presentation materials. |

## Responsibilities and evidence

| Item | State / evidence |
| --- | --- |
| Story owner and due date | All six stories have an assignee on the team board. The submission deadline is pending confirmation. |
| Storyboards 01–06 | North prepared the drawings. [All six images](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/tree/main/docs/lofi) are on main and linked from Issues #2–#7. |
| Customer proxy | Our Assignment 1 pair serves as the customer proxy (Nuthong and nanthakornamphanan). Nuthong confirmed the stories and rank on 2026-12-18. See issues #2–#7. Record final acceptance separately after reviewing the delivered story. |
| Happy and sad scenarios | [Filter](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/blob/main/src/test/resources/features/movie_filter.feature) and [sort](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/blob/main/src/test/resources/features/movie_sort.feature) and [movie details](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/blob/main/src/test/resources/features/movie_details.feature) are on main. [PR #9](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/pull/9) merged with two passing checks. [Six Lo-Fi storyboards](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/tree/main/docs/lofi) are linked from their respective issues. |
| Repo and CI | [Repository](https://github.com/Nuthong/Assignment_1-6810301003-6810301037), [A1 PR #1](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/pull/1), [GitHub Actions](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/actions), and [A1 critique](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/blob/main/docs/A1.md). |
| Cross-team review | Partner, date, review link and follow-up actions pending. Present the results in the next scheduled class. |
| Project summary | [Iteration 0 summary, references and AI-use disclosure](../README.md) |

## Status rules

Icebox → Backlog once the customer proxy confirms the story and the team estimates it. Started when development begins. Finished after code and tests pass. Delivered after merge and passing CI. Accepted after the customer proxy accepts the result. Count only accepted stories with passing happy/sad scenarios for Velocity.

## Risk register

Proposed scoring for team review: likelihood and impact each use 1 (low), 2 (medium), or 3 (high). Score = likelihood × impact. Scores 1–2 are low, 3–4 medium, and 6–9 high.

| Risk | Likelihood | Impact | Score | Proposed owner | Mitigation / trigger |
| --- | ---: | ---: | ---: | --- | --- |
| Final acceptance takes longer than planned | 2 | 3 | **6 — High** | Both partners | Review each delivered story against its acceptance criteria and record the decision in the issue. Only accepted stories count toward velocity. |
| Cross-team review or presentation preparation slips | 2 | 3 | **6 — High** | Both partners | Agree on a review slot and share the repo, board, and storyboards before the meeting. |
| CI regresses after a later change | 2 | 3 | **6 — High** | PR author and reviewer | Run verify and check the latest commit's CI before merging. PR #9 already passed. |
| Storyboards and acceptance criteria diverge | 2 | 2 | **4 — Medium** | North and the pair | Compare each issue with its storyboard; record domain and UI coverage separately. |
| A reviewer cannot access the board | 1 | 3 | **3 — Medium** | Nuthong | Ask the reviewer to open the linked team board before the review. |

**Closed risk — late customer proxy confirmation.** Initial score: **9 (3 × 3)**. Nuthong confirmed all six stories and their order on 2026-12-18. The decision is recorded in [Issues #2–#7](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/issues). The initial score stays here as a historical record.

## References and AI use

Sources for this plan: Week 5 lecture and the instructor's updated six-story announcement; [A1 critique](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/blob/main/docs/A1.md); [L3 passport](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/blob/main/docs/L3.md). ChatGPT helped draft the PM tracking text, initial estimates and risk register. The team should verify them against its evidence before submission.
