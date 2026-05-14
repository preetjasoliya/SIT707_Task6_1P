package sit707_week6;

public class LoopCoverageUtils {

    public static int sumNumbersUpTo(int limit) {
        int total = 0;

        for (int number = 1; number <= limit; number++) {
            total += number;
        }

        return total;
    }

    public static int countEvenNumbersUpTo(int limit) {
        int count = 0;

        for (int number = 1; number <= limit; number++) {
            if (number % 2 == 0) {
                count++;
            }
        }

        return count;
    }

    public static int countPositiveNumbers(int[] values) {
        int count = 0;

        for (int value : values) {
            if (value > 0) {
                count++;
            }
        }

        return count;
    }
}