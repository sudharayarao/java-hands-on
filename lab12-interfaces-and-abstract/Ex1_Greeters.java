// Lab 12 · Exercise 1 of 5 · Warm-up · Implement an interface
//
// TASK: Greeter is an interface: a promise that a class has greet(name).
// TASK: English greets "Hello, Ana!" and Spanish greets "Hola, Ana!".
//
// Check it:  python check.py 12.1      (from the java-hands-on folder)
public class Ex1_Greeters {

    interface Greeter {
        String greet(String name);
    }

    static class English implements Greeter {
        public String greet(String name) {
            // TODO: write your code here
            return "";
        }
    }

    static class Spanish implements Greeter {
        public String greet(String name) {
            // TODO: write your code here
            return "";
        }
    }
}
