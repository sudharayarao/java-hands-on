// Lab 13 · Exercise 2 of 5 · Easy · finally always runs
//
// TASK: divideReport(a, b) builds a log. In try: append "result=" + (a / b).
// TASK: catch ArithmeticException (dividing by zero): append "error". In finally: append ";done".
// TASK: divideReport(10, 2) -> "result=5;done"   divideReport(1, 0) -> "error;done"
// HINT: Do the division BEFORE appending anything, or "result=" sneaks into the log before the crash.
//
// Check it:  python check.py 13.2      (from the java-hands-on folder)
public class Ex2_FinallyAlwaysRuns {

    static String divideReport(int a, int b) {
        StringBuilder log = new StringBuilder();
        try {
            log.append("result=" + (a / b));
        } catch (ArithmeticException e) {
            log.append("error");
        } finally {
            log.append(";done");
        }
        return log.toString();
    }
}
