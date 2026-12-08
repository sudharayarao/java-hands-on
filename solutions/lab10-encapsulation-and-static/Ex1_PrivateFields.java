// Lab 10 · Exercise 1 of 5 · Warm-up · Private fields, public methods
//
// TASK: Student keeps name and marks private. Finish the getters, and setMarks(m) that only accepts 0..100
// TASK: (anything else is ignored and the old marks stay).
// HINT: Encapsulation = the object guards its own data. The check lives inside setMarks.
//
// Check it:  python check.py 10.1      (from the java-hands-on folder)
public class Ex1_PrivateFields {

    static class Student {
        private final String name;
        private int marks;

        Student(String name) {
            this.name = name;
        }

        String getName() {
            return name;
        }

        int getMarks() {
            return marks;
        }

        void setMarks(int m) {
            if (m >= 0 && m <= 100) marks = m;
        }
    }
}
