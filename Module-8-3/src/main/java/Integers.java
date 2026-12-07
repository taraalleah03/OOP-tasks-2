import java.util.ArrayList;
import java.util.List;

public class Integers {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);

        int[] sum = {0};

        System.out.println("All numbers:" + numbers);

        numbers.removeIf(n -> n % 2 == 0);
        System.out.println("Numbers after removing evens:" + numbers);

        numbers.replaceAll(n -> n * 2);
        System.out.println("Numbers after doubling:" + numbers);

        numbers.forEach(n->sum[0]+=n);
        System.out.println("Sum of numbers:" + sum[0]);
    }

}

