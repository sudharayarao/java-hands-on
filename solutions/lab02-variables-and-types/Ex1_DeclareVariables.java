// Lab 02 · Exercise 1 of 5 · Warm-up · Four boxes, four types
//
// TASK: Inside profile(), declare four variables:
// TASK:   a String city = "Hyderabad", an int year = 2026, a double price = 49.99, a boolean isFun = true.
// TASK: Return them joined with "|":   Hyderabad|2026|49.99|true
// HINT: return city + "|" + year + "|" + price + "|" + isFun;
//
// Check it:  python check.py 2.1      (from the java-hands-on folder)
public class Ex1_DeclareVariables {

    static String profile() {
        String city = "Hyderabad";
        int year = 2026;
        double price = 49.99;
        boolean isFun = true;
        return city + "|" + year + "|" + price + "|" + isFun;
    }
}
