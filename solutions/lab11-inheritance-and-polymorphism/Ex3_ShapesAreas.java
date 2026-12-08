// Lab 11 · Exercise 3 of 5 · Medium · Polymorphism: one loop, many shapes
//
// TASK: Circle and Rect override area(). totalArea(shapes) adds up the area of every shape in the array,
// TASK: whatever kind it is. Java calls the right area() for each object at runtime.
//
// Check it:  python check.py 11.3      (from the java-hands-on folder)
public class Ex3_ShapesAreas {

    static class Shape {
        double area() {
            return 0;
        }
    }

    static class Circle extends Shape {
        double r;
        Circle(double r) { this.r = r; }
        @Override
        double area() {
            return Math.PI * r * r;
        }
    }

    static class Rect extends Shape {
        double w, h;
        Rect(double w, double h) { this.w = w; this.h = h; }
        @Override
        double area() {
            return w * h;
        }
    }

    static double totalArea(Shape[] shapes) {
        double total = 0;
        for (Shape s : shapes) total += s.area();
        return total;
    }
}
