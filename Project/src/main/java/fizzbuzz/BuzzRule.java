package fizzbuzz;

public class BuzzRule {

    public String apply(int n) {
        if (n % 5 == 0) {
            return "Buzz";
        }
        return String.valueOf(n);
    }
}
