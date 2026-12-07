# Java Hands-On Labs ☕

20 labs, from "Hello, Java!" to threads. Each lab has a short comic, the big idea, the simplest example,
and **5 practice exercises in order: Warm-up → Easy → Medium → Challenge → Boss**. That makes 100 small
programs, each with built-in checks that print PASS or FAIL.

Open **`index.html`** in a browser. Click a tile to open its lesson. The progress bar shows what's done and what's left.
Progress is saved to the Google Sheet tracker (or, before the sheet is connected, in your browser).

## On the phone

The page is online at **<https://sudharayarao.dev/java-hands-on/>** (GitHub Pages, repo `sudharayarao/java-hands-on`).
The public copy doesn't include the Sheet URL, so on each new phone or browser, open this link **once**.
It saves the URL in that browser, and progress then syncs with the same Sheet:

```
https://sudharayarao.dev/java-hands-on/?api=<the Apps Script /exec URL>
```

(If you set an `ACCESS_KEY`, add `&key=<passphrase>`.) Read the lessons and tick exercises on the phone; write and run the code on the laptop.

After changing anything here, publish it again with `python tools/publish.py`. It copies this folder to the
public repo, leaving out `progress.json` and the Sheet URL.

## How to do an exercise

1. Open a tile, read the comic and the example, then go to **5 · Practice**.
2. Open the exercise file, e.g. `lab01-hello-java/Ex1_SayHello.java`, and replace the `// TODO` with your code.
3. In this folder, run:
   ```
   python check.py 1.1
   ```
   When every check prints PASS, the exercise is ticked in `progress.json` and in the Google Sheet.
   (`java lab01-hello-java/Ex1_SayHello.java` just runs it, without recording anything.)
4. Stuck for 20 minutes? The answer is in `solutions/` under the same path.

## Commands

```
python check.py              progress, and what to do next
python check.py next         run the next unfinished exercise
python check.py 7            run all 5 exercises of lab 7
python check.py 7.3          run lab 7, exercise 3
python check.py done 7.3     tick by hand (undo 7.3 to untick)
python check.py sync         push local progress to the sheet and pull the sheet's progress back
python check.py connect URL [PASSPHRASE]   save the Apps Script URL in config.js
```

Needs Java 17+ and Python 3. No build tool, no project setup.

## The 20 labs

| Stage | Labs |
|---|---|
| 1 · First Steps | 01 Hello, Java! · 02 Variables & Types · 03 Operators & Math · 04 Decisions · 05 Loops |
| 2 · Building Blocks | 06 Arrays · 07 Strings & StringBuilder · 08 Methods & Recursion |
| 3 · Thinking in Objects | 09 Classes & Objects · 10 Encapsulation & static · 11 Inheritance & Polymorphism · 12 Interfaces & Abstract Classes · 13 Exceptions |
| 4 · Collections | 14 ArrayList · 15 HashMap · 16 Sets · 17 Sorting & Comparators |
| 5 · Modern & Pro Java | 18 Generics & Records · 19 Lambdas & Streams · 20 Threads & Concurrency |

Several Boss exercises are real Karat problems (buildable word, domain clicks, badge log, the bad-lines feed),
and they link back to the drills in `../lessons`.

## Connect the Google Sheet tracker (once)

The tracker sheet is **java-tracker**:
<https://docs.google.com/spreadsheets/d/1JXEdRfuIWZ0tC9Z741y3Uns8OmCxSlsrr_QNKuZHulE/edit>.
It already has the **Progress** tab (one row per exercise) and the **Dashboard** tab (overall bar, per-lab bars, up next).

1. In the sheet: **Extensions → Apps Script**. Delete the default code, paste in `apps-script/Code.gs`, and save.
2. Pick **setup** in the function menu and click **Run**. Allow the permissions. (Safe to run again: it never deletes progress.)
3. **Deploy → New deployment → Web app**. Execute as: **Me**. Who has access: **Anyone**. Copy the `/exec` URL.
4. Connect both sides:
   - the page: click **⚙ Connect sheet** and paste the URL
   - check.py: `python check.py connect <URL>` (writes `config.js`, which the page also reads)
5. Optional passphrase: in Apps Script, **Project Settings → Script properties**, add `ACCESS_KEY`.
   Then give the same passphrase in step 4.

After you change `Code.gs`: **Deploy → Manage deployments → Edit → Version: New version → Deploy**.

You can also edit the sheet by hand: set Status to `Done` or `Not started`. The page picks it up the next time it loads.

## Layout

```
index.html            the tiles, lessons and progress bar
labs.js               lesson content: comic, big idea, example, tips
exercises.js          the exercise list (written by tools/build.py)
config.js             the sheet URL and passphrase (written by check.py connect)
check.py              runs exercises, records progress, syncs the sheet
progress.json         your progress (commit it)
labNN-topic/          the exercises you edit
solutions/            the answer key
apps-script/Code.gs   the Google Sheet backend
tools/                build.py and the answer-key sources (tools/src/labNN.txt)
```

### Changing an exercise

Edit `tools/src/labNN.txt` (answers go between `//>>` and `//<<`), then run `python tools/build.py --test`.
It rebuilds the exercises and solutions, checks that every solution passes and that every blank exercise
compiles and fails. **It overwrites the `labNN-*` files**, so commit your own work first.
