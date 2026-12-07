// Lab 11 · Exercise 2 of 5 · Easy
// TITLE: super(...) builds the parent part first
// TASK: Employee extends Person. Its constructor already calls super(name); now also store the company.
// TASK: describe() returns "<name> works at <company>", e.g. "Asha works at Acme".
// HINT: name is private in Person, so use getName() from Employee.
// RUN:  java lab11-inheritance-and-polymorphism/Ex2_SuperConstructor.java      (from the java-hands-on folder)
// Or:   python check.py 11.2   (runs it and records your progress)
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

    static void tests() {
        Employee e = new Employee("Asha", "Acme");
        check("describe()", e.describe(), "Asha works at Acme");
        check("getName() is inherited", e.getName(), "Asha");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L11E2";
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
        System.out.println("L11E2  super(...) builds the parent part first");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L11E2 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
