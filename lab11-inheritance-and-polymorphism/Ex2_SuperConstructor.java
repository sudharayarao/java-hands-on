// Lab 11 · Exercise 2 of 5 · Easy · super(...) builds the parent part first
//
// TASK: Employee extends Person. Its constructor already calls super(name); now also store the company.
// TASK: describe() returns "<name> works at <company>", e.g. "Asha works at Acme".
// HINT: name is private in Person, so use getName() from Employee.
//
// Check it:  python check.py 11.2      (from the java-hands-on folder)
public class Ex2_SuperConstructor {

    static class Person {
        private final String name;

        Person(String name) {
            this.name = name;
        }

        String getName() {
            return name;
        }
    }

    static class Employee extends Person {
        private String company;

        Employee(String name, String company) {
            super(name);
            // TODO: write your code here
        }

        String describe() {
            // TODO: write your code here
            return "";
        }
    }
}
