package fizzbuzz;

public class FizzRule {

    private static final int DIVISOR = 3;
    private static final String WORD = "Fizz";

    public String apply(int n) {
        if (n % DIVISOR == 0) {
            return WORD;
        }
        return String.valueOf(n);
    }
}
