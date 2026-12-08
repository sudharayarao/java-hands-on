// Lab 03 · Exercise 2 of 5 · Easy · Seconds to a clock
//
// TASK: toClock(3725) returns "1:02:05" (hours:minutes:seconds, minutes and seconds always 2 digits).
// HINT: hours = s / 3600, minutes = (s % 3600) / 60, seconds = s % 60. String.format("%d:%02d:%02d", h, m, s)
//
// Check it:  python check.py 3.2      (from the java-hands-on folder)
public class Ex2_SecondsToClock {

    static String toClock(int totalSeconds) {
        int h = totalSeconds / 3600;
        int m = (totalSeconds % 3600) / 60;
        int s = totalSeconds % 60;
        return String.format("%d:%02d:%02d", h, m, s);
    }
}
