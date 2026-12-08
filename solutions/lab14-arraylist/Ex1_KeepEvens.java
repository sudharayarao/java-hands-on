// Lab 14 · Exercise 1 of 5 · Warm-up · Build a new list
//
// TASK: evens(nums) returns a NEW list with only the even numbers, in the same order.
// HINT: List<Integer> out = new ArrayList<>();  out.add(n);
//
// Check it:  python check.py 14.1      (from the java-hands-on folder)
import java.util.*;

public class Ex1_KeepEvens {

    static List<Integer> evens(List<Integer> nums) {
        List<Integer> out = new ArrayList<>();
        for (int n : nums) {
            if (n % 2 == 0) out.add(n);
        }
        return out;
    }
}
