package fizzbuzz;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FizzBuzzTest {

    private final FizzBuzz game = new FizzBuzz();

    @Test
    void returnsFizzBuzzForMultipleOfThreeAndFive() {
        assertEquals("FizzBuzz", game.convert(15));
    }

    @Test
    void returnsFizzForMultipleOfThree() {
        assertEquals("Fizz", game.convert(3));
    }

    @Test
    void returnsBuzzForMultipleOfFive() {
        assertEquals("Buzz", game.convert(5));
    }

    @Test
    void returnsNumberAsStringForOtherNumbers() {
        assertEquals("1", game.convert(1));
    }

    @Test
    void generates100Results() {
        assertEquals(100, game.generate(100).size());
        assertEquals("Fizz", game.generate(100).get(2));
        assertEquals("Buzz", game.generate(100).get(4));
        assertEquals("FizzBuzz", game.generate(100).get(14));
    }
}
