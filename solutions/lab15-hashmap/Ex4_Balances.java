// Lab 15 · Exercise 4 of 5 · Challenge · Balances from a feed
//
// TASK: Each line is "accountId,amount" (amounts can be negative). balances(feed) returns the final balance
// TASK: per account, sorted by account id. Every account starts at 0.
// HINT: Long.parseLong(parts[1].trim()) and balances.merge(id, amount, Long::sum)
//
// Check it:  python check.py 15.4      (from the java-hands-on folder)
import java.util.*;

public class Ex4_Balances {

    static Map<String, Long> balances(List<String> feed) {
        Map<String, Long> out = new TreeMap<>();
        for (String line : feed) {
            String[] parts = line.split(",");
            out.merge(parts[0].trim(), Long.parseLong(parts[1].trim()), Long::sum);
        }
        return out;
    }
}
