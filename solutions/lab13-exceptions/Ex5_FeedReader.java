// Lab 13 · Exercise 5 of 5 · Boss: read a feed, skip the bad lines (Karat style)
//
// TASK: text has one "account,amount" per line. sumFeed(text) returns "total=<sum> bad=<count of bad lines>".
// TASK: A line is bad if it doesn't have exactly 2 parts or the amount isn't a whole number. Blank lines are skipped.
// TASK: Read it with a BufferedReader in try-with-resources:
// TASK:   try (BufferedReader in = new BufferedReader(new StringReader(text))) { ... in.readLine() ... }
// HINT: readLine() returns null at the end. It can throw IOException (checked), so catch it or declare it.
//
// Check it:  python check.py 13.5      (from the java-hands-on folder)
import java.io.*;

public class Ex5_FeedReader {

    static String sumFeed(String text) {
        long total = 0;
        int bad = 0;
        try (BufferedReader in = new BufferedReader(new StringReader(text))) {
            String line;
            while ((line = in.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] parts = line.split(",");
                if (parts.length != 2) { bad++; continue; }
                try {
                    total += Long.parseLong(parts[1].trim());
                } catch (NumberFormatException e) {
                    bad++;
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return "total=" + total + " bad=" + bad;
    }
}
