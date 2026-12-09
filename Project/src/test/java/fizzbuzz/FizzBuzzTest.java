package fizzbuzz;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Owner: สมาชิก C  (วงจร TDD: Red -> Green -> Refactor) */
class FizzBuzzTest {

    private final FizzBuzz game = new FizzBuzz();

    @Test
    void returnsFizzBuzzForMultipleOfThreeAndFive() {
        assertEquals("FizzBuzz", game.convert(15));
    }

    // TODO (Red) เพิ่มทีละ test แล้วทำให้ผ่านก่อนเพิ่มข้อถัดไป:
    //  - convert(3) = "Fizz", convert(5) = "Buzz", convert(1) = "1"
    //  - convert(30), convert(45), convert(90) = "FizzBuzz"
    //  - generate(100) มี 100 รายการ และรายการที่ 15 = "FizzBuzz"
    //  - generate(100) รายการสุดท้าย = "Buzz"
}
