#!/usr/bin/env python3
"""Builds the 100 exercise files from the answer-key sources in tools/src/.

    python tools/build.py           write lab folders, solutions/ and exercises.js
    python tools/build.py --test    also run every solution (must PASS) and every
                                    exercise (must compile and not PASS yet)

Source format (tools/src/labNN.txt): one or more files, each starting with a line
"=== ClassName". Inside a file, the answer goes between "//>>" and "//<<"; whatever
follows "//<<" on that line is the placeholder the exercise gets (e.g. "return 0;").
Each file defines "static void tests()" as its last method. The build moves tests() out
into tests/labNN-topic/ExN_Name_Test.java (a class that extends the exercise, plus the
checker), so the file Sudha edits holds only the task and the code to fill in.
"""
import json
import pathlib
import re
import subprocess
import sys

sys.path.insert(0, str(pathlib.Path(__file__).resolve().parent.parent))
from check import compile_and_run  # noqa: E402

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

TEST = '''// The checks for {path}. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py {spec}
{imports}public class {cls}_Test extends {cls} {{

{tests}
    // ------------------------------------------------------------------ checker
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


def split_tests(body):
    """(exercise code without tests(), the tests() method)."""
    lines = body.rstrip().splitlines()
    start = next(i for i, l in enumerate(lines) if l.startswith("    static void tests()"))
    end = next(i for i in range(start + 1, len(lines)) if lines[i] == "    }")
    assert [l for l in lines[end + 1:] if l.strip()] == ["}"], "tests() must be the class's last method"
    code = lines[:start]
    while code and not code[-1].strip():
        code.pop()
    return "\n".join(code + ["}"]) + "\n", "\n".join(lines[start:end + 1]) + "\n"


def finish(code, ex_id, title):
    """The exercise (or solution) file: a short header, then the code."""
    lines = code.splitlines()
    head = []
    i = 0
    while i < len(lines) and lines[i].startswith("//"):
        if not lines[i].startswith("// TITLE:"):
            head.append(lines[i])
        i += 1
    lab, ex = int(ex_id[1:3]), int(ex_id[4])
    level = LEVELS[ex - 1]
    name = title if title.lower().startswith(level.lower() + ":") else f"{level} · {title}"
    top = [f"// Lab {lab:02d} · Exercise {ex} of 5 · {name}", "//"] + head + [
        "//",
        f"// Check it:  python check.py {lab}.{ex}      (from the java-hands-on folder)",
    ]
    return "\n".join(top + lines[i:]) + "\n"


def test_file(code, tests, cls, ex_id, title, path):
    lab, ex = int(ex_id[1:3]), int(ex_id[4])
    imports = "".join(l + "\n" for l in code.splitlines() if l.startswith("import "))
    return TEST.format(path=path, spec=f"{lab}.{ex}", imports=imports, cls=cls, tests=tests, id=ex_id,
                       title=title.replace('"', '\\"'))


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
            test_path = f"tests/{folder}/{cls}_Test.java"
            code, tests = split_tests(body)
            out = {
                ROOT / run_path: finish(strip_answers(code), ex_id, title),
                ROOT / "solutions" / run_path: finish(keep_answers(code), ex_id, title),
                ROOT / test_path: test_file(code, tests, cls, ex_id, title, run_path),
            }
            for path, text in out.items():
                path.parent.mkdir(parents=True, exist_ok=True)
                path.write_text(text, encoding="utf-8", newline="\n")
            entry["exercises"].append({
                "id": ex_id, "n": ex, "level": LEVELS[ex - 1], "title": title,
                "task": task, "hint": hint, "file": run_path, "test": test_path,
            })
    js = "// Written by tools/build.py from tools/src/. Don't edit by hand.\nwindow.EXERCISES = " + \
        json.dumps(catalog, indent=1, ensure_ascii=False) + ";\n"
    (ROOT / "exercises.js").write_text(js, encoding="utf-8", newline="\n")
    return catalog


def run(path, test_path):
    out = compile_and_run(path, ROOT / test_path)
    m = re.search(r"^RESULT (\S+) (PASS|FAIL) (\d+)/(\d+)", out, re.M)
    return (m.group(2) if m else "ERROR"), out


def test(catalog, only=None):
    bad = 0
    for num, entry in catalog.items():
        if only and num not in only:
            continue
        for e in entry["exercises"]:
            sol, out1 = run(ROOT / "solutions" / e["file"], e["test"])
            stu, out2 = run(ROOT / e["file"], e["test"])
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
