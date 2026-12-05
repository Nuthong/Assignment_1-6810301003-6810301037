Tool: GPT-Sol High
Date: 5-12-2026
Prompt: docs/ai/l4-prompt.txt

## 1. Black-box test cases

| ID | Method | Input | Expected result | Partition or boundary covered |
|---|---|---|---|---|
| TC-01 | `requiresRating` | `1968-10-31` | `false` | Last day before ratings are required |
| TC-02 | `requiresRating` | `1968-11-01` | `true` | First day ratings are required |
| TC-03 | `requiresRating` | `1997-12-20` | `true` | Representative date after the boundary |
| TC-04 | `requiresRating` | `null` | Throws `NullPointerException` | Null date |
| TC-05 | `isAllowed` | `1968-10-31`, `null` | `true` | Last day before the boundary, no rating |
| TC-06 | `isAllowed` | `1968-10-31`, `G` | `true` | Last day before the boundary, rating present |
| TC-07 | `isAllowed` | `1968-11-01`, `null` | `false` is implied by the class policy. The method’s `@return` does not explicitly promise it. | First day at the boundary, no rating |
| TC-08 | `isAllowed` | `1968-11-01`, `G` | `true` | First day at the boundary, rating present |
| TC-09 | `isAllowed` | `1997-12-20`, `null` | `false` is implied by the class policy. The method’s `@return` does not explicitly promise it. | Representative date after the boundary, no rating |
| TC-10 | `isAllowed` | `1997-12-20`, `PG` | `true` | Representative date after the boundary, rating present |
| TC-11 | `isAllowed` | `null`, `null` | Throws `NullPointerException` | Null date, no rating |
| TC-12 | `isAllowed` | `null`, `G` | Throws `NullPointerException` | Null date, rating present |

## 2. Partitions and boundary values

- **`requiresRating`** has three date partitions: before `1968-11-01`, on or after `1968-11-01`, and `null`. The boundary pair is `1968-10-31` and `1968-11-01`. The date `1997-12-20` checks that the rule still applies well after its start.
- **`isAllowed`** uses the same date partitions and boundary pair, crossed with two rating partitions: `null` and any non-null rating. The contract treats all non-null ratings alike. The null date is tested with both rating states because the exception applies in either case.

## 3. Undecided cases and assumptions

- **Boolean result for TC-07 and TC-09.** The class Javadoc says a rating is required on or after `1968-11-01`, so `false` follows from the stated policy. The `isAllowed` method’s `@return` only states when it returns `true`. These rows flag the gap before treating `false` as an explicit method-level expectation.
- **Exception messages.** Both methods specify `NullPointerException` for a null date. The message text is unspecified.
- **Other movie rules.** The contract assigns the minimum release year to `Movie` and gives `ReleasePolicy` no rule about which specific rating is appropriate for a movie. The table checks rating presence only.
- **Assumptions.** No additional behavioral assumptions were used. `1997-12-20`, `G`, and `PG` are representative inputs chosen from the stated partitions.