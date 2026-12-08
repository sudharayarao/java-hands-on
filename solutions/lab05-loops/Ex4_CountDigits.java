// Lab 05 · Exercise 4 of 5 · Challenge · Count digits with while
//
// TASK: countDigits(12345) returns 5. countDigits(0) returns 1. countDigits(-907) returns 3.
// HINT: Make n positive first (Math.abs). Use a while loop that divides by 10. Think about 0 on its own.
//
// Check it:  python check.py 5.4      (from the java-hands-on folder)
public class Ex4_CountDigits {

    static int countDigits(long n) {
        n = Math.abs(n);
        int count = 1;
        while (n >= 10) {
            n /= 10;
            count++;
        }
        return count;
    }
}
