import java.util.Arrays;

public class Ass1 {
    public static void main(String[] args) {

        int[] nums = {3,12,54,65,86,99};

        double mean = Arrays.stream(nums)
                .average()
                .orElse(0.0);

        System.out.println("Numbers: " + Arrays.toString(nums));
        System.out.println("Mean: " + mean);
    }
}
