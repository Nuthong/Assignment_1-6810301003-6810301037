# Rotten Potatoes — Iteration 0

[![CI](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/actions/workflows/ci.yml)

วิชา 310-2205 Software Engineering • ผู้ดูแล Repository นี้ [Nuthong](https://github.com/Nuthong) และ [nanthakornamphanan](https://github.com/nanthakornamphanan)

## เป้าหมายและขอบเขต

Rotten Potatoes ช่วยผู้ชมเลือกภาพยนตร์จากเรต ชื่อ และปีฉาย โจทย์ตั้งต้นคือผู้ปกครองต้องเปิดดูหนังทีละเรื่องเพื่อหาเรตที่เหมาะกับลูก จึงเสนอให้กรองได้จากหน้ารายการ

[โจทย์ตั้งต้นและคำถามสำหรับลูกค้า](docs/intent/movie-filter.md) เป็นร่างสำหรับหารือ วันที่ 18 ธันวาคม 2026 Nuthong ยืนยัน Story ทั้ง 6 ข้อและลำดับเดิมในบทบาท Customer Proxy ทีมบันทึกผลไว้ใน Issues #2–#7

## User Stories และ Lo-Fi Storyboards

แต่ละ Issue มีเกณฑ์ยอมรับและตัวอย่างผลที่คาดหวัง Points เป็นค่าประเมินของทีม ส่วน Rank เป็นลำดับที่ Customer Proxy ยืนยันแล้ว

| Story และ Acceptance Criteria | Points | Rank | Storyboard |
|---|---:|---:|---|
| [US01 – Filter by rating](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/issues/2) | 2 | 1 | [ภาพ US01](docs/lofi/rp-filter-by-rating.jpg) |
| [US02 – Sort newest first](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/issues/3) | 2 | 2 | [ภาพ US02](docs/lofi/rp-sort-newest.jpg) |
| [US03 – Search by part of a title](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/issues/4) | 3 | 4 | [ภาพ US03](docs/lofi/rp-search-title.jpg) |
| [US04 – View movie details](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/issues/5) | 2 | 5 | [ภาพ US04](docs/lofi/rp-movie-details.jpg) |
| [US05 – Filter by release year](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/issues/6) | 3 | 6 | [ภาพ US05](docs/lofi/rp-filter-year.jpg) |
| [US06 – Clear rating filter](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/issues/7) | 1 | 3 | [ภาพ US06](docs/lofi/rp-clear-filter.jpg) |

งานทั้ง 6 ข้อประเมินรวม 13 points ห้าอันดับแรกคือ US01 → US02 → US06 → US03 → US04 รวม 10 points

**Confirmed Velocity:** 0 points

นับเฉพาะ Story ที่ Customer Proxy ตรวจรับเป็น Accepted และผ่านทั้ง Happy Path และ Sad Path ใน CI แล้วเท่านั้น

## แผนและความเสี่ยง

- **nanthakornamphanan (ไบร์ท)** ดูแลบอร์ดและความเสี่ยง และรับทำ Feature ที่ 3 (US04)
- **Nuthong (นอร์ท)** ทำภาพ Lo-Fi เปิด PR #9 สำหรับ US04 และยืนยัน Story กับลำดับงานในบทบาท Customer Proxy

- [PM Backlog](https://github.com/users/Nuthong/projects/2/views/2) และ [Project Board](https://github.com/users/Nuthong/projects/2/views/1) เปิดสำหรับผู้ที่เจ้าของ Project ให้สิทธิ์
- [แผนงานและ Risk Register](docs/PM-A1.md)
- ปิดความเสี่ยงเรื่องยืนยัน Story ล่าช้าแล้ว หลัง Nuthong ยืนยันทั้ง 6 ข้อและลำดับเมื่อวันที่ 18 ธันวาคม 2026
- ความเสี่ยงที่ยังติดตาม ได้แก่ การตรวจรับผลงานล่าช้า การนัดรีวิวข้ามคู่ ภาพร่างคลาดจากเกณฑ์รับงาน ผล CI หลังแก้ไข และสิทธิ์เข้าดูบอร์ด คะแนนและวิธีรับมืออยู่ใน [Risk Register](docs/PM-A1.md#risk-register)

## สรุปงานและหลักฐานการทดสอบ

จัดทำ 6 User Stories และภาพร่าง 6 ชุด ใช้ Cucumber ทดสอบพฤติกรรมของคลาสโดเมน ตรวจทั้งกรณีพบและไม่พบข้อมูล การทดสอบระดับนี้ยังไม่ครอบคลุมการกดปุ่มบนหน้าเว็บ

| งาน | หลักฐาน | พฤติกรรมที่ตรวจ |
|---|---|---|
| US01 | [Movie Filter](src/test/resources/features/movie_filter.feature) | กรองตามเรตและกรณีไม่มีหนังตรงเรต |
| US02 | [Movie Sort](src/test/resources/features/movie_sort.feature) | เรียงใหม่สุดก่อนและเรียงจากรายการว่าง |
| US04 | [Movie Details](src/test/resources/features/movie_details.feature) | ค้น Alien แล้วตรวจชื่อ เรต ปีฉาย และค้น Avatar แล้วไม่พบ |

[PR #1](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/pull/1) เพิ่ม findByRating ที่คงลำดับเดิมของแค็ตตาล็อก • [ใบวิจารณ์ A1](docs/A1.md) • [PR #8 ภาพร่าง](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/pull/8)
รวม US04 ผ่าน [PR #9](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/pull/9) และยังต้องตรวจปุ่ม Back to movies ใน [Issue #5](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/issues/5)

## วิธีตรวจในเครื่อง

ใช้ JDK 25 เปิด Terminal จากโฟลเดอร์ที่มี pom.xml

- Windows PowerShell
    - `.\mvnw.cmd -B verify`
- macOS / Linux
    - `./mvnw -B verify`

ตรวจจำนวนเทสต์ที่รันจริง Failures และ Errors ต้องเป็น 0 ตรวจ coverage และ Checkstyle ใน log ด้วย เทียบ commit ที่รันกับ [GitHub Actions](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/actions)

## การใช้ AI

ใช้ ChatGPT ช่วยร่างงาน A1 และแผนการจัดการ ใช้ Codex ช่วยตรวจรูปแบบโค้ด US04 และจัดทำเอกสาร ดู [AI_LOG](docs/AI_LOG.md) และ [การเปลี่ยนแปลงใน PR #9](https://github.com/Nuthong/Assignment_1-6810301003-6810301037/pull/9/files)

## เอกสารอ้างอิง

1. Cucumber. [Gherkin Reference](https://cucumber.io/docs/gherkin/reference/) — โครงสร้าง Feature, Scenario และ Given / When / Then ที่ใช้กำหนดพฤติกรรม
2. GitHub Docs. [About continuous integration](https://docs.github.com/en/actions/get-started/continuous-integration) — แนวคิดการตรวจการเปลี่ยนแปลงด้วยการ build และ test อัตโนมัติ
