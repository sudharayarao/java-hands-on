// Lab 06 · Exercise 2 of 5 · Easy · Where is the biggest?
//
// TASK: indexOfMax(nums) returns the INDEX of the largest number (the first one if there's a tie).
// TASK: An empty array returns -1.
// HINT: Use a classic for (int i = 0; i < nums.length; i++) loop so you know the index.
//
// Check it:  python check.py 6.2      (from the java-hands-on folder)
public class Ex2_IndexOfMax {

    static int indexOfMax(int[] nums) {
        if (nums.length == 0) return -1;
        int best = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[best]) best = i;
        }
        return best;
    }
}
