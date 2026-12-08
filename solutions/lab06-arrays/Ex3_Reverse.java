// Lab 06 · Exercise 3 of 5 · Medium · Reverse into a new array
//
// TASK: reversed(nums) returns a NEW array with the numbers in reverse order. Don't change nums.
// HINT: int[] out = new int[nums.length];  out[i] = nums[nums.length - 1 - i];
//
// Check it:  python check.py 6.3      (from the java-hands-on folder)
public class Ex3_Reverse {

    static int[] reversed(int[] nums) {
        int[] out = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            out[i] = nums[nums.length - 1 - i];
        }
        return out;
    }
}
