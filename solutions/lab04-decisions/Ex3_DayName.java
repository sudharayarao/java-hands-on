// Lab 04 · Exercise 3 of 5 · Medium · Day name with switch
//
// TASK: dayName(1) is "Monday" ... dayName(7) is "Sunday". Anything else is "Invalid".
// HINT: return switch (d) { case 1 -> "Monday"; ... default -> "Invalid"; };
//
// Check it:  python check.py 4.3      (from the java-hands-on folder)
public class Ex3_DayName {

    static String dayName(int d) {
        return switch (d) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7 -> "Sunday";
            default -> "Invalid";
        };
    }
}
