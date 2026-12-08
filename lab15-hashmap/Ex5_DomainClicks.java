// Lab 15 · Exercise 5 of 5 · Boss: clicks per domain (Karat classic)
//
// TASK: Each line is "count,domain", e.g. "900,mail.yahoo.com". A click counts for the domain AND every parent:
// TASK: mail.yahoo.com, yahoo.com and com. Return the totals in a TreeMap.
// HINT: Start with the full domain, then keep cutting before the next dot: d = d.substring(d.indexOf('.') + 1)
//
// Check it:  python check.py 15.5      (from the java-hands-on folder)
import java.util.*;

public class Ex5_DomainClicks {

    static Map<String, Integer> domainCounts(List<String> lines) {
        // TODO: write your code here
        return new TreeMap<>();
    }
}
