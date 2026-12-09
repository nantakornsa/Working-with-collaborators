# Fizz Buzz (TDD)

**CP353004 Software Engineering ปีการศึกษา 2/2569 – Lab#3: Configuration Management using Git**
ทีม: `<ชื่อทีม>`

## เกี่ยวกับโครงการ

โปรแกรมภาษา Java แสดงตัวเลขจำนวนเต็ม 1-100 โดยมีเงื่อนไขดังนี้

| เงื่อนไข | ผลลัพธ์ |
|---|---|
| ผลคูณของ 3 | `Fizz` |
| ผลคูณของ 5 | `Buzz` |
| ผลคูณของทั้ง 3 และ 5 | `FizzBuzz` |
| อื่น ๆ | ตัวเลขนั้น |

พัฒนาตามกระบวนการ Test-Driven Development (Red → Green → Refactor) โดยใช้ JUnit 5 ทำ Unit test และแบ่งงานกันบน Git ตามแนวทาง branch ส่วนบุคคล + Pull Request

## สมาชิกในทีม

| ชื่อ-นามสกุล | รหัสนักศึกษา | GitHub | Branch | ส่วนที่รับผิดชอบ |
|---|---|---|---|---|
| `นันทกร แสวงจิตร` | `673380085-0` | `nantakornsa` | `nantakorn_085-0` | Fizz (ผลคูณของ 3) |
| `พิชญพงษ์ ทองแม้น` | `673380595-7` | `pitchayapongt` | `pitchayapong_595-7` | Buzz (ผลคูณของ 5) |
| `กัญญาภัค ทองวิเศษ` | `673380391-3` | `kanyaphak-th06` | `kanyaphak_391-3` | FizzBuzz + Main |

## โครงสร้าง Repository

```
.
├── README.md
├── AboutMyTeam/
│   └── TeamWorkflow.md      # สมาชิกและกระบวนการทำงานของทีม
└── Project/
    ├── pom.xml
    └── src/
        ├── main/java/fizzbuzz/    # FizzRule, BuzzRule, FizzBuzz, Main
        └── test/java/fizzbuzz/    # JUnit tests
```

รายละเอียดกระบวนการทำงานของทีม: [AboutMyTeam/TeamWorkflow.md](AboutMyTeam/TeamWorkflow.md)

## วิธีรัน

ต้องมี JDK 17 ขึ้นไป และ Maven

```bash
cd Project

# รัน Unit test ทั้งหมด
mvn test

# รันโปรแกรม (แสดงผล 1-100)
mvn compile exec:java -Dexec.mainClass=fizzbuzz.Main
```

หรือเปิดโฟลเดอร์ `Project/` ใน IDE แล้วรัน `Main.java`

## การทำงานร่วมกัน (สรุป)

- แต่ละคนทำงานบน branch ของตนเอง ตั้งชื่อเป็น `ชื่อจริง_รหัส4ตัวท้าย`
- ไม่ commit ตรงเข้า `main` ทุกอย่างผ่าน Pull Request และมีสมาชิกอื่นรีวิวอย่างน้อย 1 คน
- Merge ทีละคน และแก้ Conflict ร่วมกันทั้งทีม
- รูปแบบ commit message: `test:`, `feat:`, `refactor:`, `docs:`

## ทีมผู้พัฒนา

พัฒนาโดยนักศึกษาสาขาวิชาวิทยาการคอมพิวเตอร์ วิทยาลัยการคอมพิวเตอร์ มหาวิทยาลัยขอนแก่น
