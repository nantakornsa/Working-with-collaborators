package fizzbuzz;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/** Owner: สมาชิก A  (วงจร TDD: Red -> Green -> Refactor) */
class FizzRuleTest {

    private final FizzRule rule = new FizzRule();

    @Test
    void returnsFizzForMultipleOfThree() {
        assertEquals("Fizz", rule.apply(3));
    }

    @Test
    void returnsNumberAsStringWhenNotMultipleOfThree() {
        assertEquals("1", rule.apply(1));
    }

    @ParameterizedTest
    @CsvSource({"1,1", "2,2", "4,4", "7,7", "10,10", "98,98", "100,100"})
    void returnsNumberForNonMultiplesOfThree(int input, String expected) {
        assertEquals(expected, rule.apply(input));
    }

    @ParameterizedTest
    @ValueSource(ints = {3, 6, 9, 12, 15, 30, 99})
    void returnsFizzForOtherMultiplesOfThree(int input) {
        assertEquals("Fizz", rule.apply(input));
    }

    @Test
    void handlesLowerBoundary() {
        assertEquals("1", rule.apply(1));
    }

    @Test
    void handlesUpperBoundary() {
        assertEquals("100", rule.apply(100));
    }
}
