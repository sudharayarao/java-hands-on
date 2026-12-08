// Lab 01 · Exercise 5 of 5 · Boss: name banner
//
// TASK: Make banner(name) print the name in a box of stars. banner("Sudha") prints:
// TASK:     *********
// TASK:     * Sudha *
// TASK:     *********
// TASK: The border is name.length() + 4 stars, so it fits any name.
// HINT: "*".repeat(5) gives "*****". Join Strings with +.
//
// Check it:  python check.py 1.5      (from the java-hands-on folder)
public class Ex5_NameBanner {

    static void banner(String name) {
        String border = "*".repeat(name.length() + 4);
        System.out.println(border);
        System.out.println("* " + name + " *");
        System.out.println(border);
    }
}
