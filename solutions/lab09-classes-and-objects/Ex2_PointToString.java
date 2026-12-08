// Lab 09 · Exercise 2 of 5 · Easy · A nice toString()
//
// TASK: Add a toString() method to Point so printing it shows "(x, y)", e.g. "(3, -4)".
// TASK: Without it, Java prints something like Ex2_PointToString$Point@1b6d3586.
// HINT: @Override public String toString() { return ...; }
//
// Check it:  python check.py 9.2      (from the java-hands-on folder)
public class Ex2_PointToString {

    static class Point {
        int x, y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }
}
