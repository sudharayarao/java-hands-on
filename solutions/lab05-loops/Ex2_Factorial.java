// Lab 05 · Exercise 2 of 5 · Easy · Factorial
//
// TASK: factorial(5) returns 120 (5*4*3*2*1). factorial(0) is 1. factorial(20) must work too.
// HINT: Use a long: 20! is too big for an int.
//
// Check it:  python check.py 5.2      (from the java-hands-on folder)
public class Ex2_Factorial {

    static long factorial(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
