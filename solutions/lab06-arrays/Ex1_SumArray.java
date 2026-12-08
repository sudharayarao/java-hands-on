// Lab 06 · Exercise 1 of 5 · Warm-up · Add up an array
//
// TASK: sum(nums) returns the total of all numbers. An empty array gives 0.
// HINT: for (int n : nums) { total += n; }
//
// Check it:  python check.py 6.1      (from the java-hands-on folder)
public class Ex1_SumArray {

    static int sum(int[] nums) {
        int total = 0;
        for (int n : nums) total += n;
        return total;
    }
}
