// Lab 19 · Exercise 5 of 5 · Boss: a full stream pipeline
//
// TASK: Lines are "date,account,amount". Only deposits count (amount > 0).
// TASK: topDepositors(lines, n) returns the n accounts with the biggest deposit totals as "ACCOUNT=total",
// TASK: biggest first, ties by account A-Z. Do it with streams.
// HINT: map each line to its parts, filter, groupingBy(account, summingLong(amount)), then stream the entrySet and sort.
//
// Check it:  python check.py 19.5      (from the java-hands-on folder)
import java.util.*;
import java.util.stream.*;

public class Ex5_TopDepositors {

    static List<String> topDepositors(List<String> lines, int n) {
        // TODO: write your code here
        return List.of();
    }
}
