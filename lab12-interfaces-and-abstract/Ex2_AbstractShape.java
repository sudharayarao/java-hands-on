// Lab 12 · Exercise 2 of 5 · Easy · Abstract class: a half-built class
//
// TASK: Shape is abstract: it already has describe(), but each subclass must fill in name() and area().
// TASK: new Square(3).describe() -> "Square with area 9.0"; new Circle(1).describe() -> "Circle with area 3.1".
// HINT: You can't write new Shape(), only new Square(...) or new Circle(...).
//
// Check it:  python check.py 12.2      (from the java-hands-on folder)
public class Ex2_AbstractShape {

    static abstract class Shape {
        abstract String name();
        abstract double area();

        String describe() {
            return name() + " with area " + String.format("%.1f", area());
        }
    }

    static class Square extends Shape {
        double side;
        Square(double side) { this.side = side; }
        // TODO: write your code here
        String name() { return ""; } double area() { return 0; }
    }

    static class Circle extends Shape {
        double r;
        Circle(double r) { this.r = r; }
        // TODO: write your code here
        String name() { return ""; } double area() { return 0; }
    }
}
