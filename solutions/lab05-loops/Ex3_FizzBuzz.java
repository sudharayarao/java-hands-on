// Lab 05 · Exercise 3 of 5 · Medium · FizzBuzz
//
// TASK: fizzBuzz(n) returns the numbers 1..n separated by single spaces, but:
// TASK:   multiples of 3 become "Fizz", of 5 become "Buzz", of both become "FizzBuzz".
// TASK: fizzBuzz(5) is "1 2 Fizz 4 Buzz" (no space at the end).
// HINT: Check "divisible by 15" FIRST. Build the text with a StringBuilder and .strip() at the end.
//
// Check it:  python check.py 5.3      (from the java-hands-on folder)
public class Ex3_FizzBuzz {

    static String fizzBuzz(int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            if (i % 15 == 0) sb.append("FizzBuzz");
            else if (i % 3 == 0) sb.append("Fizz");
            else if (i % 5 == 0) sb.append("Buzz");
            else sb.append(i);
            sb.append(' ');
        }
        return sb.toString().strip();
    }
}
