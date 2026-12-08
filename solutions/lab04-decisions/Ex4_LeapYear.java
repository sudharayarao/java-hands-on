// Lab 04 · Exercise 4 of 5 · Challenge · Leap year
//
// TASK: isLeap(year) is true when the year divides by 4, EXCEPT years that divide by 100,
// TASK: EXCEPT years that divide by 400 (those are leap years again). 2000 yes, 1900 no, 2024 yes, 2023 no.
// HINT: Combine with && and ||:  year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)
//
// Check it:  python check.py 4.4      (from the java-hands-on folder)
public class Ex4_LeapYear {

    static boolean isLeap(int year) {
        return year % 4 == 0 && (year % 100 != 0 || year % 400 == 0);
    }
}
