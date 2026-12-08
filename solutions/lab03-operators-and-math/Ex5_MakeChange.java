// Lab 03 · Exercise 5 of 5 · Boss: make change
//
// TASK: change(cents) returns the fewest coins as {quarters, dimes, nickels, pennies}.
// TASK: change(87) returns {3, 1, 0, 2}: 3x25 + 1x10 + 0x5 + 2x1 = 87.
// HINT: Use / to count coins of one size, then % to keep what's left over.
//
// Check it:  python check.py 3.5      (from the java-hands-on folder)
public class Ex5_MakeChange {

    static int[] change(int cents) {
        int q = cents / 25;
        cents %= 25;
        int d = cents / 10;
        cents %= 10;
        int n = cents / 5;
        int p = cents % 5;
        return new int[]{q, d, n, p};
    }
}
