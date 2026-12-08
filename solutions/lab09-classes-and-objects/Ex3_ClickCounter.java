// Lab 09 · Exercise 3 of 5 · Medium · Each object has its own state
//
// TASK: Finish ClickCounter: click() adds 1, reset() goes back to 0, get() returns the count.
// TASK: Two counters must count separately.
//
// Check it:  python check.py 9.3      (from the java-hands-on folder)
public class Ex3_ClickCounter {

    static class ClickCounter {
        private int count;

        void click() {
            count++;
        }

        void reset() {
            count = 0;
        }

        int get() {
            return count;
        }
    }
}
