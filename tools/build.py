#!/usr/bin/env python3
"""Builds the 100 exercise files from the answer-key sources in tools/src/.

    python tools/build.py           write lab folders, solutions/ and exercises.js
    python tools/build.py --test    also run every solution (must PASS) and every
                                    exercise (must compile and not PASS yet)

Source format (tools/src/labNN.txt): one or more files, each starting with a line
"=== ClassName". Inside a file, the answer goes between "//>>" and "//<<"; whatever
follows "//<<" on that line is the placeholder the exercise gets (e.g. "return 0;").
Each file defines "static void tests()"; the checker and main() are added here.
"""
import json
import pathlib
import re
import subprocess
import sys

ROOT = pathlib.Path(__file__).resolve().parent.parent
SRC = ROOT / "tools" / "src"

# number, folder slug, title (the page shows the rest of the lesson from labs.js)
LABS = [
    (1, "hello-java", "Hello, Java!"),
    (2, "variables-and-types", "Variables & Types"),
    (3, "operators-and-math", "Operators & Math"),
    (4, "decisions", "Decisions: if & switch"),
    (5, "loops", "Loops"),
    (6, "arrays", "Arrays"),
    (7, "strings", "Strings & StringBuilder"),
    (8, "methods-and-recursion", "Methods & Recursion"),
    (9, "classes-and-objects", "Classes & Objects"),
    (10, "encapsulation-and-static", "Encapsulation & static"),
    (11, "inheritance-and-polymorphism", "Inheritance & Polymorphism"),
    (12, "interfaces-and-abstract", "Interfaces & Abstract Classes"),
    (13, "exceptions", "Exceptions"),
    (14, "arraylist", "ArrayList"),
    (15, "hashmap", "HashMap"),
    (16, "sets", "Sets"),
    (17, "sorting-and-comparators", "Sorting & Comparators"),
    (18, "generics-and-records", "Generics & Records"),
    (19, "lambdas-and-streams", "Lambdas & Streams"),
    (20, "concurrency", "Threads & Concurrency"),
]
LEVELS = ["Warm-up", "Easy", "Medium", "Challenge", "Boss"]

CHECKER = '''
    // ============================ checker: don't edit below this line ============================
    static final String ID = "{id}";
    static int passed = 0, failed = 0;

    static void check(String what, Object got, Object want) {{
        String g = String.valueOf(got), w = String.valueOf(want);
        if (g.equals(w)) {{
            passed++;
            System.out.println("  PASS  " + what);
        }} else {{
            failed++;
            System.out.println("  FAIL  " + what);
            System.out.println("          expected: " + w.replace("\\n", "\\n                    "));
            System.out.println("          got:      " + g.replace("\\n", "\\n                    "));
        }}
    }}

    /** Runs the code and returns what it printed. */
    static String captureOut(Runnable r) {{
        java.io.PrintStream old = System.out;
        java.io.ByteArrayOutputStream buf = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(buf, true));
        try {{ r.run(); }} finally {{ System.setOut(old); }}
        return buf.toString().replace("\\r\\n", "\\n");
    }}

    /** Runs the code and returns its value, or "ExceptionName: message" if it threw. */
    static String outcome(java.util.concurrent.Callable<?> c) {{
        try {{ return String.valueOf(c.call()); }}
        catch (Exception e) {{ return e.getClass().getSimpleName() + ": " + e.getMessage(); }}
    }}

    public static void main(String[] args) {{
        System.out.println("{id}  {title}");
        try {{
            tests();
        }} catch (Throwable t) {{
            failed++;
            System.out.println("  CRASH " + t);
        }}
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT {id} " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }}
}}
'''


def parse(text):
    """Split a source file into (class name, body) pairs."""
    parts = re.split(r"^=== (\w+)\s*$", text, flags=re.M)
    return [(parts[i], parts[i + 1].strip("\n") + "\n") for i in range(1, len(parts), 2)]


def strip_answers(body):
    out, inside = [], False
    for line in body.splitlines():
        s = line.strip()
        if s == "//>>":
            inside = True
            indent = line[: len(line) - len(line.lstrip())]
            out.append(indent + "// TODO: write your code here")
        elif s.startswith("//<<"):
            inside = False
            stub = s[4:].strip()
            if stub:
                out.append(indent + stub)
        elif not inside:
            out.append(line)
    assert not inside, "unclosed //>> block"
    return "\n".join(out) + "\n"


