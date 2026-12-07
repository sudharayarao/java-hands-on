// Lab 09 · Exercise 1 of 5 · Warm-up
// TITLE: Your first class
// TASK: Finish class Dog: the constructor stores name and age; bark() returns "<name> says Woof!".
// TASK: new Dog("Rex", 3).bark() -> "Rex says Woof!"
// HINT: In the constructor: this.name = name;  (this.name is the field, name is the parameter)
// RUN:  java solutions/lab09-classes-and-objects/Ex1_Dog.java      (from the java-hands-on folder)
// Or:   python check.py 9.1   (runs it and records your progress)
public class Ex1_Dog {

    static class Dog {
        String name;
        int age;

        Dog(String name, int age) {
            this.name = name;
            this.age = age;
        }

        String bark() {
            return name + " says Woof!";
        }
    }

    static void tests() {
        Dog rex = new Dog("Rex", 3);
        Dog bo = new Dog("Bo", 7);
        check("rex.bark()", rex.bark(), "Rex says Woof!");
        check("rex.age", rex.age, 3);
        check("bo.bark()", bo.bark(), "Bo says Woof!");
        check("bo.name", bo.name, "Bo");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L09E1";
    static int passed = 0, failed = 0;

    static void check(String what, Object got, Object want) {
        String g = String.valueOf(got), w = String.valueOf(want);
        if (g.equals(w)) {
            passed++;
            System.out.println("  PASS  " + what);
        } else {
            failed++;
            System.out.println("  FAIL  " + what);
            System.out.println("          expected: " + w.replace("\n", "\n                    "));
            System.out.println("          got:      " + g.replace("\n", "\n                    "));
        }
    }

    /** Runs the code and returns what it printed. */
    static String captureOut(Runnable r) {
        java.io.PrintStream old = System.out;
        java.io.ByteArrayOutputStream buf = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(buf, true));
        try { r.run(); } finally { System.setOut(old); }
        return buf.toString().replace("\r\n", "\n");
    }

    /** Runs the code and returns its value, or "ExceptionName: message" if it threw. */
    static String outcome(java.util.concurrent.Callable<?> c) {
        try { return String.valueOf(c.call()); }
        catch (Exception e) { return e.getClass().getSimpleName() + ": " + e.getMessage(); }
    }

    public static void main(String[] args) {
        System.out.println("L09E1  Your first class");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L09E1 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
