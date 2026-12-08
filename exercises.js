// Written by tools/build.py from tools/src/. Don't edit by hand.
window.EXERCISES = {
 "1": {
  "folder": "lab01-hello-java",
  "title": "Hello, Java!",
  "exercises": [
   {
    "id": "L01E1",
    "n": 1,
    "level": "Warm-up",
    "title": "Say hello",
    "task": "Make sayHello() print exactly:  Hello, Java!",
    "hint": "System.out.println(\"...\");",
    "file": "lab01-hello-java/Ex1_SayHello.java",
    "test": "tests/lab01-hello-java/Ex1_SayHello_Test.java"
   },
   {
    "id": "L01E2",
    "n": 2,
    "level": "Easy",
    "title": "Two lines about me",
    "task": "Make introduce() print two lines:\n    My name is Sudha\n    I am learning Java",
    "hint": "One println per line.",
    "file": "lab01-hello-java/Ex2_TwoLines.java",
    "test": "tests/lab01-hello-java/Ex2_TwoLines_Test.java"
   },
   {
    "id": "L01E3",
    "n": 3,
    "level": "Medium",
    "title": "print vs println",
    "task": "Make countdown() print   3 2 1 Go!   on ONE line.\nUse System.out.print(...) for \"3 \", \"2 \", \"1 \" and System.out.println(...) for \"Go!\".",
    "hint": "print stays on the same line; println moves to the next line after printing.",
    "file": "lab01-hello-java/Ex3_PrintVsPrintln.java",
    "test": "tests/lab01-hello-java/Ex3_PrintVsPrintln_Test.java"
   },
   {
    "id": "L01E4",
    "n": 4,
    "level": "Challenge",
    "title": "Quotes and backslashes",
    "task": "Make quote() print these two lines exactly:\n    Java said \"Hello!\"\n    Path: C:\\java",
    "hint": "Inside a String, write \\\" for a quote and \\\\ for one backslash.",
    "file": "lab01-hello-java/Ex4_EscapeCharacters.java",
    "test": "tests/lab01-hello-java/Ex4_EscapeCharacters_Test.java"
   },
   {
    "id": "L01E5",
    "n": 5,
    "level": "Boss",
    "title": "Boss: name banner",
    "task": "Make banner(name) print the name in a box of stars. banner(\"Sudha\") prints:\n    *********\n    * Sudha *\n    *********\nThe border is name.length() + 4 stars, so it fits any name.",
    "hint": "\"*\".repeat(5) gives \"*****\". Join Strings with +.",
    "file": "lab01-hello-java/Ex5_NameBanner.java",
    "test": "tests/lab01-hello-java/Ex5_NameBanner_Test.java"
   }
  ]
 },
 "2": {
  "folder": "lab02-variables-and-types",
  "title": "Variables & Types",
  "exercises": [
   {
    "id": "L02E1",
    "n": 1,
    "level": "Warm-up",
    "title": "Four boxes, four types",
    "task": "Inside profile(), declare four variables:\n  a String city = \"Hyderabad\", an int year = 2026, a double price = 49.99, a boolean isFun = true.\nReturn them joined with \"|\":   Hyderabad|2026|49.99|true",
    "hint": "return city + \"|\" + year + \"|\" + price + \"|\" + isFun;",
    "file": "lab02-variables-and-types/Ex1_DeclareVariables.java",
    "test": "tests/lab02-variables-and-types/Ex1_DeclareVariables_Test.java"
   },
   {
    "id": "L02E2",
    "n": 2,
    "level": "Easy",
    "title": "The integer division trap",
    "task": "average(a, b) must return the exact average as a double. average(3, 4) is 3.5, not 3.0.",
    "hint": "(a + b) / 2 is int division and drops the .5. Divide by 2.0 instead.",
    "file": "lab02-variables-and-types/Ex2_IntVsDouble.java",
    "test": "tests/lab02-variables-and-types/Ex2_IntVsDouble_Test.java"
   },
   {
    "id": "L02E3",
    "n": 3,
    "level": "Medium",
    "title": "Casting between types",
    "task": "toWholeRupees(99.99) returns 99: cast the double to int (casting cuts off the decimals, it doesn't round).\npercent(1, 4) returns 25.0: part out of whole as a percentage, as a double.",
    "hint": "(int) amount     and     part * 100.0 / whole",
    "file": "lab02-variables-and-types/Ex3_Casting.java",
    "test": "tests/lab02-variables-and-types/Ex3_Casting_Test.java"
   },
   {
    "id": "L02E4",
    "n": 4,
    "level": "Challenge",
    "title": "Characters are numbers too",
    "task": "nextLetter('a') returns 'b'.\nletterIndex('a') returns 0, letterIndex('c') returns 2 (position in the alphabet, from 0).",
    "hint": "(char) (c + 1)     and     c - 'a'",
    "file": "lab02-variables-and-types/Ex4_CharMath.java",
    "test": "tests/lab02-variables-and-types/Ex4_CharMath_Test.java"
   },
   {
    "id": "L02E5",
    "n": 5,
    "level": "Boss",
    "title": "Boss: the overflow bug",
    "task": "total(amounts) adds up the amounts. Two amounts of 2,000,000,000 must give 4000000000.\nAn int can only hold up to about 2.1 billion, so keep the running total in a long.",
    "hint": "long sum = 0;  then add each amount. (You can loop with: for (int a : amounts) { ... })",
    "file": "lab02-variables-and-types/Ex5_BigMoney.java",
    "test": "tests/lab02-variables-and-types/Ex5_BigMoney_Test.java"
   }
  ]
 },
 "3": {
  "folder": "lab03-operators-and-math",
  "title": "Operators & Math",
  "exercises": [
   {
    "id": "L03E1",
    "n": 1,
    "level": "Warm-up",
    "title": "Even or odd?",
    "task": "isEven(n) returns true when n is even. Works for negative numbers too.",
    "hint": "n % 2 is the remainder after dividing by 2.",
    "file": "lab03-operators-and-math/Ex1_EvenOdd.java",
    "test": "tests/lab03-operators-and-math/Ex1_EvenOdd_Test.java"
   },
   {
    "id": "L03E2",
    "n": 2,
    "level": "Easy",
    "title": "Seconds to a clock",
    "task": "toClock(3725) returns \"1:02:05\" (hours:minutes:seconds, minutes and seconds always 2 digits).",
    "hint": "hours = s / 3600, minutes = (s % 3600) / 60, seconds = s % 60. String.format(\"%d:%02d:%02d\", h, m, s)",
    "file": "lab03-operators-and-math/Ex2_SecondsToClock.java",
    "test": "tests/lab03-operators-and-math/Ex2_SecondsToClock_Test.java"
   },
   {
    "id": "L03E3",
    "n": 3,
    "level": "Medium",
    "title": "The ++ puzzle (predict, don't run)",
    "task": "Read this code and work out a, b and x at the end, WITHOUT running it:\n    int x = 5;\n    int a = x++;   // post-increment\n    int b = ++x;   // pre-increment\nReturn your answer as new int[]{a, b, x}.",
    "hint": "x++ hands over the OLD value, then adds 1. ++x adds 1 first, then hands over the NEW value.",
    "file": "lab03-operators-and-math/Ex3_PlusPlusPuzzle.java",
    "test": "tests/lab03-operators-and-math/Ex3_PlusPlusPuzzle_Test.java"
   },
   {
    "id": "L03E4",
    "n": 4,
    "level": "Challenge",
    "title": "Add up the digits",
    "task": "digitSum(1234) returns 10 (1+2+3+4). digitSum(0) returns 0. n is never negative.",
    "hint": "n % 10 is the last digit; n / 10 drops the last digit. Repeat while n > 0.",
    "file": "lab03-operators-and-math/Ex4_DigitSum.java",
    "test": "tests/lab03-operators-and-math/Ex4_DigitSum_Test.java"
   },
   {
    "id": "L03E5",
    "n": 5,
    "level": "Boss",
    "title": "Boss: make change",
    "task": "change(cents) returns the fewest coins as {quarters, dimes, nickels, pennies}.\nchange(87) returns {3, 1, 0, 2}: 3x25 + 1x10 + 0x5 + 2x1 = 87.",
    "hint": "Use / to count coins of one size, then % to keep what's left over.",
    "file": "lab03-operators-and-math/Ex5_MakeChange.java",
    "test": "tests/lab03-operators-and-math/Ex5_MakeChange_Test.java"
   }
  ]
 },
 "4": {
  "folder": "lab04-decisions",
  "title": "Decisions: if & switch",
  "exercises": [
   {
    "id": "L04E1",
    "n": 1,
    "level": "Warm-up",
    "title": "Letter grade",
    "task": "grade(score): 90 and up \"A\", 80 and up \"B\", 70 and up \"C\", 60 and up \"D\", otherwise \"F\".",
    "hint": "if / else if / else, checking the biggest number first.",
    "file": "lab04-decisions/Ex1_LetterGrade.java",
    "test": "tests/lab04-decisions/Ex1_LetterGrade_Test.java"
   },
   {
    "id": "L04E2",
    "n": 2,
    "level": "Easy",
    "title": "Biggest of three",
    "task": "max3(a, b, c) returns the biggest number. Don't use Math.max: use if statements.",
    "hint": "Start with int best = a; then if (b > best) best = b; ...",
    "file": "lab04-decisions/Ex2_MaxOfThree.java",
    "test": "tests/lab04-decisions/Ex2_MaxOfThree_Test.java"
   },
   {
    "id": "L04E3",
    "n": 3,
    "level": "Medium",
    "title": "Day name with switch",
    "task": "dayName(1) is \"Monday\" ... dayName(7) is \"Sunday\". Anything else is \"Invalid\".",
    "hint": "return switch (d) { case 1 -> \"Monday\"; ... default -> \"Invalid\"; };",
    "file": "lab04-decisions/Ex3_DayName.java",
    "test": "tests/lab04-decisions/Ex3_DayName_Test.java"
   },
   {
    "id": "L04E4",
    "n": 4,
    "level": "Challenge",
    "title": "Leap year",
    "task": "isLeap(year) is true when the year divides by 4, EXCEPT years that divide by 100,\nEXCEPT years that divide by 400 (those are leap years again). 2000 yes, 1900 no, 2024 yes, 2023 no.",
    "hint": "Combine with && and ||:  year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)",
    "file": "lab04-decisions/Ex4_LeapYear.java",
    "test": "tests/lab04-decisions/Ex4_LeapYear_Test.java"
   },
   {
    "id": "L04E5",
    "n": 5,
    "level": "Boss",
    "title": "Boss: shipping fee rules",
    "task": "shippingFee(orderTotal, isMember, zone) returns the fee in dollars. Apply the rules in this order:\n  1. zone must be \"LOCAL\", \"NATIONAL\" or \"INTL\", otherwise return -1.\n  2. orders of 100 or more ship free, except to \"INTL\".\n  3. members ship free to \"LOCAL\".\n  4. otherwise: LOCAL 5, NATIONAL 10, INTL 25.",
    "hint": "Compare Strings with .equals(...), never with ==. A switch on the zone works well for rule 4.",
    "file": "lab04-decisions/Ex5_ShippingFee.java",
    "test": "tests/lab04-decisions/Ex5_ShippingFee_Test.java"
   }
  ]
 },
 "5": {
  "folder": "lab05-loops",
  "title": "Loops",
  "exercises": [
   {
    "id": "L05E1",
    "n": 1,
    "level": "Warm-up",
    "title": "Add 1 to n",
    "task": "sumTo(n) returns 1 + 2 + ... + n. sumTo(0) is 0.",
    "hint": "for (int i = 1; i <= n; i++) { total += i; }",
    "file": "lab05-loops/Ex1_SumToN.java",
    "test": "tests/lab05-loops/Ex1_SumToN_Test.java"
   },
   {
    "id": "L05E2",
    "n": 2,
    "level": "Easy",
    "title": "Factorial",
    "task": "factorial(5) returns 120 (5*4*3*2*1). factorial(0) is 1. factorial(20) must work too.",
    "hint": "Use a long: 20! is too big for an int.",
    "file": "lab05-loops/Ex2_Factorial.java",
    "test": "tests/lab05-loops/Ex2_Factorial_Test.java"
   },
   {
    "id": "L05E3",
    "n": 3,
    "level": "Medium",
    "title": "FizzBuzz",
    "task": "fizzBuzz(n) returns the numbers 1..n separated by single spaces, but:\n  multiples of 3 become \"Fizz\", of 5 become \"Buzz\", of both become \"FizzBuzz\".\nfizzBuzz(5) is \"1 2 Fizz 4 Buzz\" (no space at the end).",
    "hint": "Check \"divisible by 15\" FIRST. Build the text with a StringBuilder and .strip() at the end.",
    "file": "lab05-loops/Ex3_FizzBuzz.java",
    "test": "tests/lab05-loops/Ex3_FizzBuzz_Test.java"
   },
   {
    "id": "L05E4",
    "n": 4,
    "level": "Challenge",
    "title": "Count digits with while",
    "task": "countDigits(12345) returns 5. countDigits(0) returns 1. countDigits(-907) returns 3.",
    "hint": "Make n positive first (Math.abs). Use a while loop that divides by 10. Think about 0 on its own.",
    "file": "lab05-loops/Ex4_CountDigits.java",
    "test": "tests/lab05-loops/Ex4_CountDigits_Test.java"
   },
   {
    "id": "L05E5",
    "n": 5,
    "level": "Boss",
    "title": "Boss: prime numbers",
    "task": "isPrime(n) is true when n > 1 and nothing from 2 up to sqrt(n) divides it.\nprimesUpTo(20) returns \"2 3 5 7 11 13 17 19\".",
    "hint": "In isPrime, return false as soon as you find a divisor (that's an early exit, like break). Loop i while i * i <= n. Reuse isPrime inside primesUpTo.",
    "file": "lab05-loops/Ex5_Primes.java",
    "test": "tests/lab05-loops/Ex5_Primes_Test.java"
   }
  ]
 },
 "6": {
  "folder": "lab06-arrays",
  "title": "Arrays",
  "exercises": [
   {
    "id": "L06E1",
    "n": 1,
    "level": "Warm-up",
    "title": "Add up an array",
    "task": "sum(nums) returns the total of all numbers. An empty array gives 0.",
    "hint": "for (int n : nums) { total += n; }",
    "file": "lab06-arrays/Ex1_SumArray.java",
    "test": "tests/lab06-arrays/Ex1_SumArray_Test.java"
   },
   {
    "id": "L06E2",
    "n": 2,
    "level": "Easy",
    "title": "Where is the biggest?",
    "task": "indexOfMax(nums) returns the INDEX of the largest number (the first one if there's a tie).\nAn empty array returns -1.",
    "hint": "Use a classic for (int i = 0; i < nums.length; i++) loop so you know the index.",
    "file": "lab06-arrays/Ex2_IndexOfMax.java",
    "test": "tests/lab06-arrays/Ex2_IndexOfMax_Test.java"
   },
   {
    "id": "L06E3",
    "n": 3,
    "level": "Medium",
    "title": "Reverse into a new array",
    "task": "reversed(nums) returns a NEW array with the numbers in reverse order. Don't change nums.",
    "hint": "int[] out = new int[nums.length];  out[i] = nums[nums.length - 1 - i];",
    "file": "lab06-arrays/Ex3_Reverse.java",
    "test": "tests/lab06-arrays/Ex3_Reverse_Test.java"
   },
   {
    "id": "L06E4",
    "n": 4,
    "level": "Challenge",
    "title": "Count votes with an array",
    "task": "votes holds candidate numbers 0..candidates-1. tally(votes, candidates) returns how many votes each got.\ntally({0, 2, 1, 2, 2}, 3) returns {1, 1, 3}.",
    "hint": "The vote IS the index:  counts[v]++;",
    "file": "lab06-arrays/Ex4_CountVotes.java",
    "test": "tests/lab06-arrays/Ex4_CountVotes_Test.java"
   },
   {
    "id": "L06E5",
    "n": 5,
    "level": "Boss",
    "title": "Boss: row and column totals",
    "task": "grid is a 2D array (rows of numbers, all rows the same length).\nrowSums(grid) returns the total of each row; colSums(grid) returns the total of each column.\nFor {{1,2,3},{4,5,6}}: rowSums is {6, 15} and colSums is {5, 7, 9}.",
    "hint": "grid.length is the number of rows; grid[0].length is the number of columns. Use two nested loops.",
    "file": "lab06-arrays/Ex5_GridTotals.java",
    "test": "tests/lab06-arrays/Ex5_GridTotals_Test.java"
   }
  ]
 },
 "7": {
  "folder": "lab07-strings",
  "title": "Strings & StringBuilder",
  "exercises": [
   {
    "id": "L07E1",
    "n": 1,
    "level": "Warm-up",
    "title": "Initials",
    "task": "initials(\"ada lovelace\") returns \"AL\". Extra spaces between or around words don't matter.",
    "hint": "name.trim().split(\"\\\\s+\") splits on any run of spaces. word.charAt(0), Character.toUpperCase(...)",
    "file": "lab07-strings/Ex1_Initials.java",
    "test": "tests/lab07-strings/Ex1_Initials_Test.java"
   },
   {
    "id": "L07E2",
    "n": 2,
    "level": "Easy",
    "title": "Count the vowels",
    "task": "countVowels(s) counts a, e, i, o, u in upper or lower case. countVowels(\"Java Rocks\") is 3.",
    "hint": "Loop over s.toLowerCase().toCharArray() and check \"aeiou\".indexOf(c) >= 0",
    "file": "lab07-strings/Ex2_CountVowels.java",
    "test": "tests/lab07-strings/Ex2_CountVowels_Test.java"
   },
   {
    "id": "L07E3",
    "n": 3,
    "level": "Medium",
    "title": "Palindrome check",
    "task": "isPalindrome(s) is true when s reads the same backwards, ignoring case and anything that isn't a letter or digit.\n\"Race car\" -> true, \"A man, a plan, a canal: Panama\" -> true, \"Java\" -> false.",
    "hint": "Keep only Character.isLetterOrDigit(c) characters (lowercased) in a StringBuilder, then compare it with its .reverse().",
    "file": "lab07-strings/Ex3_Palindrome.java",
    "test": "tests/lab07-strings/Ex3_Palindrome_Test.java"
   },
   {
    "id": "L07E4",
    "n": 4,
    "level": "Challenge",
    "title": "Squeeze repeated letters",
    "task": "compress(\"aaabccdddd\") returns \"a3b1c2d4\": each letter followed by how many times it repeats in a row.\ncompress(\"\") returns \"\".",
    "hint": "Walk the string with an index; count while the next char is the same. Append to a StringBuilder (not String +=).",
    "file": "lab07-strings/Ex4_Compress.java",
    "test": "tests/lab07-strings/Ex4_Compress_Test.java"
   },
   {
    "id": "L07E5",
    "n": 5,
    "level": "Boss",
    "title": "Boss: can I build the word? (Karat favourite)",
    "task": "canBuild(word, letters) is true when word can be spelled using the letters, each letter used at most once.\ncanBuild(\"cat\", \"tacx\") -> true;  canBuild(\"cool\", \"cola\") -> false (only one o).  Lowercase a-z only.",
    "hint": "int[] count = new int[26]; count letters with count[c - 'a']++, then use them up for the word. If any count goes below 0, the answer is false.",
    "file": "lab07-strings/Ex5_CanBuild.java",
    "test": "tests/lab07-strings/Ex5_CanBuild_Test.java"
   }
  ]
 },
 "8": {
  "folder": "lab08-methods-and-recursion",
  "title": "Methods & Recursion",
  "exercises": [
   {
    "id": "L08E1",
    "n": 1,
    "level": "Warm-up",
    "title": "Write your own methods",
    "task": "circleArea(r) returns pi * r * r.  rectangleArea(w, h) returns w * h.",
    "hint": "Math.PI is pi. A method's return type (double) says what it hands back.",
    "file": "lab08-methods-and-recursion/Ex1_AreaMethods.java",
    "test": "tests/lab08-methods-and-recursion/Ex1_AreaMethods_Test.java"
   },
   {
    "id": "L08E2",
    "n": 2,
    "level": "Easy",
    "title": "Same name, different parameters",
    "task": "Fill in the three add methods. Java picks one by the arguments you pass (that's overloading):\n  add(2, 3) -> 5     add(1, 2, 3) -> 6     add(\"Ja\", \"va\") -> \"Java\"",
    "hint": "",
    "file": "lab08-methods-and-recursion/Ex2_Overloading.java",
    "test": "tests/lab08-methods-and-recursion/Ex2_Overloading_Test.java"
   },
   {
    "id": "L08E3",
    "n": 3,
    "level": "Medium",
    "title": "Pass-by-value puzzle (predict, don't run)",
    "task": "Read this code and work out what it prints, WITHOUT running it:\n    static void change(int x, int[] arr) { x = 99; arr[0] = 99; }\n    int x = 5;  int[] arr = {5};\n    change(x, arr);\n    System.out.println(\"x=\" + x + \", arr[0]=\" + arr[0]);\nReturn the printed text from predict().",
    "hint": "Java copies the VALUE into the parameter. For an array, the value copied is the address of the same array.",
    "file": "lab08-methods-and-recursion/Ex3_PassByValue.java",
    "test": "tests/lab08-methods-and-recursion/Ex3_PassByValue_Test.java"
   },
   {
    "id": "L08E4",
    "n": 4,
    "level": "Challenge",
    "title": "Recursion: power",
    "task": "power(base, exp) returns base to the power exp, using RECURSION (the method calls itself). exp >= 0.\npower(2, 10) -> 1024, power(5, 0) -> 1.",
    "hint": "Base case: exp == 0 returns 1. Otherwise: base * power(base, exp - 1).",
    "file": "lab08-methods-and-recursion/Ex4_RecursivePower.java",
    "test": "tests/lab08-methods-and-recursion/Ex4_RecursivePower_Test.java"
   },
   {
    "id": "L08E5",
    "n": 5,
    "level": "Boss",
    "title": "Boss: fast Fibonacci (memoization)",
    "task": "fib(0)=0, fib(1)=1, fib(n)=fib(n-1)+fib(n-2). fib(10)=55.\nPlain recursion is far too slow for fib(90). Remember answers you've already worked out (memoize).",
    "hint": "static long[] memo = new long[100];  If memo[n] != 0 return it; otherwise work it out, store it, return it.",
    "file": "lab08-methods-and-recursion/Ex5_FastFibonacci.java",
    "test": "tests/lab08-methods-and-recursion/Ex5_FastFibonacci_Test.java"
   }
  ]
 },
 "9": {
  "folder": "lab09-classes-and-objects",
  "title": "Classes & Objects",
  "exercises": [
   {
    "id": "L09E1",
    "n": 1,
    "level": "Warm-up",
    "title": "Your first class",
    "task": "Finish class Dog: the constructor stores name and age; bark() returns \"<name> says Woof!\".\nnew Dog(\"Rex\", 3).bark() -> \"Rex says Woof!\"",
    "hint": "In the constructor: this.name = name;  (this.name is the field, name is the parameter)",
    "file": "lab09-classes-and-objects/Ex1_Dog.java",
    "test": "tests/lab09-classes-and-objects/Ex1_Dog_Test.java"
   },
   {
    "id": "L09E2",
    "n": 2,
    "level": "Easy",
    "title": "A nice toString()",
    "task": "Add a toString() method to Point so printing it shows \"(x, y)\", e.g. \"(3, -4)\".\nWithout it, Java prints something like Ex2_PointToString$Point@1b6d3586.",
    "hint": "@Override public String toString() { return ...; }",
    "file": "lab09-classes-and-objects/Ex2_PointToString.java",
    "test": "tests/lab09-classes-and-objects/Ex2_PointToString_Test.java"
   },
   {
    "id": "L09E3",
    "n": 3,
    "level": "Medium",
    "title": "Each object has its own state",
    "task": "Finish ClickCounter: click() adds 1, reset() goes back to 0, get() returns the count.\nTwo counters must count separately.",
    "hint": "",
    "file": "lab09-classes-and-objects/Ex3_ClickCounter.java",
    "test": "tests/lab09-classes-and-objects/Ex3_ClickCounter_Test.java"
   },
   {
    "id": "L09E4",
    "n": 4,
    "level": "Challenge",
    "title": "Bank account object",
    "task": "Finish Account. deposit(amount) adds money (ignore amounts <= 0).\nwithdraw(amount) takes money out and returns true, but returns false (and changes nothing)\nif the amount is <= 0 or more than the balance.",
    "hint": "",
    "file": "lab09-classes-and-objects/Ex4_BankAccount.java",
    "test": "tests/lab09-classes-and-objects/Ex4_BankAccount_Test.java"
   },
   {
    "id": "L09E5",
    "n": 5,
    "level": "Boss",
    "title": "Boss: shopping cart",
    "task": "An Item has a name, a price in cents and a quantity. lineTotal() is price * quantity.\nCart holds an array of Items. totalCents() adds up all line totals.\nbiggestLine() returns the NAME of the item with the largest line total (\"\" for an empty cart).",
    "hint": "Objects working together: Cart loops over items and asks each one for its lineTotal().",
    "file": "lab09-classes-and-objects/Ex5_ShoppingCart.java",
    "test": "tests/lab09-classes-and-objects/Ex5_ShoppingCart_Test.java"
   }
  ]
 },
 "10": {
  "folder": "lab10-encapsulation-and-static",
  "title": "Encapsulation & static",
  "exercises": [
   {
    "id": "L10E1",
    "n": 1,
    "level": "Warm-up",
    "title": "Private fields, public methods",
    "task": "Student keeps name and marks private. Finish the getters, and setMarks(m) that only accepts 0..100\n(anything else is ignored and the old marks stay).",
    "hint": "Encapsulation = the object guards its own data. The check lives inside setMarks.",
    "file": "lab10-encapsulation-and-static/Ex1_PrivateFields.java",
    "test": "tests/lab10-encapsulation-and-static/Ex1_PrivateFields_Test.java"
   },
   {
    "id": "L10E2",
    "n": 2,
    "level": "Easy",
    "title": "static: shared by every object",
    "task": "Each new Ticket gets the next number: the first is 1, then 2, then 3...\nTicket.issued (static) counts how many tickets were made in total.",
    "hint": "static fields belong to the CLASS, not to one object. In the constructor: issued++; number = issued;",
    "file": "lab10-encapsulation-and-static/Ex2_TicketNumbers.java",
    "test": "tests/lab10-encapsulation-and-static/Ex2_TicketNumbers_Test.java"
   },
   {
    "id": "L10E3",
    "n": 3,
    "level": "Medium",
    "title": "A static utility class",
    "task": "MathUtil has only static methods, so nobody needs to create one (the constructor is private).\nclamp(v, lo, hi) keeps v inside lo..hi: clamp(15, 0, 10) -> 10, clamp(-3, 0, 10) -> 0, clamp(5, 0, 10) -> 5.\nisBetween(v, lo, hi) is true when lo <= v <= hi.",
    "hint": "",
    "file": "lab10-encapsulation-and-static/Ex3_StaticUtility.java",
    "test": "tests/lab10-encapsulation-and-static/Ex3_StaticUtility_Test.java"
   },
   {
    "id": "L10E4",
    "n": 4,
    "level": "Challenge",
    "title": "An immutable Money class",
    "task": "Money never changes after it is made (like String). plus(other) returns a NEW Money.\ntoString() shows dollars: new Money(1234) -> \"$12.34\", new Money(5) -> \"$0.05\".",
    "hint": "private final long cents;   String.format(\"$%d.%02d\", cents / 100, cents % 100)",
    "file": "lab10-encapsulation-and-static/Ex4_ImmutableMoney.java",
    "test": "tests/lab10-encapsulation-and-static/Ex4_ImmutableMoney_Test.java"
   },
   {
    "id": "L10E5",
    "n": 5,
    "level": "Boss",
    "title": "Boss: a safe bank account",
    "task": "Each SafeAccount gets an id \"ACC-1\", \"ACC-2\"... from a private static counter.\nThere is no setter for the balance. deposit(amt) needs amt > 0; withdraw(amt) needs 0 < amt <= balance.\nBoth return true when they worked. getTxCount() counts only successful deposits and withdrawals.",
    "hint": "",
    "file": "lab10-encapsulation-and-static/Ex5_SafeAccount.java",
    "test": "tests/lab10-encapsulation-and-static/Ex5_SafeAccount_Test.java"
   }
  ]
 },
 "11": {
  "folder": "lab11-inheritance-and-polymorphism",
  "title": "Inheritance & Polymorphism",
  "exercises": [
   {
    "id": "L11E1",
    "n": 1,
    "level": "Warm-up",
    "title": "Override a method",
    "task": "Cat and Dog extend Animal. Override sound() so a Cat says \"Meow\" and a Dog says \"Woof\".\nAnimal itself still says \"...\".",
    "hint": "In class Cat:  @Override String sound() { return \"Meow\"; }",
    "file": "lab11-inheritance-and-polymorphism/Ex1_AnimalSounds.java",
    "test": "tests/lab11-inheritance-and-polymorphism/Ex1_AnimalSounds_Test.java"
   },
   {
    "id": "L11E2",
    "n": 2,
    "level": "Easy",
    "title": "super(...) builds the parent part first",
    "task": "Employee extends Person. Its constructor already calls super(name); now also store the company.\ndescribe() returns \"<name> works at <company>\", e.g. \"Asha works at Acme\".",
    "hint": "name is private in Person, so use getName() from Employee.",
    "file": "lab11-inheritance-and-polymorphism/Ex2_SuperConstructor.java",
    "test": "tests/lab11-inheritance-and-polymorphism/Ex2_SuperConstructor_Test.java"
   },
   {
    "id": "L11E3",
    "n": 3,
    "level": "Medium",
    "title": "Polymorphism: one loop, many shapes",
    "task": "Circle and Rect override area(). totalArea(shapes) adds up the area of every shape in the array,\nwhatever kind it is. Java calls the right area() for each object at runtime.",
    "hint": "",
    "file": "lab11-inheritance-and-polymorphism/Ex3_ShapesAreas.java",
    "test": "tests/lab11-inheritance-and-polymorphism/Ex3_ShapesAreas_Test.java"
   },
   {
    "id": "L11E4",
    "n": 4,
    "level": "Challenge",
    "title": "Reuse the parent's method with super.",
    "task": "SavingsAccount overrides describe() to ADD to what Account says, not replace it:\nAccount says \"Account A1\", SavingsAccount says \"Account A1 (savings, 4.0%)\".",
    "hint": "return super.describe() + \" (savings, \" + rate + \"%)\";",
    "file": "lab11-inheritance-and-polymorphism/Ex4_CallingSuper.java",
    "test": "tests/lab11-inheritance-and-polymorphism/Ex4_CallingSuper_Test.java"
   },
   {
    "id": "L11E5",
    "n": 5,
    "level": "Boss",
    "title": "Boss: payroll",
    "task": "Three kinds of Employee, each with its own pay():\n  Salaried: the monthly salary.\n  Hourly: rate * hours, but hours over 40 pay 1.5x the rate.\n  Commissioned: base + 10% of sales.\ntotalPayroll(staff) adds up everyone's pay. topEarner(staff) returns the name of the highest paid.",
    "hint": "",
    "file": "lab11-inheritance-and-polymorphism/Ex5_Payroll.java",
    "test": "tests/lab11-inheritance-and-polymorphism/Ex5_Payroll_Test.java"
   }
  ]
 },
 "12": {
  "folder": "lab12-interfaces-and-abstract",
  "title": "Interfaces & Abstract Classes",
  "exercises": [
   {
    "id": "L12E1",
    "n": 1,
    "level": "Warm-up",
    "title": "Implement an interface",
    "task": "Greeter is an interface: a promise that a class has greet(name).\nEnglish greets \"Hello, Ana!\" and Spanish greets \"Hola, Ana!\".",
    "hint": "",
    "file": "lab12-interfaces-and-abstract/Ex1_Greeters.java",
    "test": "tests/lab12-interfaces-and-abstract/Ex1_Greeters_Test.java"
   },
   {
    "id": "L12E2",
    "n": 2,
    "level": "Easy",
    "title": "Abstract class: a half-built class",
    "task": "Shape is abstract: it already has describe(), but each subclass must fill in name() and area().\nnew Square(3).describe() -> \"Square with area 9.0\"; new Circle(1).describe() -> \"Circle with area 3.1\".",
    "hint": "You can't write new Shape(), only new Square(...) or new Circle(...).",
    "file": "lab12-interfaces-and-abstract/Ex2_AbstractShape.java",
    "test": "tests/lab12-interfaces-and-abstract/Ex2_AbstractShape_Test.java"
   },
   {
    "id": "L12E3",
    "n": 3,
    "level": "Medium",
    "title": "Default methods in an interface",
    "task": "Discount has one abstract method, apply(price), and a default method applyTwice(price) that applies it twice.\nWrite applyTwice, and make TenPercentOff take 10% off: apply(100) -> 90.0, applyTwice(100) -> 81.0.",
    "hint": "",
    "file": "lab12-interfaces-and-abstract/Ex3_DefaultMethod.java",
    "test": "tests/lab12-interfaces-and-abstract/Ex3_DefaultMethod_Test.java"
   },
   {
    "id": "L12E4",
    "n": 4,
    "level": "Challenge",
    "title": "One class, two interfaces",
    "task": "Invoice implements BOTH Payable and Printable (a class can extend only one class, but implement many interfaces).\namountDue() returns the cents; print() returns \"Invoice INV-7: $25.00\".\ntotalDue(items) adds up amountDue() for any Payables.",
    "hint": "",
    "file": "lab12-interfaces-and-abstract/Ex4_TwoInterfaces.java",
    "test": "tests/lab12-interfaces-and-abstract/Ex4_TwoInterfaces_Test.java"
   },
   {
    "id": "L12E5",
    "n": 5,
    "level": "Boss",
    "title": "Boss: try payment methods in order",
    "task": "A PaymentMethod tries to pay(cents) and returns true if it worked.\n  Card has a credit limit: it pays while the total charged stays within the limit.\n  Wallet has a balance: it pays if the balance covers it (and the balance goes down).\ncheckout(cents, methods...) tries each method in order and returns the name() of the first that pays,\nor \"DECLINED\" if none can.",
    "hint": "",
    "file": "lab12-interfaces-and-abstract/Ex5_PaymentChain.java",
    "test": "tests/lab12-interfaces-and-abstract/Ex5_PaymentChain_Test.java"
   }
  ]
 },
 "13": {
  "folder": "lab13-exceptions",
  "title": "Exceptions",
  "exercises": [
   {
    "id": "L13E1",
    "n": 1,
    "level": "Warm-up",
    "title": "Catch a bad number",
    "task": "parseOrZero(s) turns text into an int. If the text is not a number (or is null), return 0 instead of crashing.\n\"42\" -> 42, \" 7 \" -> 7, \"abc\" -> 0, \"\" -> 0, null -> 0.",
    "hint": "try { ... Integer.parseInt(s.trim()) ... } catch (NumberFormatException e) { ... }. Check null first.",
    "file": "lab13-exceptions/Ex1_SafeParse.java",
    "test": "tests/lab13-exceptions/Ex1_SafeParse_Test.java"
   },
   {
    "id": "L13E2",
    "n": 2,
    "level": "Easy",
    "title": "finally always runs",
    "task": "divideReport(a, b) builds a log. In try: append \"result=\" + (a / b).\ncatch ArithmeticException (dividing by zero): append \"error\". In finally: append \";done\".\ndivideReport(10, 2) -> \"result=5;done\"   divideReport(1, 0) -> \"error;done\"",
    "hint": "Do the division BEFORE appending anything, or \"result=\" sneaks into the log before the crash.",
    "file": "lab13-exceptions/Ex2_FinallyAlwaysRuns.java",
    "test": "tests/lab13-exceptions/Ex2_FinallyAlwaysRuns_Test.java"
   },
   {
    "id": "L13E3",
    "n": 3,
    "level": "Medium",
    "title": "Throw your own exceptions",
    "task": "withdraw(balance, amount) returns the new balance, but must refuse bad requests by THROWING:\n  amount <= 0      -> throw new IllegalArgumentException(\"amount must be positive\")\n  amount > balance -> throw new IllegalStateException(\"insufficient funds\")",
    "hint": "",
    "file": "lab13-exceptions/Ex3_ThrowIt.java",
    "test": "tests/lab13-exceptions/Ex3_ThrowIt_Test.java"
   },
   {
    "id": "L13E4",
    "n": 4,
    "level": "Challenge",
    "title": "A custom checked exception",
    "task": "InsufficientFundsException extends Exception (so it is CHECKED: callers must catch or declare it).\nIts constructor stores shortBy and passes the message \"short by <shortBy>\" to super(...).\nwithdraw(balance, amount) throws it when amount > balance, otherwise returns the new balance.",
    "hint": "super(...) must be the FIRST line in the constructor.",
    "file": "lab13-exceptions/Ex4_CustomException.java",
    "test": "tests/lab13-exceptions/Ex4_CustomException_Test.java"
   },
   {
    "id": "L13E5",
    "n": 5,
    "level": "Boss",
    "title": "Boss: read a feed, skip the bad lines (Karat style)",
    "task": "text has one \"account,amount\" per line. sumFeed(text) returns \"total=<sum> bad=<count of bad lines>\".\nA line is bad if it doesn't have exactly 2 parts or the amount isn't a whole number. Blank lines are skipped.\nRead it with a BufferedReader in try-with-resources:\n  try (BufferedReader in = new BufferedReader(new StringReader(text))) { ... in.readLine() ... }",
    "hint": "readLine() returns null at the end. It can throw IOException (checked), so catch it or declare it.",
    "file": "lab13-exceptions/Ex5_FeedReader.java",
    "test": "tests/lab13-exceptions/Ex5_FeedReader_Test.java"
   }
  ]
 },
 "14": {
  "folder": "lab14-arraylist",
  "title": "ArrayList",
  "exercises": [
   {
    "id": "L14E1",
    "n": 1,
    "level": "Warm-up",
    "title": "Build a new list",
    "task": "evens(nums) returns a NEW list with only the even numbers, in the same order.",
    "hint": "List<Integer> out = new ArrayList<>();  out.add(n);",
    "file": "lab14-arraylist/Ex1_KeepEvens.java",
    "test": "tests/lab14-arraylist/Ex1_KeepEvens_Test.java"
   },
   {
    "id": "L14E2",
    "n": 2,
    "level": "Easy",
    "title": "Remove while looping (safely)",
    "task": "removeShort(words, minLen) removes, IN PLACE, every word shorter than minLen.\nCareful: calling words.remove(...) inside a for-each loop throws ConcurrentModificationException.",
    "hint": "words.removeIf(w -> w.length() < minLen);   or an Iterator with it.remove()",
    "file": "lab14-arraylist/Ex2_RemoveShortWords.java",
    "test": "tests/lab14-arraylist/Ex2_RemoveShortWords_Test.java"
   },
   {
    "id": "L14E3",
    "n": 3,
    "level": "Medium",
    "title": "Remove duplicates, keep the order",
    "task": "dedupe(items) returns a new list with each item once, in the order it first appeared.\nUse only a List here (contains). Lab 16 shows the faster way with a Set.",
    "hint": "",
    "file": "lab14-arraylist/Ex3_DedupeKeepOrder.java",
    "test": "tests/lab14-arraylist/Ex3_DedupeKeepOrder_Test.java"
   },
   {
    "id": "L14E4",
    "n": 4,
    "level": "Challenge",
    "title": "Merge two sorted lists",
    "task": "a and b are each sorted. merge(a, b) returns one sorted list with everything, WITHOUT calling sort.",
    "hint": "Two pointers i and j. Take the smaller of a.get(i) and b.get(j), move that pointer. Then add what's left.",
    "file": "lab14-arraylist/Ex4_MergeSorted.java",
    "test": "tests/lab14-arraylist/Ex4_MergeSorted_Test.java"
   },
   {
    "id": "L14E5",
    "n": 5,
    "level": "Boss",
    "title": "Boss: pages of results",
    "task": "page(items, pageSize, pageNumber) returns the items on that page (pages start at 1).\nA page past the end is an empty list. pageCount(items, pageSize) returns how many pages there are.\nWith 7 items and pageSize 3: page 1 = first 3, page 3 = just the 7th, pageCount = 3.",
    "hint": "items.subList(from, to) where to = Math.min(from + pageSize, items.size()). Wrap it in new ArrayList<>(...).",
    "file": "lab14-arraylist/Ex5_Pagination.java",
    "test": "tests/lab14-arraylist/Ex5_Pagination_Test.java"
   }
  ]
 },
 "15": {
  "folder": "lab15-hashmap",
  "title": "HashMap",
  "exercises": [
   {
    "id": "L15E1",
    "n": 1,
    "level": "Warm-up",
    "title": "Count words with a map",
    "task": "wordCount(text) returns how many times each word appears, lowercased, sorted by word.\nReturn a TreeMap so the words come out sorted: \"the cat saw The dog\" -> {cat=1, dog=1, saw=1, the=2}",
    "hint": "counts.merge(word, 1, Integer::sum);   split with text.trim().split(\"\\\\s+\")",
    "file": "lab15-hashmap/Ex1_WordCount.java",
    "test": "tests/lab15-hashmap/Ex1_WordCount_Test.java"
   },
   {
    "id": "L15E2",
    "n": 2,
    "level": "Easy",
    "title": "Look up with a default",
    "task": "lookup(book, name) returns the number, or \"unknown\" if the name isn't there.\ninvert(book) returns a TreeMap from number back to name.",
    "hint": "book.getOrDefault(name, \"unknown\");  for (Map.Entry<String, String> e : book.entrySet()) ...",
    "file": "lab15-hashmap/Ex2_PhoneBook.java",
    "test": "tests/lab15-hashmap/Ex2_PhoneBook_Test.java"
   },
   {
    "id": "L15E3",
    "n": 3,
    "level": "Medium",
    "title": "Group into lists",
    "task": "groupByFirst(words) groups words by their first letter, keeping the input order inside each group.\n[\"apple\",\"bean\",\"avocado\",\"banana\",\"cherry\"] -> {a=[apple, avocado], b=[bean, banana], c=[cherry]}",
    "hint": "groups.computeIfAbsent(letter, k -> new ArrayList<>()).add(word);  Use a TreeMap.",
    "file": "lab15-hashmap/Ex3_GroupByLetter.java",
    "test": "tests/lab15-hashmap/Ex3_GroupByLetter_Test.java"
   },
   {
    "id": "L15E4",
    "n": 4,
    "level": "Challenge",
    "title": "Balances from a feed",
    "task": "Each line is \"accountId,amount\" (amounts can be negative). balances(feed) returns the final balance\nper account, sorted by account id. Every account starts at 0.",
    "hint": "Long.parseLong(parts[1].trim()) and balances.merge(id, amount, Long::sum)",
    "file": "lab15-hashmap/Ex4_Balances.java",
    "test": "tests/lab15-hashmap/Ex4_Balances_Test.java"
   },
   {
    "id": "L15E5",
    "n": 5,
    "level": "Boss",
    "title": "Boss: clicks per domain (Karat classic)",
    "task": "Each line is \"count,domain\", e.g. \"900,mail.yahoo.com\". A click counts for the domain AND every parent:\nmail.yahoo.com, yahoo.com and com. Return the totals in a TreeMap.",
    "hint": "Start with the full domain, then keep cutting before the next dot: d = d.substring(d.indexOf('.') + 1)",
    "file": "lab15-hashmap/Ex5_DomainClicks.java",
    "test": "tests/lab15-hashmap/Ex5_DomainClicks_Test.java"
   }
  ]
 },
 "16": {
  "folder": "lab16-sets",
  "title": "Sets",
  "exercises": [
   {
    "id": "L16E1",
    "n": 1,
    "level": "Warm-up",
    "title": "How many different ones?",
    "task": "countUnique(items) returns how many DIFFERENT items there are. [\"a\",\"b\",\"a\",\"c\",\"b\"] -> 3.",
    "hint": "A HashSet keeps only one copy of each item: new HashSet<>(items).size()",
    "file": "lab16-sets/Ex1_CountUnique.java",
    "test": "tests/lab16-sets/Ex1_CountUnique_Test.java"
   },
   {
    "id": "L16E2",
    "n": 2,
    "level": "Easy",
    "title": "Spot the first repeat",
    "task": "firstDuplicate(items) returns the first item that shows up a second time, or null if none do.\n[\"tea\",\"coffee\",\"juice\",\"coffee\",\"tea\"] -> \"coffee\"",
    "hint": "seen.add(x) returns false when x was already in the set. That's your signal.",
    "file": "lab16-sets/Ex2_FirstDuplicate.java",
    "test": "tests/lab16-sets/Ex2_FirstDuplicate_Test.java"
   },
   {
    "id": "L16E3",
    "n": 3,
    "level": "Medium",
    "title": "Set math: both, either, only",
    "task": "Return TreeSets (sorted). Don't change a or b: copy first.\nboth(a, b) = in a AND b.  either(a, b) = in a OR b.  onlyInA(a, b) = in a but NOT b.",
    "hint": "Set<Integer> out = new TreeSet<>(a);  then out.retainAll(b) / out.addAll(b) / out.removeAll(b)",
    "file": "lab16-sets/Ex3_SetMath.java",
    "test": "tests/lab16-sets/Ex3_SetMath_Test.java"
   },
   {
    "id": "L16E4",
    "n": 4,
    "level": "Challenge",
    "title": "Pick the right Set",
    "task": "uniqueInOrder(items): each item once, in FIRST-SEEN order  -> use a LinkedHashSet.\nsortedUnique(items): each item once, SORTED                  -> use a TreeSet.\nBoth return a List.",
    "hint": "",
    "file": "lab16-sets/Ex4_WhichSet.java",
    "test": "tests/lab16-sets/Ex4_WhichSet_Test.java"
   },
   {
    "id": "L16E5",
    "n": 5,
    "level": "Boss",
    "title": "Boss: badge log (Karat classic)",
    "task": "records[i] = {name, \"enter\" or \"exit\"}, in time order. Everyone starts outside.\nReturn two SORTED lists:\n  [0] people who entered without exiting (entered while already inside, or still inside at the end)\n  [1] people who exited without entering (exited while outside)",
    "hint": "Set<String> inside. inside.add(name) returns false if they were already in; inside.remove(name) returns false if they weren't.",
    "file": "lab16-sets/Ex5_BadgeLog.java",
    "test": "tests/lab16-sets/Ex5_BadgeLog_Test.java"
   }
  ]
 },
 "17": {
  "folder": "lab17-sorting-and-comparators",
  "title": "Sorting & Comparators",
  "exercises": [
   {
    "id": "L17E1",
    "n": 1,
    "level": "Warm-up",
    "title": "Sort biggest first",
    "task": "sortedDesc(nums) returns a NEW list sorted from biggest to smallest. Don't change nums.",
    "hint": "List<Integer> out = new ArrayList<>(nums);  out.sort(Comparator.reverseOrder());",
    "file": "lab17-sorting-and-comparators/Ex1_SortDescending.java",
    "test": "tests/lab17-sorting-and-comparators/Ex1_SortDescending_Test.java"
   },
   {
    "id": "L17E2",
    "n": 2,
    "level": "Easy",
    "title": "Sort by length, then A-Z",
    "task": "byLength(words) returns a new list sorted shortest first; words of the same length go alphabetically.",
    "hint": "Comparator.comparing(String::length).thenComparing(Comparator.naturalOrder())",
    "file": "lab17-sorting-and-comparators/Ex2_SortByLength.java",
    "test": "tests/lab17-sorting-and-comparators/Ex2_SortByLength_Test.java"
   },
   {
    "id": "L17E3",
    "n": 3,
    "level": "Medium",
    "title": "Comparable: teach a class how to sort itself",
    "task": "Student implements Comparable<Student>. compareTo puts HIGHER marks first; equal marks go by name A-Z.\nranking(students) sorts a copy and returns just the names.",
    "hint": "compareTo returns negative if this comes first, positive if other comes first, 0 if equal. Integer.compare(other.marks, this.marks) gives \"higher first\".",
    "file": "lab17-sorting-and-comparators/Ex3_ComparableStudent.java",
    "test": "tests/lab17-sorting-and-comparators/Ex3_ComparableStudent_Test.java"
   },
   {
    "id": "L17E4",
    "n": 4,
    "level": "Challenge",
    "title": "Top N by count",
    "task": "topN(counts, n) returns the n keys with the biggest counts; ties alphabetically. If n is more than\nthe number of keys, return them all.",
    "hint": "Sort a list of the keys with a comparator that looks up counts.get(key). Then subList(0, Math.min(n, size)).",
    "file": "lab17-sorting-and-comparators/Ex4_TopN.java",
    "test": "tests/lab17-sorting-and-comparators/Ex4_TopN_Test.java"
   },
   {
    "id": "L17E5",
    "n": 5,
    "level": "Boss",
    "title": "Boss: leaderboard",
    "task": "Each line is \"player,points\". A player can appear many times; add up their points.\nleaderboard(lines) returns lines like \"1. Ana (250)\", highest total first, ties by name A-Z.",
    "hint": "First a Map (merge) for the totals, then sort the entries, then number them.",
    "file": "lab17-sorting-and-comparators/Ex5_Leaderboard.java",
    "test": "tests/lab17-sorting-and-comparators/Ex5_Leaderboard_Test.java"
   }
  ]
 },
 "18": {
  "folder": "lab18-generics-and-records",
  "title": "Generics & Records",
  "exercises": [
   {
    "id": "L18E1",
    "n": 1,
    "level": "Warm-up",
    "title": "A box for any type",
    "task": "Box<T> holds one value of ANY type T. Finish get() and isEmpty() (true when the value is null).\nnew Box<>(\"tea\").get() -> \"tea\";   new Box<Integer>(null).isEmpty() -> true",
    "hint": "",
    "file": "lab18-generics-and-records/Ex1_GenericBox.java",
    "test": "tests/lab18-generics-and-records/Ex1_GenericBox_Test.java"
   },
   {
    "id": "L18E2",
    "n": 2,
    "level": "Easy",
    "title": "Records: data classes in one line",
    "task": "Pair is a generic record. A record gets its constructor, first(), second(), equals, hashCode and toString for free.\nAdd swap(), which returns a new Pair with the two values swapped.\nnew Pair<>(\"a\", 1).swap() -> Pair[first=1, second=a]",
    "hint": "",
    "file": "lab18-generics-and-records/Ex2_PairRecord.java",
    "test": "tests/lab18-generics-and-records/Ex2_PairRecord_Test.java"
   },
   {
    "id": "L18E3",
    "n": 3,
    "level": "Medium",
    "title": "A generic method",
    "task": "maxOf(items) returns the largest item of ANY comparable type (numbers, Strings, ...), or null if the list is empty.\n<T extends Comparable<T>> means \"T must know how to compareTo another T\".",
    "hint": "",
    "file": "lab18-generics-and-records/Ex3_GenericMax.java",
    "test": "tests/lab18-generics-and-records/Ex3_GenericMax_Test.java"
   },
   {
    "id": "L18E4",
    "n": 4,
    "level": "Challenge",
    "title": "A record that checks its data",
    "task": "Txn(account, cents) is a record. Add a COMPACT constructor that throws IllegalArgumentException:\n  \"account is required\" if account is null or blank;   \"amount can't be 0\" if cents == 0.\nAlso add isCredit(): true when cents > 0.",
    "hint": "record Txn(String account, long cents) { Txn { if (...) throw ...; } }",
    "file": "lab18-generics-and-records/Ex4_RecordValidation.java",
    "test": "tests/lab18-generics-and-records/Ex4_RecordValidation_Test.java"
   },
   {
    "id": "L18E5",
    "n": 5,
    "level": "Boss",
    "title": "Boss: a reusable generic counter",
    "task": "Counter<T> counts things of any comparable type T.\n  add(item) counts one more;   count(item) returns how many (0 if never added);\n  mostCommon(n) returns the n most common items, ties in natural order (A-Z, 1-9).",
    "hint": "",
    "file": "lab18-generics-and-records/Ex5_GenericCounter.java",
    "test": "tests/lab18-generics-and-records/Ex5_GenericCounter_Test.java"
   }
  ]
 },
 "19": {
  "folder": "lab19-lambdas-and-streams",
  "title": "Lambdas & Streams",
  "exercises": [
   {
    "id": "L19E1",
    "n": 1,
    "level": "Warm-up",
    "title": "Your first lambdas",
    "task": "Return lambdas:\n  doubler()  -> x -> x * 2                     (a Function from Integer to Integer)\n  isLong()   -> true when a String has more than 5 characters   (a Predicate)\n  adder()    -> adds two Integers               (a BinaryOperator)",
    "hint": "A lambda is a tiny method with no name: (parameters) -> result",
    "file": "lab19-lambdas-and-streams/Ex1_LambdaBasics.java",
    "test": "tests/lab19-lambdas-and-streams/Ex1_LambdaBasics_Test.java"
   },
   {
    "id": "L19E2",
    "n": 2,
    "level": "Easy",
    "title": "filter, map, collect",
    "task": "shout(words) keeps words longer than 3 letters, makes them UPPER CASE, and returns them as a list.",
    "hint": "words.stream().filter(...).map(String::toUpperCase).toList()",
    "file": "lab19-lambdas-and-streams/Ex2_FilterMap.java",
    "test": "tests/lab19-lambdas-and-streams/Ex2_FilterMap_Test.java"
   },
   {
    "id": "L19E3",
    "n": 3,
    "level": "Medium",
    "title": "Number streams: sum and average",
    "task": "sumOfSquaresOfOdds([1,2,3,4,5]) -> 1 + 9 + 25 = 35.\naverage(nums) returns the average, or 0.0 for an empty list.",
    "hint": "nums.stream().mapToInt(Integer::intValue) gives an IntStream with sum() and average() (an OptionalDouble).",
    "file": "lab19-lambdas-and-streams/Ex3_NumberStreams.java",
    "test": "tests/lab19-lambdas-and-streams/Ex3_NumberStreams_Test.java"
   },
   {
    "id": "L19E4",
    "n": 4,
    "level": "Challenge",
    "title": "groupingBy: count per group",
    "task": "countPositiveByProduct(accounts) counts accounts with balance > 0 for each product, sorted by product.\n(This is a real Karat quick-fire question.)",
    "hint": ".filter(...).collect(Collectors.groupingBy(Account::product, TreeMap::new, Collectors.counting()))",
    "file": "lab19-lambdas-and-streams/Ex4_GroupingBy.java",
    "test": "tests/lab19-lambdas-and-streams/Ex4_GroupingBy_Test.java"
   },
   {
    "id": "L19E5",
    "n": 5,
    "level": "Boss",
    "title": "Boss: a full stream pipeline",
    "task": "Lines are \"date,account,amount\". Only deposits count (amount > 0).\ntopDepositors(lines, n) returns the n accounts with the biggest deposit totals as \"ACCOUNT=total\",\nbiggest first, ties by account A-Z. Do it with streams.",
    "hint": "map each line to its parts, filter, groupingBy(account, summingLong(amount)), then stream the entrySet and sort.",
    "file": "lab19-lambdas-and-streams/Ex5_TopDepositors.java",
    "test": "tests/lab19-lambdas-and-streams/Ex5_TopDepositors_Test.java"
   }
  ]
 },
 "20": {
  "folder": "lab20-concurrency",
  "title": "Threads & Concurrency",
  "exercises": [
   {
    "id": "L20E1",
    "n": 1,
    "level": "Warm-up",
    "title": "Start a thread and wait for it",
    "task": "runInThread() starts a new Thread that stores its own name into the result array, waits for it with join(),\nand returns what it stored. Name the thread \"helper\", so the answer is \"helper\".",
    "hint": "Thread t = new Thread(() -> result[0] = Thread.currentThread().getName(), \"helper\");  t.start();  t.join();",
    "file": "lab20-concurrency/Ex1_StartAThread.java",
    "test": "tests/lab20-concurrency/Ex1_StartAThread_Test.java"
   },
   {
    "id": "L20E2",
    "n": 2,
    "level": "Easy",
    "title": "Fix a race with AtomicInteger",
    "task": "safeCount(threads, perThread) starts that many threads; each adds 1 to a shared counter perThread times.\nIt must ALWAYS return threads * perThread. A plain int++ loses updates when threads race.",
    "hint": "AtomicInteger counter = new AtomicInteger();  counter.incrementAndGet();  join every thread before reading it.",
    "file": "lab20-concurrency/Ex2_AtomicCounter.java",
    "test": "tests/lab20-concurrency/Ex2_AtomicCounter_Test.java"
   },
   {
    "id": "L20E3",
    "n": 3,
    "level": "Medium",
    "title": "synchronized: one thread at a time",
    "task": "Wallet.add(amount) is called by 8 threads at once. Make it add to balance safely with synchronized.\n(Without synchronized the total sometimes comes out short. Try it and see!)",
    "hint": "synchronized void add(long amount) { balance += amount; }",
    "file": "lab20-concurrency/Ex3_SynchronizedWallet.java",
    "test": "tests/lab20-concurrency/Ex3_SynchronizedWallet_Test.java"
   },
   {
    "id": "L20E4",
    "n": 4,
    "level": "Challenge",
    "title": "ExecutorService: let a pool do the work",
    "task": "parallelSum(chunks) adds up every number. Submit one Callable per chunk to a fixed thread pool,\nthen add up the Futures' results. Always shut the pool down.",
    "hint": "ExecutorService pool = Executors.newFixedThreadPool(4);  Future<Long> f = pool.submit(() -> ...);  f.get()",
    "file": "lab20-concurrency/Ex4_ExecutorSum.java",
    "test": "tests/lab20-concurrency/Ex4_ExecutorSum_Test.java"
   },
   {
    "id": "L20E5",
    "n": 5,
    "level": "Boss",
    "title": "Boss: count words across documents in parallel",
    "task": "countWords(docs) counts every word (lowercased, split on spaces) across all documents.\nUse an ExecutorService with one task per document, all writing into ONE ConcurrentHashMap with merge().\nWait for every task, then return the result as a TreeMap.",
    "hint": "pool.invokeAll(tasks) runs a list of Callables and waits for all of them.",
    "file": "lab20-concurrency/Ex5_ParallelWordCount.java",
    "test": "tests/lab20-concurrency/Ex5_ParallelWordCount_Test.java"
   }
  ]
 }
};
