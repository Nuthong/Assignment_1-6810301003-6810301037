# AI_LOG

| Date | Who | Tool | What it produced | How it was verified | Kept or rejected |
|---|---|---|---|---|---|
| 2026-12-09 | A และ B | ร่างตัวอย่างจากผู้สอน (`1.2_sample_draft_reply.md`) | ร่าง `findByRating` พร้อม Javadoc และเทสต์ 2 ข้อ | เทียบกับสัญญาใน commit `223ade2` ร่าง WIP `b113ecd` ผ่าน 44 เทสต์ หลังเพิ่มเทสต์จากสัญญา 4 ข้อ ได้ 48 เทสต์ โดยล้มเหลว 3 ข้อเรื่องลำดับหนัง รายการที่แก้ไขได้ และการรับ `null` | เก็บเทสต์กรองหนังเรต R และข้อเสนอ `@see` เชื่อมสองเมธอด ตัดเทสต์ที่คาดว่า `null` จะคืนหนังทุกเรื่อง และแก้พฤติกรรมทั้งสามข้อให้ตรงสัญญา |
| 2026-12-09 | B | ChatGPT | ช่วยร่างเทสต์ 4 กรณีและ implementation ของ `findByRating` ช่วยอ่านผล Maven และร่างข้อความสำหรับ `docs/A1.md` | เทียบโค้ดกับสัญญา `223ade2` แล้วรันเทสต์กับร่าง WIP และฉบับแก้ ผล `.\mvnw.cmd -B verify` ของฉบับแก้คือ 47 เทสต์ผ่าน, JaCoCo ผ่าน และ Checkstyle 0 violations | ใช้เทสต์และ implementation ที่ตรวจแล้วในงาน A1 ส่วนข้อความใน `docs/A1.md` อ้างอิงผลรันจริง |
| 2026-12-17 | Nuthong | Codex | Fixed import ordering, indentation, spacing and Javadoc in MovieSteps.java. Assisted with PR documentation. | Maven verify passed all 49 tests, JaCoCo passed and Checkstyle reported 0 violations. | Kept the formatting and documentation improvements. |
| 2026-12-18 | Nuthong | Codex | Assisted in drafting the Iteration 0 README, organizing evidence links, and updating the project summary in PM-A1.md. | Compared story points, backlog ranks, feature files, and storyboard paths against repository evidence. | Kept the revised README and updated project summary. |
| 2026-12-18 | nanthakornamphanan | ChatGPT | ช่วยปรับคำใน README และแผน PM ให้อ่านง่าย | เทียบข้อความกับ PR #10, PR #11 และสถานะ Stories ใน GitHub | เก็บการแก้สำนวนและสถานะที่ตรวจได้ |
