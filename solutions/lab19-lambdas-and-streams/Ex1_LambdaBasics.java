// Lab 19 · Exercise 1 of 5 · Warm-up · Your first lambdas
//
// TASK: Return lambdas:
// TASK:   doubler()  -> x -> x * 2                     (a Function from Integer to Integer)
// TASK:   isLong()   -> true when a String has more than 5 characters   (a Predicate)
// TASK:   adder()    -> adds two Integers               (a BinaryOperator)
// HINT: A lambda is a tiny method with no name: (parameters) -> result
//
// Check it:  python check.py 19.1      (from the java-hands-on folder)
import java.util.function.*;

public class Ex1_LambdaBasics {

    static Function<Integer, Integer> doubler() {
        return x -> x * 2;
    }

    static Predicate<String> isLong() {
        return s -> s.length() > 5;
    }

    static BinaryOperator<Integer> adder() {
        return (a, b) -> a + b;
    }
}
