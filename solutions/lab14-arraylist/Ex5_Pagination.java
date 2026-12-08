// Lab 14 · Exercise 5 of 5 · Boss: pages of results
//
// TASK: page(items, pageSize, pageNumber) returns the items on that page (pages start at 1).
// TASK: A page past the end is an empty list. pageCount(items, pageSize) returns how many pages there are.
// TASK: With 7 items and pageSize 3: page 1 = first 3, page 3 = just the 7th, pageCount = 3.
// HINT: items.subList(from, to) where to = Math.min(from + pageSize, items.size()). Wrap it in new ArrayList<>(...).
//
// Check it:  python check.py 14.5      (from the java-hands-on folder)
import java.util.*;

public class Ex5_Pagination {

    static List<String> page(List<String> items, int pageSize, int pageNumber) {
        int from = (pageNumber - 1) * pageSize;
        if (pageNumber < 1 || from >= items.size()) return new ArrayList<>();
        int to = Math.min(from + pageSize, items.size());
        return new ArrayList<>(items.subList(from, to));
    }

    static int pageCount(List<String> items, int pageSize) {
        return (items.size() + pageSize - 1) / pageSize;
    }
}
