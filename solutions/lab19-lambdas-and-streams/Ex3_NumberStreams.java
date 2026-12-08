// Lab 19 · Exercise 3 of 5 · Medium · Number streams: sum and average
//
// TASK: sumOfSquaresOfOdds([1,2,3,4,5]) -> 1 + 9 + 25 = 35.
// TASK: average(nums) returns the average, or 0.0 for an empty list.
// HINT: nums.stream().mapToInt(Integer::intValue) gives an IntStream with sum() and average() (an OptionalDouble).
//
// Check it:  python check.py 19.3      (from the java-hands-on folder)
import java.util.*;

public class Ex3_NumberStreams {

    static int sumOfSquaresOfOdds(List<Integer> nums) {
        return nums.stream().filter(n -> n % 2 != 0).mapToInt(n -> n * n).sum();
    }

    static double average(List<Integer> nums) {
        return nums.stream().mapToInt(Integer::intValue).average().orElse(0.0);
    }
}
