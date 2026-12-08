// Lab 18 · Exercise 1 of 5 · Warm-up · A box for any type
//
// TASK: Box<T> holds one value of ANY type T. Finish get() and isEmpty() (true when the value is null).
// TASK: new Box<>("tea").get() -> "tea";   new Box<Integer>(null).isEmpty() -> true
//
// Check it:  python check.py 18.1      (from the java-hands-on folder)
public class Ex1_GenericBox {

    static class Box<T> {
        private final T value;

        Box(T value) {
            this.value = value;
        }

        T get() {
            // TODO: write your code here
            return null;
        }

        boolean isEmpty() {
            // TODO: write your code here
            return false;
        }
    }
}
