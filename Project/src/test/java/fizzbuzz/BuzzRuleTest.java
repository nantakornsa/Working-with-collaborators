package fizzbuzz;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BuzzRuleTest {
    private final BuzzRule rule = new BuzzRule();

    @Test
    void returnsBuzzForMultiplesOfFive() {
        assertEquals("Buzz", rule.apply(5));
        assertEquals("Buzz", rule.apply(10));
        assertEquals("Buzz", rule.apply(25));
        assertEquals("Buzz", rule.apply(100));
    }

    @Test
    void returnsNumberAsStringForNonMultiplesOfFive() {
        assertEquals("1", rule.apply(1));
        assertEquals("2", rule.apply(2));
        assertEquals("4", rule.apply(4));
    }
}
