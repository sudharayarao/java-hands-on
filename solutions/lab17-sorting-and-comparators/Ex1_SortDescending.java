// Lab 17 · Exercise 1 of 5 · Warm-up · Sort biggest first
//
// TASK: sortedDesc(nums) returns a NEW list sorted from biggest to smallest. Don't change nums.
// HINT: List<Integer> out = new ArrayList<>(nums);  out.sort(Comparator.reverseOrder());
//
// Check it:  python check.py 17.1      (from the java-hands-on folder)
import java.util.*;

public class Ex1_SortDescending {

    static List<Integer> sortedDesc(List<Integer> nums) {
        List<Integer> out = new ArrayList<>(nums);
        out.sort(Comparator.reverseOrder());
        return out;
    }
}
