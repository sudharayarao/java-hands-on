// Lab 08 · Exercise 2 of 5 · Easy · Same name, different parameters
//
// TASK: Fill in the three add methods. Java picks one by the arguments you pass (that's overloading):
// TASK:   add(2, 3) -> 5     add(1, 2, 3) -> 6     add("Ja", "va") -> "Java"
//
// Check it:  python check.py 8.2      (from the java-hands-on folder)
public class Ex2_Overloading {

    static int add(int a, int b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }

    static String add(String a, String b) {
        return a + b;
    }
}
