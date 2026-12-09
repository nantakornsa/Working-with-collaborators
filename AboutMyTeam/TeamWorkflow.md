# Team Workflow

**วิชา:** CP353004 Software Engineering ปีการศึกษา 2/2569
**กิจกรรม:** Lab#3.3 Working with collaborators (Fizz Buzz ด้วย TDD)
**ชื่อทีม:** `<ชื่อทีม>`
**Team repository:** `<ลิงก์ GitHub>`

---

## 1. สมาชิกในทีม

| ลำดับ | ชื่อ-นามสกุล | รหัสนักศึกษา | GitHub Username | Branch | บทบาท Git | ส่วนโค้ดที่รับผิดชอบ |
|---|---|---|---|---|---|---|
| 1 | `<ชื่อ A>` | `<รหัส>` | `<username>` | `Name_1234` | Repo Owner | Fizz (ผลคูณของ 3) |
| 2 | `<ชื่อ B>` | `<รหัส>` | `<username>` | `Name_5678` | Documentation Lead | Buzz (ผลคูณของ 5) |
| 3 | `<ชื่อ C>` | `<รหัส>` | `<username>` | `Name_9012` | Integrator | FizzBuzz + Main (พิมพ์ 1-100) |

### หน้าที่ของแต่ละบทบาท

- **Repo Owner:** สร้าง repository, เพิ่ม Collaborators, สร้างโฟลเดอร์หลัก, ตรวจ Pull Request
- **Documentation Lead:** ดูแล `README.md` และ `TeamWorkflow.md`, รวบรวม Screenshot และหลักฐานส่งงาน
- **Integrator:** รวมงานเข้า `main`, ประสานการแก้ Conflict, ยืนยันว่า JUnit ผ่านทั้งหมดก่อนส่ง

---

## 2. โครงสร้าง Repository

```
<repo-name>/
├── README.md
├── AboutMyTeam/
│   └── TeamWorkflow.md
└── Project/
    ├── FizzRule.java          (สมาชิก A)
    ├── FizzRuleTest.java
    ├── BuzzRule.java          (สมาชิก B)
    ├── BuzzRuleTest.java
    ├── FizzBuzz.java          (สมาชิก C)
    └── FizzBuzzTest.java
```

ข้อตกลงเรื่องโค้ด:
- ทุกไฟล์อยู่ใน package เดียวกัน: `<ชื่อ package>`
- Signature ของเมธอด: `<เช่น String apply(int n)>`
- ภาษา: Java, Unit test: JUnit `<เวอร์ชัน>`

---

## 3. กระบวนการทำงานร่วมกัน

### 3.1 Branch Strategy

| Branch | ใช้ทำอะไร | ใครแก้ได้ |
|---|---|---|
| `main` | โค้ดที่ผ่านการทดสอบและรีวิวแล้วเท่านั้น | ผ่าน Pull Request เท่านั้น |
| `Name_1234` / `Name_5678` / `Name_9012` | งานของสมาชิกแต่ละคน | เจ้าของ branch เท่านั้น |

### 3.2 ขั้นตอนของสมาชิกแต่ละคน

1. `git clone <repo-url>` แล้วตั้งค่า `user.name` และ `user.email`
2. `git checkout -b Name_1234` แล้ว `git push -u origin Name_1234`
3. ทำงานตาม TDD (Red → Green → Refactor) พร้อม commit ทุกรอบ
4. `git pull origin main` เพื่อรับงานล่าสุด แล้วรันทดสอบอีกครั้ง
5. เปิด Pull Request จาก branch ตัวเองไปยัง `main`
6. รอสมาชิกอย่างน้อย 1 คนรีวิวและอนุมัติ
7. Merge แล้วลบ/เก็บ branch ตามที่ทีมตกลง

### 3.3 กฎของทีม

