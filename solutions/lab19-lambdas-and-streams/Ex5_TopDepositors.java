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
        Map<String, Long> totals = lines.stream()
                .map(l -> l.split(","))
                .filter(p -> Long.parseLong(p[2].trim()) > 0)
                .collect(Collectors.groupingBy(p -> p[1].trim(), Collectors.summingLong(p -> Long.parseLong(p[2].trim()))));
        return totals.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey()))
                .limit(n)
                .map(e -> e.getKey() + "=" + e.getValue())
                .toList();
    }
}
