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
        // TODO: write your code here
    }

    static class Hourly extends Employee {
        double rate, hours;
        Hourly(String name, double rate, double hours) { super(name); this.rate = rate; this.hours = hours; }
        // TODO: write your code here
    }

    static class Commissioned extends Employee {
        double base, sales;
        Commissioned(String name, double base, double sales) { super(name); this.base = base; this.sales = sales; }
        // TODO: write your code here
    }

    static double totalPayroll(Employee[] staff) {
        // TODO: write your code here
        return 0;
    }

    static String topEarner(Employee[] staff) {
        // TODO: write your code here
        return "";
    }
}