1. ห้าม commit ตรงเข้า `main`
2. ทำงานบน branch ของตัวเองเท่านั้น
3. `git pull origin main` ก่อน Merge ทุกครั้ง
4. Merge ทีละคน ตามลำดับ A → B → C
5. เกิด Conflict ให้แก้ร่วมกันทั้งทีม
6. Commit เล็กและถี่ ข้อความชัดเจน

### 3.4 รูปแบบ Commit Message

| Prefix | ความหมาย | ตัวอย่าง |
|---|---|---|
| `test:` | เพิ่ม/แก้ test (Red) | `test: add failing test for multiples of 3` |
| `feat:` | เพิ่มโค้ดให้ test ผ่าน (Green) | `feat: return Fizz for multiples of 3` |
| `refactor:` | ปรับปรุงโค้ดโดยไม่เปลี่ยนพฤติกรรม | `refactor: extract divisibility check` |
| `docs:` | เอกสาร | `docs: add About_Author.md` |

### 3.5 วิธีแก้ Conflict

1. ผู้ที่เจอ Conflict แจ้งในกลุ่มทันที
2. ประชุมสั้น ๆ ดูไฟล์ที่ขัดแย้งร่วมกัน
3. ตกลงว่าจะเก็บเวอร์ชันไหน หรือรวมกัน
4. แก้ไฟล์ ลบเครื่องหมาย `<<<<<<<`, `=======`, `>>>>>>>`
5. รัน JUnit ทั้งหมดให้ผ่านก่อน commit
6. Commit ข้อความ: `merge: resolve conflict in <ชื่อไฟล์>`

---

## 4. แผนงานและไทม์ไลน์

| ช่วง | กิจกรรม | ผู้รับผิดชอบ | สถานะ |
|---|---|---|---|
| 0 | ประชุมตกลง interface, ชื่อไฟล์, ชื่อ branch | ทุกคน | ☐ |
| 1 | สร้าง repo + เพิ่ม Collaborators | A | ☐ |
| 1 | เขียน README.md | B | ☐ |
| 1 | สร้าง `AboutMyTeam/`, `Project/` และ `TeamWorkflow.md` | A, B | ☐ |
| 2 | สร้าง branch ส่วนตัวและ clone/pull | ทุกคน | ☐ |
| 3 | TDD: Fizz | A | ☐ |
| 3 | TDD: Buzz | B | ☐ |
| 3 | TDD: FizzBuzz + Main | C | ☐ |
| 4 | Pull Request + Merge เข้า `main` | A → B → C | ☐ |
| 4 | รัน JUnit ทั้งหมดบน `main` | C | ☐ |
| 5 | สร้าง `About_Author.md` บน branch ตัวเอง | ทุกคน | ☐ |
| 6 | Commit และ Push ขึ้น Team repository | ทุกคน | ☐ |
| 7 | ตรวจรับร่วมกันและเก็บหลักฐาน | ทุกคน | ☐ |

---

## 5. การสื่อสารของทีม

- ช่องทางหลัก: `<LINE / Discord / อื่น ๆ>`
- ประชุมสั้น (stand-up) ก่อนและหลังช่วง Merge
- แจ้งในกลุ่มทุกครั้งที่เปิด Pull Request

---

## 6. Definition of Done

- [ ] ทุกส่วนมี Unit test และผ่านทั้งหมด
- [ ] โปรแกรมแสดงผล 1-100 ถูกต้องตามเงื่อนไข Fizz / Buzz / FizzBuzz
- [ ] ทุกคนมี branch ของตนเองและมี `About_Author.md`
- [ ] โค้ดทั้งหมดรวมอยู่ในโฟลเดอร์ `Project/` บน `main`
- [ ] History แสดงขั้นตอน TDD และการ Merge ชัดเจน
- [ ] เก็บ Screenshot และลิงก์ส่งอาจารย์/ผู้ช่วยสอนแล้ว

---

## 7. ภาพประกอบ (ถ้ามี)

`<แทรกภาพ workflow หรือ branch diagram ของทีม>`

```
![Team Workflow](images/workflow.png)
```
