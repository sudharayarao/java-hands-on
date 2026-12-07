// The 20 lessons shown on the tiles. Exercise lists come from exercises.js (built by tools/build.py).
// Cast: sudha (the hero), javi (a wise cup of Java), bugsy (the bug who loves to trip you up).
window.CAST = {
  sudha: { name: 'Sudha', face: '👩‍💻' },
  javi: { name: 'Javi', face: '☕' },
  bugsy: { name: 'Bugsy', face: '🐛' },
};

window.STAGES = [
  { name: 'Stage 1 · First Steps', labs: [1, 2, 3, 4, 5], color: 'sun' },
  { name: 'Stage 2 · Building Blocks', labs: [6, 7, 8], color: 'sky' },
  { name: 'Stage 3 · Thinking in Objects', labs: [9, 10, 11, 12, 13], color: 'grape' },
  { name: 'Stage 4 · Collections (Karat\'s favourite)', labs: [14, 15, 16, 17], color: 'mint' },
  { name: 'Stage 5 · Modern & Pro Java', labs: [18, 19, 20], color: 'fire' },
];

window.LABS = {
  1: {
    emoji: '👋', tagline: 'Make the computer say something',
    comic: [
      ['sudha', 'Okay Java, I\'m here. What do I do first?'],
      ['javi', 'Every Java program has a front door called main. The computer walks in there and runs line by line.'],
      ['bugsy', 'Heh heh. Forget ONE semicolon and I\'ll eat your whole program!'],
      ['javi', 'Ignore him. The compiler tells you the exact line. Read it, fix it, run again.'],
    ],
    idea: 'A Java program is a <b>recipe card</b>. The <code>class</code> is the card, <code>main</code> is "Step 1 starts here", and every instruction ends with <code>;</code> like a full stop.',
    code: `public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
        System.out.print("Same ");
        System.out.println("line");
    }
}`,
    output: `Hello, Java!
Same line`,
    points: [
      'Run any file with no setup: <code>java Hello.java</code>',
      '<code>println</code> prints then moves to a new line. <code>print</code> stays on the same line.',
      'Text goes in double quotes. Inside text, <code>\\"</code> is a quote and <code>\\\\</code> is a backslash.',
      'Java is case-sensitive: <code>System</code> works, <code>system</code> doesn\'t.',
    ],
    watch: 'Single quotes are for ONE character (<code>\'A\'</code>). Text always uses double quotes (<code>"Hi"</code>).',
    karat: 'In the interview you\'ll print results to check them. Get fast at <code>System.out.println(x)</code>. Type <code>sout</code> + Tab in IntelliJ.',
  },
  2: {
    emoji: '📦', tagline: 'Boxes that hold values',
    comic: [
      ['sudha', 'Why does Java want to know if it\'s an int or a double? Python never asks!'],
      ['javi', 'Each variable is a labelled box, and Java wants to know the box\'s SIZE before you put anything in.'],
      ['bugsy', 'Put 4 billion in an int box. I DARE you. 😈'],
      ['javi', 'That\'s overflow: the box is too small and the number wraps around to negative. Use a long for big money.'],
    ],
    idea: 'Think of <b>labelled lunch boxes</b>: <code>int</code> holds whole numbers, <code>double</code> holds decimals, <code>boolean</code> holds yes/no, <code>char</code> holds one letter, <code>String</code> holds text. The label (type) never changes.',
    code: `int age = 30;            // whole number (up to ~2.1 billion)
long views = 4_000_000_000L; // big whole number
double price = 49.99;    // decimal
boolean isFun = true;    // true or false
char grade = 'A';        // one character
String city = "Hyderabad"; // text

System.out.println(7 / 2);      // int division!
System.out.println(7 / 2.0);    // double division
System.out.println((int) 9.99); // cast: chops decimals`,
    output: `3
3.5
9`,
    points: [
      '<code>int / int</code> gives an int: the decimals are dropped. Make one side a double (<code>2.0</code>) to keep them.',
      'Casting <code>(int) 9.99</code> cuts off the decimals, it does not round.',
      'A <code>char</code> is secretly a number: <code>\'c\' - \'a\'</code> is 2.',
      '<code>var</code> lets Java guess the type: <code>var n = 5;</code> (still an int, forever).',
    ],
    watch: 'Money in an <code>int</code> overflows past ~2.1 billion and goes negative without any error. Use <code>long</code> for totals.',
    karat: 'Feeds of amounts: parse into <code>long</code>. Saying "I\'ll use long so totals don\'t overflow" out loud earns points.',
  },
  3: {
    emoji: '🧮', tagline: '+ − × ÷ and the magic %',
    comic: [
      ['sudha', 'What\'s this % thing? Percent?'],
      ['javi', 'Nope! It\'s the REMAINDER. 17 % 5 is 2, because 5 fits three times and 2 is left over.'],
      ['sudha', 'So n % 2 == 0 means... even!'],
      ['bugsy', 'And x++ and ++x are the SAME, right? Right?? 🙃'],
      ['javi', 'Not quite. x++ hands over the old value, then adds one. ++x adds first.'],
    ],
    idea: '<code>/</code> and <code>%</code> are a team, like sharing <b>17 sweets among 5 kids</b>: each kid gets <code>17 / 5 = 3</code>, and <code>17 % 5 = 2</code> are left in the bag.',
    code: `int sweets = 17, kids = 5;
System.out.println(sweets / kids);  // 3 each
System.out.println(sweets % kids);  // 2 left over

int n = 1234;
System.out.println(n % 10);   // last digit: 4
System.out.println(n / 10);   // drop last digit: 123

int x = 5;
int a = x++;  // a = 5, then x becomes 6
x += 10;      // same as x = x + 10 -> 16
System.out.println(a + " " + x);`,
    output: `3
2
4
123
5 16`,
    points: [
      '<code>% 10</code> grabs the last digit, <code>/ 10</code> chops it off. Great for digit puzzles.',
      '<code>+=</code>, <code>-=</code>, <code>*=</code> are shortcuts: <code>x += 3</code> means <code>x = x + 3</code>.',
      'Comparisons give booleans: <code>==</code> <code>!=</code> <code>&lt;</code> <code>&gt;=</code>. Combine with <code>&amp;&amp;</code> (and), <code>||</code> (or), <code>!</code> (not).',
      '<code>Math.max</code>, <code>Math.abs</code>, <code>Math.sqrt</code>, <code>Math.PI</code> are ready to use.',
    ],
    watch: 'In Java, <code>-7 % 2</code> is <code>-1</code>, not 1. To test odd, use <code>n % 2 != 0</code>, not <code>n % 2 == 1</code>.',
    karat: 'Time math (seconds to h:mm:ss) and coin change are classic warm-ups. They\'re just <code>/</code> and <code>%</code>.',
  },
  4: {
    emoji: '🚦', tagline: 'if, else and switch',
    comic: [
      ['sudha', 'How does my program choose what to do?'],
      ['javi', 'Like a traffic light: if it\'s green, go. Else if it\'s yellow, slow down. Else, stop.'],
      ['bugsy', 'Compare Strings with == and watch the magic! ✨'],
      ['javi', 'The "magic" is a bug. == checks if it\'s the SAME object. Use .equals() to compare text.'],
    ],
    idea: 'Code is a <b>road with forks</b>. <code>if</code> picks a branch based on a true/false question. Check the most specific case first: once a branch is taken, the rest are skipped.',
    code: `int score = 85;
if (score >= 90) {
    System.out.println("A");
} else if (score >= 80) {
    System.out.println("B");   // this one!
} else {
    System.out.println("Keep going");
}

String light = "GREEN";
String action = switch (light) {
    case "GREEN" -> "Go";
    case "YELLOW" -> "Slow";
    default -> "Stop";
};
System.out.println(action);`,
    output: `B
Go`,
    points: [
      'Order matters: check <code>&gt;= 90</code> before <code>&gt;= 80</code>, or every A becomes a B.',
      'The arrow <code>switch</code> (Java 14+) returns a value and never "falls through".',
      'Strings: <code>a.equals(b)</code>, never <code>a == b</code>.',
      'Combine conditions: <code>if (age &gt;= 18 &amp;&amp; hasId)</code>.',
    ],
    watch: '<code>if (x = 5)</code> doesn\'t compile in Java: one <code>=</code> assigns, two <code>==</code> compare.',
    karat: 'Business rules like "members ship free" are just ordered ifs. Say the order out loud before you code it.',
  },
  5: {
    emoji: '🔁', tagline: 'Do it again (and again)',
    comic: [
      ['sudha', 'I need to add the numbers 1 to 100. Do I write 100 lines?!'],
      ['javi', 'A loop does the boring repeating for you. Three parts: start, keep-going test, step.'],
      ['bugsy', 'Forget the step and your loop runs FOREVER. Muahaha! ♾️'],
      ['javi', 'If your program freezes, look for a loop whose test never becomes false.'],
    ],
    idea: 'A <code>for</code> loop is a <b>treadmill with a counter</b>: start at 1, keep running while the counter is ≤ 100, add 1 each lap. <code>while</code> is a treadmill that runs until a condition is false.',
    code: `int total = 0;
for (int i = 1; i <= 100; i++) {
    total += i;
}
System.out.println(total);

int n = 4096, steps = 0;
while (n > 1) {      // halve until we reach 1
    n /= 2;
    steps++;
}
System.out.println(steps);

for (int i = 1; i <= 10; i++) {
    if (i % 2 == 0) continue; // skip evens
    if (i > 7) break;         // stop early
    System.out.print(i + " ");
}`,
    output: `5050
12
1 3 5 7 `,
    points: [
      '<code>for</code> when you know how many times; <code>while</code> when you wait for something to happen.',
      '<code>break</code> leaves the loop now. <code>continue</code> skips to the next lap.',
      'Building text in a loop? Use a <code>StringBuilder</code>, not <code>+=</code> (Lab 7).',
      'Loops inside loops: the inner one runs fully for each lap of the outer one.',
    ],
    watch: 'Off-by-one: <code>i &lt; n</code> runs n times starting from 0; <code>i &lt;= n</code> runs n+1 times. Trace a tiny case.',
    karat: 'Saying "this loop is O(n)" for one loop and "O(n²)" for nested loops is expected. Practice saying it.',
  },
  6: {
    emoji: '🗃️', tagline: 'A row of numbered boxes',
    comic: [
      ['sudha', 'I have 5 scores. Do I need 5 variables?'],
      ['javi', 'Use an array: one name, numbered slots. Slots start at 0!'],
      ['bugsy', 'Ask for slot 5 in a 5-slot array. I LOVE ArrayIndexOutOfBoundsException. 😋'],
      ['javi', 'Slots go 0 to length-1. Loop with i < arr.length and he goes hungry.'],
    ],
    idea: 'An array is an <b>egg carton</b>: a fixed number of slots, numbered from 0. You can change what\'s in a slot, but you can\'t add more slots.',
    code: `int[] scores = {90, 72, 85};
System.out.println(scores[0]);       // first: 90
System.out.println(scores.length);   // 3

scores[1] = 75;                       // change a slot
int sum = 0;
for (int s : scores) sum += s;        // for-each
System.out.println(sum);

int[] counts = new int[3];            // {0, 0, 0}
counts[2]++;
System.out.println(java.util.Arrays.toString(counts));

int[][] grid = {{1, 2}, {3, 4}};      // 2D: rows of rows
System.out.println(grid[1][0]);`,
    output: `90
3
250
[0, 0, 1]
3`,
    points: [
      'Indexes run from <code>0</code> to <code>length - 1</code>.',
      '<code>new int[5]</code> starts full of zeros (<code>null</code> for objects).',
      'Print an array with <code>Arrays.toString(arr)</code>, otherwise you get gibberish like <code>[I@1b6d3586</code>.',
      'Use the value as an index to count things: <code>counts[vote]++</code>.',
    ],
    watch: 'Arrays have a fixed size. If you need to add items, use an <code>ArrayList</code> (Lab 14).',
    karat: 'The <code>int[26]</code> letter-count trick (Lab 7) and 2D grids both come up in Karat problems.',
  },
  7: {
    emoji: '🔤', tagline: 'Text: slice it, search it, build it',
    comic: [
      ['sudha', 'I called name.toUpperCase() but name didn\'t change! Is Java broken?'],
      ['javi', 'Strings are immutable: they never change. Methods hand you a NEW String. Catch it: name = name.toUpperCase();'],
      ['bugsy', 'Build a big string with += in a loop. So slow... so tasty. 🐌'],
      ['javi', 'Use a StringBuilder for that: one growing buffer instead of a new copy every time.'],
    ],
    idea: 'A String is <b>a word carved in stone</b>: you can read it, measure it, copy pieces of it, but not change it. A <code>StringBuilder</code> is a <b>whiteboard</b>: write, erase, add, then take a photo with <code>toString()</code>.',
    code: `String s = "  Hello, Java  ";
String t = s.trim();                 // "Hello, Java"
System.out.println(t.length());      // 11
System.out.println(t.charAt(0));     // H
System.out.println(t.indexOf("Java")); // 7
System.out.println(t.substring(7));  // Java
System.out.println(t.toLowerCase().contains("java"));

String[] parts = "A1,100".split(",");
System.out.println(parts[0] + " | " + parts[1]);

StringBuilder sb = new StringBuilder();
for (char c : "abc".toCharArray()) sb.append(c).append('-');
System.out.println(sb.reverse());`,
    output: `11
H
7
Java
true
A1 | 100
-c-b-a`,
    points: [
      'Compare text with <code>.equals()</code> (or <code>.equalsIgnoreCase()</code>).',
      '<code>split(",")</code> chops a line into parts. Use <code>split("\\\\s+")</code> for "any spaces".',
      '<code>indexOf</code> returns <code>-1</code> when not found. Always check it.',
      'A letter count: <code>int[] count = new int[26]; count[c - \'a\']++;</code>',
    ],
    watch: '<code>s.toUpperCase();</code> on its own line does nothing useful. Write <code>s = s.toUpperCase();</code>',
    karat: '"Can this word be built from these letters?" is a real Karat problem. It\'s the <code>int[26]</code> trick: Exercise 5.',
  },
  8: {
    emoji: '🧩', tagline: 'Name a job, reuse it everywhere',
    comic: [
      ['sudha', 'My main method is 200 lines long and I\'m lost.'],
      ['javi', 'Cut it into methods: small named jobs. Each takes inputs (parameters) and hands back one answer (return).'],
      ['bugsy', 'Recursion with no base case = stack overflow party! 🎉'],
      ['javi', 'Every recursive method needs a stop sign: the base case.'],
    ],
    idea: 'A method is a <b>vending machine</b>: put in coins (parameters), press the button (call it), get a snack back (return value). Recursion is a machine that calls a smaller copy of itself, like <b>Russian dolls</b>, until it reaches the smallest doll.',
    code: `static int square(int x) {          // returns an int
    return x * x;
}

static String greet(String name) {  // overloading:
    return "Hi " + name;            // same name,
}
static String greet() {             // different parameters
    return greet("friend");
}

static int countdown(int n) {       // recursion
    if (n == 0) return 0;           // base case: stop!
    return n + countdown(n - 1);
}

// in main:
System.out.println(square(7));
System.out.println(greet());
System.out.println(countdown(4));   // 4+3+2+1+0`,
    output: `49
Hi friend
10`,
    points: [
      'Signature = <code>static returnType name(params)</code>. <code>void</code> means it returns nothing.',
      'Java passes copies. Changing an <code>int</code> parameter doesn\'t change the caller\'s variable; changing an array\'s contents does.',
      'Overloading: same name, different parameter lists. Java picks by the arguments.',
      'Recursion = base case + a smaller call. Memoize (remember answers) to make it fast.',
    ],
    watch: 'Plain recursive Fibonacci makes billions of repeat calls by n = 50. Cache the answers in an array or map.',
    karat: 'Put your solution in a method that <b>returns</b> the answer and print it from main. Part 2 of the problem is then easy to add.',
  },
  9: {
    emoji: '🍪', tagline: 'Cookie cutters and cookies',
    comic: [
      ['sudha', 'What\'s the difference between a class and an object?'],
      ['javi', 'The class is the cookie cutter. Objects are the cookies. One cutter, many cookies, each with its own sprinkles.'],
      ['bugsy', 'Print your object and get Dog@1b6d3586. Very readable. 🤡'],
      ['javi', 'Override toString() and it prints something human.'],
    ],
    idea: 'A <b>class</b> is a blueprint: what data each object has (<b>fields</b>) and what it can do (<b>methods</b>). <code>new</code> stamps out an <b>object</b>. The <b>constructor</b> sets up each new object.',
    code: `class Dog {
    String name;      // fields: each dog has its own
    int age;

    Dog(String name, int age) {   // constructor
        this.name = name;          // this.name = the field
        this.age = age;
    }

    String bark() { return name + " says Woof!"; }

    @Override
    public String toString() { return name + " (" + age + ")"; }
}

Dog rex = new Dog("Rex", 3);
Dog bo = new Dog("Bo", 7);
System.out.println(rex.bark());
System.out.println(bo);`,
    output: `Rex says Woof!
Bo (7)`,
    points: [
      '<code>this.name</code> is the object\'s field; plain <code>name</code> is the parameter.',
      'Each object keeps its own field values. Changing one doesn\'t touch another.',
      'No constructor written? Java gives you an empty one for free.',
      'Override <code>toString()</code> so printing an object is readable.',
    ],
    watch: 'A variable holds a <b>reference</b> to an object. <code>Dog a = rex;</code> doesn\'t copy: both names point at the same dog.',
    karat: 'Quick-fire: "What are the four pillars of OOP?" Encapsulation, inheritance, polymorphism, abstraction. Labs 10–12 cover them.',
  },
  10: {
    emoji: '🔒', tagline: 'Guard your data · share with static',
    comic: [
      ['sudha', 'Anyone can do account.balance = -1000000. That feels wrong.'],
      ['javi', 'Make it private. Then only the class\'s own methods can touch it, and they check the rules first.'],
      ['sudha', 'And static?'],
      ['javi', 'static belongs to the CLASS, not one object. Like the ticket counter at a bakery that every customer shares.'],
      ['bugsy', 'Make everything public and static! What could go wrong? 🔥'],
    ],
    idea: '<b>Encapsulation</b> is a <b>bank teller window</b>: you can\'t walk into the vault (<code>private</code> fields), you ask the teller (<code>public</code> methods), who checks the rules. <b>static</b> is the <b>one clock on the wall</b> that everyone in the room shares.',
    code: `class Account {
    private static int nextId = 1;   // shared by all accounts
    private final String id;         // final: set once
    private long balance;            // hidden

    Account() { id = "ACC-" + nextId++; }

    boolean withdraw(long amt) {
        if (amt <= 0 || amt > balance) return false; // the rules
        balance -= amt;
        return true;
    }
    void deposit(long amt) { if (amt > 0) balance += amt; }
    long getBalance() { return balance; }  // read-only view
    String getId() { return id; }
}

Account a = new Account(), b = new Account();
a.deposit(100);
System.out.println(a.getId() + " " + a.withdraw(500) + " " + a.getBalance());
System.out.println(b.getId());`,
    output: `ACC-1 false 100
ACC-2`,
    points: [
      '<code>private</code> fields + <code>public</code> methods = the object protects itself.',
      '<code>final</code> field: assigned once, never changed. Immutable classes (like String) use only final fields.',
      '<code>static</code> fields are shared; <code>static</code> methods don\'t need an object: <code>Math.max(1, 2)</code>.',
      'A static method can\'t use instance fields: there\'s no <code>this</code> object.',
    ],
    watch: 'A static counter keeps counting across every object (and every test). That\'s the point, but remember it.',
    karat: 'Your Spring Boot entities and DTOs use private fields with getters. Same idea, and an easy thing to explain from your own work.',
  },
  11: {
    emoji: '🧬', tagline: 'Kids inherit from parents, then do it their way',
    comic: [
      ['sudha', 'Cat and Dog both have a name and both make a sound. Do I write it twice?'],
      ['javi', 'Put the shared part in Animal and say Cat extends Animal. The kids get it all for free.'],
      ['sudha', 'But a cat says Meow, not "..."'],
      ['javi', 'Then the Cat overrides sound(). Java calls the right version at runtime: that\'s polymorphism.'],
      ['bugsy', 'Misspell the method name and your "override" silently does nothing. 🤫'],
      ['javi', 'Unless you write @Override. Then the compiler catches the typo.'],
    ],
    idea: '<b>Inheritance</b> is a family recipe: the child gets the parent\'s recipe and can change one step (<b>override</b>). <b>Polymorphism</b>: you shout "Everyone, make a sound!" and each animal answers in its own way.',
    code: `class Animal {
    String name;
    Animal(String name) { this.name = name; }
    String sound() { return "..."; }
    String speak() { return name + ": " + sound(); }
}
class Cat extends Animal {
    Cat(String name) { super(name); }       // parent builds first
    @Override String sound() { return "Meow"; }
}
class Dog extends Animal {
    Dog(String name) { super(name); }
    @Override String sound() { return "Woof"; }
}

Animal[] zoo = { new Cat("Tom"), new Dog("Rex") };
for (Animal a : zoo) System.out.println(a.speak());`,
    output: `Tom: Meow
Rex: Woof`,
    points: [
      '<code>extends</code>: a class has exactly ONE parent class.',
      '<code>super(...)</code> calls the parent\'s constructor and must be the first line.',
      '<code>super.method()</code> runs the parent\'s version, so you can add to it instead of replacing it.',
      'Overriding = decided at runtime. Overloading (Lab 8) = decided at compile time.',
    ],
    watch: 'Always write <code>@Override</code>. Without it, a typo creates a NEW method and the parent\'s version still runs.',
    karat: 'Quick-fire: "Overriding vs overloading?" One sentence each, with the runtime/compile-time difference.',
  },
  12: {
    emoji: '🔌', tagline: 'Promises (interfaces) and half-built classes (abstract)',
    comic: [
      ['sudha', 'What\'s an interface? A class with nothing in it?'],
      ['javi', 'It\'s a PROMISE. "Anything that implements Payable has amountDue()." How it does it is up to each class.'],
      ['sudha', 'And an abstract class?'],
      ['javi', 'A half-built class: some methods done, some left blank for the children to finish. You can\'t make one directly.'],
      ['bugsy', 'A class can extend two parents, right? 👀'],
      ['javi', 'No. One parent class only, but as many interfaces as you like.'],
    ],
    idea: 'An <b>interface</b> is a <b>wall socket</b>: any plug with the right shape works, whether it\'s a lamp or a laptop. An <b>abstract class</b> is a <b>colouring book page</b>: the outline is drawn, and each child fills in the colours.',
    code: `interface Payable { long amountDue(); }       // the promise

abstract class Shape {                        // half-built
    abstract double area();                   // children fill in
    String describe() { return "area " + area(); } // done already
}
class Square extends Shape {
    double side;
    Square(double s) { side = s; }
    double area() { return side * side; }
}
class Invoice implements Payable {
    public long amountDue() { return 2500; }
}

Shape s = new Square(3);       // new Shape() would not compile
Payable p = new Invoice();
System.out.println(s.describe());
System.out.println(p.amountDue());`,
    output: `area 9.0
2500`,
    points: [
      'A class can <code>implements A, B, C</code> (many) but <code>extends</code> only one class.',
      'Interfaces can have <code>default</code> methods with a body (Java 8+).',
      'Abstract classes can have fields and constructors; interfaces can\'t hold state.',
      'An interface with one method can be written as a lambda (Lab 19).',
    ],
    watch: 'Interface methods are public. When you implement one, write <code>public</code>, or it won\'t compile.',
    karat: 'Quick-fire: "Interface vs abstract class?" In Spring, you code to interfaces (<code>AccountRepository</code>) and Spring provides the class.',
  },
  13: {
    emoji: '🧯', tagline: 'When things go wrong, handle it',
    comic: [
      ['sudha', 'The feed has a line "A1,abc" and my whole program crashed!'],
      ['javi', 'Long.parseLong("abc") throws a NumberFormatException. Catch it, note the bad line, and keep going.'],
      ['bugsy', 'Just catch Exception and print nothing. Hide ALL the problems! 🙈'],
      ['javi', 'Catch the specific exception you expect, and do something useful with it.'],
    ],
    idea: 'Exceptions are a <b>fire alarm</b>. <code>throw</code> pulls the alarm. <code>try</code> is "do this risky thing", <code>catch</code> is the fire drill plan, and <code>finally</code> is "lock the door on the way out", which happens no matter what.',
    code: `String[] lines = {"A1,100", "A1,abc", "B2,50"};
long total = 0;
int bad = 0;
for (String line : lines) {
    try {
        total += Long.parseLong(line.split(",")[1]);
    } catch (NumberFormatException e) {
        bad++;                         // note it, keep going
    } finally {
        System.out.println("checked " + line);
    }
}
System.out.println(total + " bad=" + bad);

static void withdraw(long amt) {
    if (amt <= 0) throw new IllegalArgumentException("must be positive");
}`,
    output: `checked A1,100
checked A1,abc
checked B2,50
150 bad=1`,
    points: [
      '<b>Checked</b> exceptions (IOException) must be caught or declared with <code>throws</code>.',
      '<b>Unchecked</b> ones (RuntimeException: NullPointerException, NumberFormatException) don\'t have to be.',
      'try-with-resources closes files and readers for you: <code>try (BufferedReader in = ...) { }</code>',
      'Make your own: <code>class InsufficientFundsException extends Exception</code>.',
    ],
    watch: 'An empty <code>catch (Exception e) {}</code> hides bugs. Catch the specific type and count, log or rethrow it.',
    karat: 'Part 3 of many Karat problems is "now the input has bad lines". Skipping and counting them is exactly this lab.',
  },
  14: {
    emoji: '📋', tagline: 'A list that grows',
    comic: [
      ['sudha', 'Arrays can\'t grow. What if I don\'t know how many items I\'ll get?'],
      ['javi', 'ArrayList! It grows as you add. add, get, remove, size, contains.'],
      ['bugsy', 'Remove items inside a for-each loop. ConcurrentModificationException incoming! 💥'],
      ['javi', 'Use removeIf, or an Iterator. Never remove from a list while a for-each walks it.'],
    ],
    idea: 'An <code>ArrayList</code> is a <b>train that adds carriages</b> when it gets full. Still numbered from 0, still fast to jump to carriage 7, but it never runs out of seats.',
    code: `import java.util.*;

List<String> fruits = new ArrayList<>();
fruits.add("apple");
fruits.add("fig");
fruits.add(0, "kiwi");                 // insert at the front
System.out.println(fruits);
System.out.println(fruits.get(1) + " " + fruits.size());

fruits.removeIf(f -> f.length() < 4);  // safe removal
System.out.println(fruits.contains("fig"));

List<Integer> nums = List.of(3, 1, 2);  // fixed, read-only list
List<Integer> copy = new ArrayList<>(nums);
Collections.sort(copy);
System.out.println(copy + " " + copy.subList(0, 2));`,
    output: `[kiwi, apple, fig]
apple 3
false
[1, 2, 3] [1, 2]`,
    points: [
      'Declare as the interface: <code>List&lt;String&gt; x = new ArrayList&lt;&gt;();</code>',
      'Lists hold objects: <code>List&lt;Integer&gt;</code>, not <code>List&lt;int&gt;</code>. Java boxes ints for you.',
      '<code>List.of(...)</code> can\'t be changed. Wrap it in <code>new ArrayList&lt;&gt;(...)</code> to edit it.',
      '<code>contains</code> on a list is O(n). For lots of lookups, use a Set (Lab 16).',
    ],
    watch: '<code>list.remove(1)</code> on a <code>List&lt;Integer&gt;</code> removes INDEX 1, not the number 1. Use <code>list.remove(Integer.valueOf(1))</code>.',
    karat: 'ArrayList is the right default. Quick-fire: "ArrayList vs LinkedList?" ArrayList: fast by index. LinkedList: cheap to add at the ends.',
  },
  15: {
    emoji: '🗺️', tagline: 'Look things up by key (THE Karat tool)',
    comic: [
      ['sudha', 'I need to count how many times each word shows up.'],
      ['javi', 'That\'s a HashMap: word → count. counts.merge(word, 1, Integer::sum) and you\'re done.'],
      ['sudha', 'One line?!'],
      ['javi', 'One line. Half of all Karat Java problems are "count or group things with a map".'],
      ['bugsy', 'HashMap prints in a random order. Good luck matching the expected output! 🎲'],
      ['javi', 'Need sorted keys? Use a TreeMap. Need insertion order? LinkedHashMap.'],
    ],
    idea: 'A map is a <b>coat check</b>: hand over a coat (value), get a ticket (key). Show the ticket later and get that exact coat back, instantly, no searching.',
    code: `import java.util.*;

Map<String, Integer> counts = new TreeMap<>();   // sorted keys
for (String w : "to be or not to be".split(" ")) {
    counts.merge(w, 1, Integer::sum);            // add 1 or start at 1
}
System.out.println(counts);
System.out.println(counts.get("to"));
System.out.println(counts.getOrDefault("java", 0));

Map<String, List<String>> byLetter = new TreeMap<>();
for (String w : List.of("apple", "bean", "avocado")) {
    byLetter.computeIfAbsent(w.substring(0, 1), k -> new ArrayList<>()).add(w);
}
System.out.println(byLetter);

for (Map.Entry<String, Integer> e : counts.entrySet()) {
    if (e.getValue() > 1) System.out.print(e.getKey() + " ");
}`,
    output: `{be=2, not=1, or=1, to=2}
2
0
{a=[apple, avocado], b=[bean]}
be to `,
    points: [
      '<code>merge(key, 1, Integer::sum)</code>: the counting one-liner.',
      '<code>computeIfAbsent(key, k -&gt; new ArrayList&lt;&gt;()).add(x)</code>: the grouping one-liner.',
      '<code>HashMap</code> O(1), no order · <code>TreeMap</code> sorted · <code>LinkedHashMap</code> insertion order.',
      'Loop with <code>entrySet()</code> to get keys and values together.',
    ],
    watch: '<code>map.get(missingKey)</code> returns <code>null</code>, and unboxing null into an int throws NullPointerException. Use <code>getOrDefault</code>.',
    karat: 'How HashMap works is a classic quick-fire: hashCode picks the bucket, equals finds the key, O(1) on average.',
  },
  16: {
    emoji: '🎒', tagline: 'No duplicates allowed',
    comic: [
      ['sudha', 'How do I know if I\'ve seen something before?'],
      ['javi', 'Put it in a Set. add() even tells you: true if it\'s new, false if it was already there.'],
      ['bugsy', 'Use list.contains() in a loop on a million items. Then go make tea. And dinner. 🐢'],
      ['javi', 'A HashSet answers "have I seen it?" in O(1). A list takes O(n).'],
    ],
    idea: 'A Set is a <b>guest list at the door</b>: each name is on it once. Asking "is Ana on the list?" is instant. <code>HashSet</code> is the fast bouncer, <code>TreeSet</code> keeps the list in A–Z order, <code>LinkedHashSet</code> keeps arrival order.',
    code: `import java.util.*;

Set<String> seen = new HashSet<>();
for (String s : List.of("tea", "coffee", "tea")) {
    if (!seen.add(s)) System.out.println("repeat: " + s);
}

Set<Integer> a = new TreeSet<>(List.of(1, 2, 3, 4));
Set<Integer> b = Set.of(3, 4, 5);
Set<Integer> both = new TreeSet<>(a);
both.retainAll(b);                    // intersection
System.out.println(both);

Set<String> inside = new HashSet<>();
inside.add("Ana");
System.out.println(inside.remove("Ana") + " " + inside.remove("Ana"));

System.out.println(new LinkedHashSet<>(List.of("b", "a", "b")));`,
    output: `repeat: tea
[3, 4]
true false
[b, a]`,
    points: [
      '<code>add</code> returns false if already there; <code>remove</code> returns false if it wasn\'t there.',
      '<code>retainAll</code> = both · <code>addAll</code> = either · <code>removeAll</code> = only in the first.',
      'Copy before set math: <code>new TreeSet&lt;&gt;(a)</code>, or you change <code>a</code>.',
      'Your own class in a HashSet? Override both <code>equals</code> AND <code>hashCode</code> (records do it for you).',
    ],
    watch: 'Overriding <code>equals</code> without <code>hashCode</code> breaks HashSet and HashMap: "equal" objects land in different buckets.',
    karat: 'The badge-log problem (Exercise 5) is a real Karat question. The trick is that add/remove return booleans.',
  },
  17: {
    emoji: '🏆', tagline: 'Put things in order, your way',
    comic: [
      ['sudha', 'Sorting numbers is easy. But how do I sort students by marks, then by name?'],
      ['javi', 'Give Java a Comparator: a rule that looks at two items and says which goes first.'],
      ['bugsy', 'Just subtract: a - b. Works every time... until it overflows. 😏'],
      ['javi', 'Use Integer.compare(a, b) or Comparator.comparing. No overflow surprises.'],
    ],
    idea: 'A comparator is a <b>referee</b>: you hand it two players and it says who goes first (negative = first one, positive = second one, 0 = tie). <code>Comparable</code> means the class has its own built-in referee.',
    code: `import java.util.*;

List<String> words = new ArrayList<>(List.of("pear", "fig", "banana", "kiwi"));
Collections.sort(words);                          // A-Z
System.out.println(words);

words.sort(Comparator.comparing(String::length)   // shortest first
        .thenComparing(Comparator.naturalOrder())); // ties A-Z
System.out.println(words);

record Student(String name, int marks) {}
List<Student> s = new ArrayList<>(List.of(
        new Student("Ravi", 72), new Student("Ana", 91), new Student("Mei", 72)));
s.sort(Comparator.comparingInt(Student::marks).reversed()
        .thenComparing(Student::name));
s.forEach(x -> System.out.print(x.name() + " "));`,
    output: `[banana, fig, kiwi, pear]
[fig, kiwi, pear, banana]
Ana Mei Ravi `,
    points: [
      '<code>Comparator.comparing(...)</code>, <code>.reversed()</code>, <code>.thenComparing(...)</code> chain together.',
      '<code>implements Comparable&lt;T&gt;</code> + <code>compareTo</code> = the class\'s natural order (TreeSet/TreeMap use it).',
      'Top N: sort, then <code>subList(0, Math.min(n, list.size()))</code>.',
      'Java\'s sort is stable: equal items keep their original order.',
    ],
    watch: '<code>.reversed()</code> reverses EVERYTHING before it in the chain. Put it right after the part you want reversed.',
    karat: '"Top N by count, ties alphabetically" shows up all the time (P1 part 2). Learn Exercise 4 by heart.',
  },
  18: {
    emoji: '🧪', tagline: 'Write it once for any type · data in one line',
    comic: [
      ['sudha', 'I wrote a box for Strings. Now I need one for Integers. Copy-paste?'],
      ['javi', 'Generics! Box<T>: T is a blank type that you fill in when you use it: Box<String>, Box<Integer>.'],
      ['sudha', 'And records?'],
      ['javi', 'A record is a data class in one line: constructor, getters, equals, hashCode and toString for free.'],
      ['bugsy', 'Write 50 lines of getters and equals by hand. I\'ll hide a typo in there. 📝'],
    ],
    idea: '<b>Generics</b> are a <b>labelled jar</b>: <code>Jar&lt;Cookies&gt;</code> only takes cookies, and the compiler checks it. A <b>record</b> is a <b>sealed envelope</b>: you put the data in when you make it, and it never changes.',
    code: `class Box<T> {                         // T = any type
    private final T value;
    Box(T value) { this.value = value; }
    T get() { return value; }
}

record Txn(String account, long cents) {   // all done!
    Txn {                                   // compact constructor
        if (cents == 0) throw new IllegalArgumentException("zero");
    }
}

static <T extends Comparable<T>> T maxOf(List<T> xs) {
    T best = xs.get(0);
    for (T x : xs) if (x.compareTo(best) > 0) best = x;
    return best;
}

Box<String> b = new Box<>("tea");
System.out.println(b.get().toUpperCase());
Txn t = new Txn("A1", 500);
System.out.println(t + " " + t.cents());
System.out.println(t.equals(new Txn("A1", 500)));
System.out.println(maxOf(List.of(3, 17, 5)));`,
    output: `TEA
Txn[account=A1, cents=500] 500
true
17`,
    points: [
      '<code>List&lt;String&gt;</code> was generics all along: the compiler stops you adding an Integer.',
      '<code>&lt;T extends Comparable&lt;T&gt;&gt;</code> = "any T that can compare itself".',
      'Record getters have no "get": <code>t.cents()</code>, not <code>t.getCents()</code>.',
      'Records are immutable and make perfect map keys and DTOs.',
    ],
    watch: 'Generics only work with objects: <code>Box&lt;int&gt;</code> won\'t compile. Use <code>Box&lt;Integer&gt;</code>.',
    karat: 'Records make Karat solutions shorter: <code>record Event(String name, String type)</code> instead of a whole class.',
  },
  19: {
    emoji: '🌊', tagline: 'Tiny functions and data pipelines',
    comic: [
      ['sudha', 'What\'s this arrow thing: x -> x * 2?'],
      ['javi', 'A lambda: a tiny method with no name. Take x, give back x times 2.'],
      ['sudha', 'And streams?'],
      ['javi', 'A conveyor belt for data: filter the bad ones out, map each one into something new, collect the results at the end.'],
      ['bugsy', 'Forget the final step and NOTHING happens. Streams are lazy! 😴'],
      ['javi', 'True: no terminal operation (toList, collect, sum, count), no work.'],
    ],
    idea: 'A stream is a <b>factory conveyor belt</b>: items go in one end, pass stations (<code>filter</code> = inspector, <code>map</code> = paint shop, <code>sorted</code> = sorter) and get boxed at the end (<code>toList</code>, <code>collect</code>).',
    code: `import java.util.*;
import java.util.stream.*;

List<String> words = List.of("java", "is", "very", "fun");
List<String> loud = words.stream()
        .filter(w -> w.length() > 3)    // keep long words
        .map(String::toUpperCase)       // transform
        .toList();                      // collect
System.out.println(loud);

int sum = IntStream.rangeClosed(1, 5).map(x -> x * x).sum();
System.out.println(sum);

record Acct(String product, long balance) {}
List<Acct> accts = List.of(new Acct("SAV", 50), new Acct("CHK", 0), new Acct("SAV", 9));
Map<String, Long> perProduct = accts.stream()
        .filter(a -> a.balance() > 0)
        .collect(Collectors.groupingBy(Acct::product, Collectors.counting()));
System.out.println(perProduct);`,
    output: `[JAVA, VERY]
55
{SAV=2}`,
    points: [
      'Lambda shapes: <code>Function</code> (in → out), <code>Predicate</code> (in → boolean), <code>Consumer</code> (in → nothing).',
      'Method references are short lambdas: <code>String::length</code> means <code>s -&gt; s.length()</code>.',
      '<code>groupingBy</code> + <code>counting()</code> / <code>summingLong()</code> is a map pipeline in one line.',
      'Streams don\'t change the source list. They produce something new.',
    ],
    watch: 'A stream can be used once. Calling a second terminal operation on the same stream throws IllegalStateException.',
    karat: 'Lesson 06 question 8 is exactly Exercise 4. A plain loop is also fine in the interview: use whichever you can explain.',
  },
  20: {
    emoji: '🧵', tagline: 'Many workers, one kitchen',
    comic: [
      ['sudha', 'Can Java do two things at once?'],
      ['javi', 'Yes, with threads: several workers in the same kitchen. Faster, but they can bump into each other.'],
      ['bugsy', 'Two threads, one counter, count++. Watch the numbers vanish! 👻'],
      ['javi', 'count++ is really read-add-write, and threads can interleave in the middle. Use AtomicInteger or synchronized.'],
      ['sudha', 'Do I create threads by hand?'],
      ['javi', 'Usually no. Use an ExecutorService: a team of workers you hand tasks to.'],
    ],
    idea: 'Threads are <b>cooks in one kitchen</b>. <code>synchronized</code> is the <b>one key to the spice cupboard</b>: only the cook holding it can open it. An <code>ExecutorService</code> is a <b>head chef</b> handing out orders to a fixed team.',
    code: `import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

AtomicInteger counter = new AtomicInteger();
ExecutorService pool = Executors.newFixedThreadPool(4);
List<Future<Integer>> results = new ArrayList<>();
for (int t = 1; t <= 4; t++) {
    int id = t;
    results.add(pool.submit(() -> {
        for (int i = 0; i < 1000; i++) counter.incrementAndGet();
        return id * 10;                 // a Callable returns a value
    }));
}
int sum = 0;
for (Future<Integer> f : results) sum += f.get();   // waits for each
pool.shutdown();
System.out.println(counter.get() + " " + sum);

Map<String, Integer> shared = new ConcurrentHashMap<>();
shared.merge("java", 1, Integer::sum);  // thread-safe merge`,
    output: `4000 100`,
    points: [
      '<code>thread.start()</code> runs it in parallel; <code>join()</code> waits for it to finish.',
      '<code>AtomicInteger</code> for counters, <code>synchronized</code> for blocks of shared state, <code>ConcurrentHashMap</code> for shared maps.',
      '<code>volatile</code> makes a change visible to other threads but does NOT make <code>count++</code> safe.',
      'Always <code>shutdown()</code> a pool, ideally in a <code>finally</code>.',
    ],
    watch: 'Calling <code>run()</code> instead of <code>start()</code> runs the code on the current thread: no parallelism at all.',
    karat: 'Quick-fire "threads in one breath": ExecutorService over raw threads; synchronized or locks for shared state; volatile = visibility, not atomicity; AtomicInteger for counters.',
  },
};
