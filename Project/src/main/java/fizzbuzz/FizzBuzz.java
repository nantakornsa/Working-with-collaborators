package fizzbuzz;

import java.util.ArrayList;
import java.util.List;

public class FizzBuzz {

    private final FizzRule fizzRule = new FizzRule();
    private final BuzzRule buzzRule = new BuzzRule();

    public String convert(int n) {

        if (n % 3 == 0 && n % 5 == 0) {
            return "FizzBuzz";
        }

        if (fizzRule.apply(n).equals("Fizz")) {
            return "Fizz";
        }

        if (buzzRule.apply(n).equals("Buzz")) {
            return "Buzz";
        }

        return String.valueOf(n);
    }

    public List<String> generate(int max) {
        List<String> result = new ArrayList<>();

        for (int i = 1; i <= max; i++) {
            result.add(convert(i));
        }

        return result;
    }
}