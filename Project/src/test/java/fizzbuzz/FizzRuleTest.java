package fizzbuzz;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Owner: สมาชิก A  (วงจร TDD: Red -> Green -> Refactor) */
class FizzRuleTest {

    private final FizzRule rule = new FizzRule();

    @Test
    void returnsFizzForMultipleOfThree() {
        assertEquals("Fizz", rule.apply(3));
    }

    // TODO (Red) เพิ่มทีละ test แล้วทำให้ผ่านก่อนเพิ่มข้อถัดไป:
    //  - ตัวเลขที่ไม่ใช่ผลคูณของ 3 คืนตัวเลขนั้นเป็น String (เช่น 1, 2, 4)
    //  - ผลคูณของ 3 ตัวอื่น (เช่น 6, 9, 99)
    //  - ขอบเขต 1 และ 100
}