def keep_answers(body):
    return "\n".join(l for l in body.splitlines() if l.strip() not in ("//>>",) and not l.strip().startswith("//<<")) + "\n"


def finish(body, ex_id, title, run_path):
    lines = body.rstrip().splitlines()
    assert lines[-1].strip() == "}", "file must end with the class's closing brace"
    # header: insert lab/level line on top and RUN line after the comment block
    head = []
    i = 0
    while i < len(lines) and lines[i].startswith("//"):
        head.append(lines[i])
        i += 1
    rest = lines[i:-1]
    lab, ex = int(ex_id[1:3]), int(ex_id[4])
    top = [f"// Lab {lab:02d} · Exercise {ex} of 5 · {LEVELS[ex - 1]}"] + head + [
        f"// RUN:  java {run_path}      (from the java-hands-on folder)",
        "// Or:   python check.py " + f"{lab}.{ex}" + "   (runs it and records your progress)",
    ]
    checker = CHECKER.format(id=ex_id, title=title.replace('"', '\\"'))
    return "\n".join(top + rest) + "\n" + checker


def header_info(body):
    title, task, hints = "", [], []
    for line in body.splitlines():
        if not line.startswith("//"):
            break
        m = re.match(r"//\s*(TITLE|TASK|HINT):\s?(.*)", line)
        if not m:
            continue
        k, v = m.groups()
        if k == "TITLE":
            title = v.strip()
        elif k == "TASK":
            task.append(v)
        else:
            hints.append(v.strip())
    return title, "\n".join(task), " ".join(hints)


def build():
    catalog = {}
    for num, slug, lab_title in LABS:
        src = SRC / f"lab{num:02d}.txt"
        folder = f"lab{num:02d}-{slug}"
        entry = {"folder": folder, "title": lab_title, "exercises": []}
        catalog[num] = entry
        if not src.exists():
            continue
        files = parse(src.read_text(encoding="utf-8"))
        assert len(files) == 5, f"{src.name}: expected 5 exercises, found {len(files)}"
        for ex, (cls, body) in enumerate(files, 1):
            assert cls.startswith(f"Ex{ex}_"), f"{src.name}: exercise {ex} is named {cls}"
            assert f"public class {cls} " in body, f"{cls}: class name doesn't match"
            ex_id = f"L{num:02d}E{ex}"
            title, task, hint = header_info(body)
            run_path = f"{folder}/{cls}.java"
            student = finish(strip_answers(body), ex_id, title, run_path)
            answer = finish(keep_answers(body), ex_id, title, f"solutions/{run_path}")
            for base, text in ((ROOT / folder, student), (ROOT / "solutions" / folder, answer)):
                base.mkdir(parents=True, exist_ok=True)
                (base / f"{cls}.java").write_text(text, encoding="utf-8", newline="\n")
            entry["exercises"].append({
                "id": ex_id, "n": ex, "level": LEVELS[ex - 1], "title": title,
                "task": task, "hint": hint, "file": run_path,
            })
    js = "// Written by tools/build.py from tools/src/. Don't edit by hand.\nwindow.EXERCISES = " + \
        json.dumps(catalog, indent=1, ensure_ascii=False) + ";\n"
    (ROOT / "exercises.js").write_text(js, encoding="utf-8", newline="\n")
    return catalog


def run(path):
    p = subprocess.run(["java", str(path)], capture_output=True, text=True, cwd=ROOT, timeout=120)
    m = re.search(r"^RESULT (\S+) (PASS|FAIL) (\d+)/(\d+)", p.stdout, re.M)
    return (m.group(2) if m else "ERROR"), p.stdout + p.stderr


def test(catalog, only=None):
    bad = 0
    for num, entry in catalog.items():
        if only and num not in only:
            continue
        for e in entry["exercises"]:
            sol, out1 = run(ROOT / "solutions" / e["file"])
            stu, out2 = run(ROOT / e["file"])
            ok = sol == "PASS" and stu == "FAIL"
            print(f"{e['id']}  solution {sol:5}  exercise {stu:5}  {'ok' if ok else '<-- PROBLEM'}")
            if not ok:
                bad += 1
                print(out1 if sol != "PASS" else out2)
    print("ALL GOOD" if not bad else f"{bad} problem(s)")
    return bad


if __name__ == "__main__":
    cat = build()
    n = sum(len(e["exercises"]) for e in cat.values())
    print(f"built {n} exercises")
    if "--test" in sys.argv:
        only = {int(a) for a in sys.argv[2:] if a.isdigit()}
        sys.exit(1 if test(cat, only) else 0)
