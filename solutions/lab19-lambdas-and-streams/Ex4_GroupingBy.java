// Lab 19 · Exercise 4 of 5 · Challenge · groupingBy: count per group
//
// TASK: countPositiveByProduct(accounts) counts accounts with balance > 0 for each product, sorted by product.
// TASK: (This is a real Karat quick-fire question.)
// HINT: .filter(...).collect(Collectors.groupingBy(Account::product, TreeMap::new, Collectors.counting()))
//
// Check it:  python check.py 19.4      (from the java-hands-on folder)
import java.util.*;
import java.util.stream.*;

public class Ex4_GroupingBy {

    record Account(String id, String product, long balance) { }

    static Map<String, Long> countPositiveByProduct(List<Account> accounts) {
        return accounts.stream()
                .filter(a -> a.balance() > 0)
                .collect(Collectors.groupingBy(Account::product, TreeMap::new, Collectors.counting()));
    }
}
