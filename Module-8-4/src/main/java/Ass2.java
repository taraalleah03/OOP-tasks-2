import java.util.Arrays;
import java.util.List;

import java.util.function.Predicate;
import java.util.function.Function;

public class Ass2 {
    public static void main(String[] args){

        List<Integer>numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        int oddSum1 = numbers.stream()
                .filter(n -> n % 2 != 0)
                .mapToInt(n -> n * 2) //double the odd numbers
                .sum();

        Predicate<Integer> isOdd = n -> n % 2 != 0;
        Function<Integer, Integer> doubleValue = n -> n * 2;

        int oddSum2 = numbers.stream()
                .filter(isOdd)
                .map(doubleValue)
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println("Odd Sum : " + oddSum1);
        System.out.println("Odd Sum (using predicates and functions): " + oddSum2);
    }

}
