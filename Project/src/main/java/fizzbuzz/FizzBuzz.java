package fizzbuzz;

public class FizzBuzz {

    public String convert(int n) {
        if (n % 15 == 0) {
            return "FizzBuzz";
        }

        if (n % 3 == 0) {
            return "Fizz";
        }

        throw new UnsupportedOperationException("TODO: implement FizzBuzz.convert");
    }
}
