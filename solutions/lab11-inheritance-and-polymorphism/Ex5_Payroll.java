// Lab 11 · Exercise 5 of 5 · Boss: payroll
//
// TASK: Three kinds of Employee, each with its own pay():
// TASK:   Salaried: the monthly salary.
// TASK:   Hourly: rate * hours, but hours over 40 pay 1.5x the rate.
// TASK:   Commissioned: base + 10% of sales.
// TASK: totalPayroll(staff) adds up everyone's pay. topEarner(staff) returns the name of the highest paid.
//
// Check it:  python check.py 11.5      (from the java-hands-on folder)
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
}
