// Lab 08 · Exercise 4 of 5 · Challenge · Recursion: power
//
// TASK: power(base, exp) returns base to the power exp, using RECURSION (the method calls itself). exp >= 0.
// TASK: power(2, 10) -> 1024, power(5, 0) -> 1.
// HINT: Base case: exp == 0 returns 1. Otherwise: base * power(base, exp - 1).
//
// Check it:  python check.py 8.4      (from the java-hands-on folder)
public class Ex4_RecursivePower {

    static long power(int base, int exp) {
        if (exp == 0) return 1;
        return base * power(base, exp - 1);
    }
}
