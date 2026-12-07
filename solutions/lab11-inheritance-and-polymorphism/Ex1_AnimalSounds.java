// Lab 11 · Exercise 1 of 5 · Warm-up
// TITLE: Override a method
// TASK: Cat and Dog extend Animal. Override sound() so a Cat says "Meow" and a Dog says "Woof".
// TASK: Animal itself still says "...".
// HINT: In class Cat:  @Override String sound() { return "Meow"; }
// RUN:  java solutions/lab11-inheritance-and-polymorphism/Ex1_AnimalSounds.java      (from the java-hands-on folder)
// Or:   python check.py 11.1   (runs it and records your progress)
public class Ex1_AnimalSounds {

    static class Animal {
        String sound() {
            return "...";
        }
    }

    static class Cat extends Animal {
        @Override
        String sound() {
            return "Meow";
        }
    }

    static class Dog extends Animal {
        @Override
        String sound() {
            return "Woof";
        }
    }

    static void tests() {
        check("new Cat().sound()", new Cat().sound(), "Meow");
        check("new Dog().sound()", new Dog().sound(), "Woof");
        check("new Animal().sound()", new Animal().sound(), "...");
        Animal pet = new Cat();   // the variable's type is Animal, the object is a Cat
        check("Animal pet = new Cat()", pet.sound(), "Meow");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L11E1";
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
        System.out.println("L11E1  Override a method");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L11E1 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
