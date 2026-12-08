// Lab 03 · Exercise 4 of 5 · Challenge · Add up the digits
//
// TASK: digitSum(1234) returns 10 (1+2+3+4). digitSum(0) returns 0. n is never negative.
// HINT: n % 10 is the last digit; n / 10 drops the last digit. Repeat while n > 0.
//
// Check it:  python check.py 3.4      (from the java-hands-on folder)
public class Ex4_DigitSum {

    static int digitSum(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }
}
