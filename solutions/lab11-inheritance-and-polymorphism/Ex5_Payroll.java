// Lab 11 · Exercise 5 of 5 · Boss
// TITLE: Boss: payroll
// TASK: Three kinds of Employee, each with its own pay():
// TASK:   Salaried: the monthly salary.
// TASK:   Hourly: rate * hours, but hours over 40 pay 1.5x the rate.
// TASK:   Commissioned: base + 10% of sales.
// TASK: totalPayroll(staff) adds up everyone's pay. topEarner(staff) returns the name of the highest paid.
// RUN:  java solutions/lab11-inheritance-and-polymorphism/Ex5_Payroll.java      (from the java-hands-on folder)
// Or:   python check.py 11.5   (runs it and records your progress)
public class Ex5_Payroll {

    static class Employee {
        String name;
        Employee(String name) { this.name = name; }
        double pay() { return 0; }
    }

    static class Salaried extends Employee {
        double monthly;
        Salaried(String name, double monthly) { super(name); this.monthly = monthly; }
        @Override
        double pay() { return monthly; }
    }

    static class Hourly extends Employee {
        double rate, hours;
        Hourly(String name, double rate, double hours) { super(name); this.rate = rate; this.hours = hours; }
        @Override
        double pay() {
            if (hours <= 40) return rate * hours;
            return rate * 40 + rate * 1.5 * (hours - 40);
        }
    }

    static class Commissioned extends Employee {
        double base, sales;
        Commissioned(String name, double base, double sales) { super(name); this.base = base; this.sales = sales; }
        @Override
        double pay() { return base + sales * 0.10; }
    }

    static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) total += e.pay();
        return total;
    }

    static String topEarner(Employee[] staff) {
        Employee best = staff[0];
        for (Employee e : staff) {
            if (e.pay() > best.pay()) best = e;
        }
        return best.name;
    }

    static void tests() {
        Employee[] staff = {
                new Salaried("Asha", 5000),
                new Hourly("Ben", 20, 45),
                new Commissioned("Chen", 3000, 40000)};
        check("Hourly 20/h x 45h", staff[1].pay(), 950.0);
        check("Commissioned 3000 + 10% of 40000", staff[2].pay(), 7000.0);
        check("totalPayroll", totalPayroll(staff), 12950.0);
        check("topEarner", topEarner(staff), "Chen");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L11E5";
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
        System.out.println("L11E5  Boss: payroll");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L11E5 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
