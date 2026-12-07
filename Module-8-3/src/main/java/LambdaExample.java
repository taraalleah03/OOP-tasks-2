import java.util.Arrays;
import java.util.List;

public class LambdaExample {
    public static void main(String[] args) {
        // Example 1: Lambda with one parameter
        GreetingService greetingService = message -> System.out.println("Hello, " + message);
        greetingService.greet("John"); // Output: Hello, John

        // Example 2: Lambda with multiple parameters
        Calculator calculator = (a, b) -> a + b;
        int result = calculator.add(5, 3); // Result: 8

        // Example 3: Method reference
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        names.forEach(System.out::println); // Output: Alice, Bob, Charlie
    }
}

@FunctionalInterface
interface GreetingService {
    void greet(String message);
}

@FunctionalInterface
interface Calculator {
    int add(int a, int b);
}