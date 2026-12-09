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
}
