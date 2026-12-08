// Lab 04 · Exercise 2 of 5 · Easy · Biggest of three
//
// TASK: max3(a, b, c) returns the biggest number. Don't use Math.max: use if statements.
// HINT: Start with int best = a; then if (b > best) best = b; ...
//
// Check it:  python check.py 4.2      (from the java-hands-on folder)
public class Ex2_MaxOfThree {

    static int max3(int a, int b, int c) {
        int best = a;
        if (b > best) best = b;
        if (c > best) best = c;
        return best;
    }
}
