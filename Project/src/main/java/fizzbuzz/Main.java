package fizzbuzz;

public class Main {

    public static void main(String[] args) {
        FizzBuzz game = new FizzBuzz();
        for (String line : game.generate(100)) {
            System.out.println(line);
        }
    }
}
