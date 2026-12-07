// Lab 17 · Exercise 3 of 5 · Medium
// TITLE: Comparable: teach a class how to sort itself
// TASK: Student implements Comparable<Student>. compareTo puts HIGHER marks first; equal marks go by name A-Z.
// TASK: ranking(students) sorts a copy and returns just the names.
// HINT: compareTo returns negative if this comes first, positive if other comes first, 0 if equal.
// HINT: Integer.compare(other.marks, this.marks) gives "higher first".
// RUN:  java solutions/lab17-sorting-and-comparators/Ex3_ComparableStudent.java      (from the java-hands-on folder)
// Or:   python check.py 17.3   (runs it and records your progress)
import java.util.*;

public class Ex3_ComparableStudent {

    static class Student implements Comparable<Student> {
        String name;
        int marks;
        Student(String name, int marks) { this.name = name; this.marks = marks; }

        public int compareTo(Student other) {
            if (marks != other.marks) return Integer.compare(other.marks, marks);
            return name.compareTo(other.name);
        }
    }

    static List<String> ranking(List<Student> students) {
        List<Student> copy = new ArrayList<>(students);
        Collections.sort(copy);
        List<String> names = new ArrayList<>();
        for (Student s : copy) names.add(s.name);
        return names;
    }

    static void tests() {
        List<Student> s = List.of(new Student("Ravi", 72), new Student("Ana", 91), new Student("Mei", 72), new Student("Joe", 85));
        check("ranking", ranking(s), "[Ana, Joe, Mei, Ravi]");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L17E3";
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
        System.out.println("L17E3  Comparable: teach a class how to sort itself");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L17E3 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
