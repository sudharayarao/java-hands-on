// Lab 08 · Exercise 1 of 5 · Warm-up · Write your own methods
//
// TASK: circleArea(r) returns pi * r * r.  rectangleArea(w, h) returns w * h.
// HINT: Math.PI is pi. A method's return type (double) says what it hands back.
//
// Check it:  python check.py 8.1      (from the java-hands-on folder)
public class Ex1_AreaMethods {

    static double circleArea(double r) {
        return Math.PI * r * r;
    }

    static double rectangleArea(double w, double h) {
        return w * h;
    }
}
