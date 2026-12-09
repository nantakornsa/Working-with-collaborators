package fizzbuzz;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Owner: สมาชิก B  (วงจร TDD: Red -> Green -> Refactor) */
class BuzzRuleTest {

    private final BuzzRule rule = new BuzzRule();

    @Test
    void returnsBuzzForMultipleOfFive() {
        assertEquals("Buzz", rule.apply(5));
    }

    // TODO (Red) เพิ่มทีละ test แล้วทำให้ผ่านก่อนเพิ่มข้อถัดไป:
    //  - ตัวเลขที่ไม่ใช่ผลคูณของ 5 คืนตัวเลขนั้นเป็น String (เช่น 1, 2, 4)
    //  - ผลคูณของ 5 ตัวอื่น (เช่น 10, 25, 100)
    //  - ขอบเขต 1 และ 100
}
