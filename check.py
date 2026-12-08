#!/usr/bin/env python3
"""Java Hands-On Labs: run your exercises, record what passes, sync it to the Google Sheet.

    python check.py              show progress and what to do next
    python check.py next         run the next unfinished exercise
    python check.py 3            run all 5 exercises of lab 3
    python check.py 3.2          run lab 3, exercise 2
    python check.py all          run every exercise (slow: about 100 Java runs)
    python check.py done 3.2     tick an exercise by hand      (undo 3.2 to untick)
    python check.py sync         push local progress to the sheet and pull the sheet's back
    python check.py connect URL [KEY]   save the Apps Script /exec URL (and passphrase) in config.js

Your exercise file holds only your code. Its checks are in tests/ (same folder name, ExN_Name_Test.java):
check.py compiles the two together and runs the checks. An exercise is ticked when every check prints PASS. Progress is kept in progress.json
and, when connected, in the Google Sheet (the labs page reads the sheet).
"""
import datetime
import json
import pathlib
import re
import subprocess
import sys
import tempfile
import urllib.parse
import urllib.request

ROOT = pathlib.Path(__file__).resolve().parent
PROGRESS = ROOT / "progress.json"
CONFIG = ROOT / "config.js"


def catalog():
    text = (ROOT / "exercises.js").read_text(encoding="utf-8")
    data = json.loads(text[text.index("{"): text.rindex("}") + 1])
    return {int(k): v for k, v in data.items()}


def all_exercises(cat):
    for num in sorted(cat):
        for e in cat[num]["exercises"]:
            yield num, e


def load():
    if PROGRESS.exists():
        return json.loads(PROGRESS.read_text(encoding="utf-8"))
    return {"done": {}}


def save(p):
    p["done"] = dict(sorted(p["done"].items()))
    PROGRESS.write_text(json.dumps(p, indent=2) + "\n", encoding="utf-8")


def config():
    if not CONFIG.exists():
        return "", ""
    t = CONFIG.read_text(encoding="utf-8")
    api = re.search(r"api:\s*'([^']*)'", t)
    key = re.search(r"key:\s*'([^']*)'", t)
    return (api.group(1) if api else ""), (key.group(1) if key else "")


def write_config(api, key):
    CONFIG.write_text(
        "// The Google Sheet tracker: the Apps Script web app's /exec URL and optional passphrase.\n"
        "// Written by `python check.py connect URL [KEY]`; the labs page and check.py both read it.\n"
        f"window.TRACKER = {{ api: '{api}', key: '{key}' }};\n", encoding="utf-8")


def bar(done, total, width=30):
    filled = round(width * done / total) if total else 0
    return "[" + "#" * filled + "-" * (width - filled) + "]"


# ---------------------------------------------------------------- sheet

def sheet_call(items=None):
    api, key = config()
    if not api:
        return None
    try:
        if items is None:
            url = api + ("&" if "?" in api else "?") + "action=getData&key=" + urllib.parse.quote(key)
            req = urllib.request.Request(url)
        else:
            body = json.dumps({"action": "set", "items": items, "key": key, "source": "check.py"}).encode()
            req = urllib.request.Request(api, data=body, headers={"Content-Type": "text/plain;charset=utf-8"})
        with urllib.request.urlopen(req, timeout=30) as r:
            out = json.loads(r.read().decode("utf-8"))
        if not out.get("success"):
            print(f"  (sheet said: {out.get('error')})")
            return None
        return out
    except Exception as e:  # offline, wrong URL, ...: local progress still counts
        print(f"  (couldn't reach the sheet: {e})")
        return None


def item(cat, ex_id, done):
    num = int(ex_id[1:3])
    e = next(x for x in cat[num]["exercises"] if x["id"] == ex_id)
    return {"id": ex_id, "done": done, "topic": cat[num]["title"], "title": e["title"],
            "level": e["level"], "file": e["file"]}


def push(cat, ids, done=True):
    if ids and sheet_call([item(cat, i, done) for i in ids]) is not None:
        print(f"  Sheet updated ({len(ids)} exercise{'s' if len(ids) != 1 else ''}).")


# ---------------------------------------------------------------- commands

def status(cat, p):
    items = list(all_exercises(cat))
    done = sum(1 for _, e in items if e["id"] in p["done"])
    total = len(items)
    print(f"\nJava Hands-On Labs: {done} of {total} exercises done ({round(100 * done / total)}%)  {bar(done, total)}\n")
    for num in sorted(cat):
        exs = cat[num]["exercises"]
        d = sum(1 for e in exs if e["id"] in p["done"])
        marks = "".join("#" if e["id"] in p["done"] else "." for e in exs)
        print(f"  Lab {num:02d}  {marks}  {cat[num]['title']}{'  ✓' if d == len(exs) else ''}")
    nxt = next((e for _, e in items if e["id"] not in p["done"]), None)
    if nxt:
        print(f"\nNext: {nxt['id']} {nxt['title']}\n  open   {nxt['file']}\n  check  python check.py {int(nxt['id'][1:3])}.{nxt['id'][4]}")
    else:
        print("\nAll 100 done. You're Java-ready! 🎉")


def compile_and_run(exercise, test):
    """Compile an exercise file with its test file and run the test. Returns everything printed."""
    exercise, test = pathlib.Path(exercise), pathlib.Path(test)
    shown = lambda f: str(f.relative_to(ROOT)) if f.is_relative_to(ROOT) else str(f)
    with tempfile.TemporaryDirectory() as out:
        c = subprocess.run(["javac", "-encoding", "UTF-8", "-nowarn", "-d", out, shown(exercise), shown(test)],
                           capture_output=True, text=True, cwd=ROOT, timeout=180)
        if c.returncode != 0:
            msg = (c.stdout + c.stderr).rstrip()
            if "_Test.java" in msg:
                msg += ("\n  (the checks couldn't use your code: don't rename the class or the methods,"
                        " and keep their parameters as they were)")
            return msg
        r = subprocess.run(["java", "-cp", out, test.stem], capture_output=True, text=True, cwd=ROOT, timeout=180)
        return (r.stdout + r.stderr).rstrip()


def run_one(e):
    out = compile_and_run(ROOT / e["file"], ROOT / e["test"])
    m = re.search(r"^RESULT \S+ (PASS|FAIL) (\d+)/(\d+)", out, re.M)
    print("\n".join(l for l in out.splitlines() if not l.startswith("RESULT ")))
    if not m:
        print("  (it didn't compile or it crashed: read the first error above, it names the file and line)")
        return False
    return m.group(1) == "PASS"


def run(cat, p, targets):
    newly = []
    for e in targets:
        print()
        if run_one(e):
            if e["id"] not in p["done"]:
                p["done"][e["id"]] = datetime.date.today().isoformat()
                newly.append(e["id"])
                print(f"  ✓ {e['id']} recorded")
    save(p)
    push(cat, newly)
    passed = sum(1 for e in targets if e["id"] in p["done"])
    print(f"\n{passed}/{len(targets)} passing.  Overall: {len(p['done'])}/100  {bar(len(p['done']), 100)}")


def find(cat, spec):
    m = re.fullmatch(r"(\d{1,2})(?:\.([1-5]))?", spec)
    if not m or int(m.group(1)) not in cat:
        sys.exit(f"Don't know '{spec}'. Use a lab like 3 or an exercise like 3.2")
    exs = cat[int(m.group(1))]["exercises"]
    return [exs[int(m.group(2)) - 1]] if m.group(2) else exs


def sync(cat, p):
    api, _ = config()
    if not api:
        sys.exit("Not connected yet. Run: python check.py connect <Apps Script /exec URL> [passphrase]")
    remote = sheet_call()
    if remote is None:
        return
    to_push = [i for i in p["done"] if i not in remote["done"]]
    pulled = 0
    for i, when in remote["done"].items():
        if i not in p["done"]:
            p["done"][i] = when if re.fullmatch(r"\d{4}-\d{2}-\d{2}", str(when)) else datetime.date.today().isoformat()
            pulled += 1
    save(p)
    push(cat, to_push)
    print(f"Synced: pushed {len(to_push)}, pulled {pulled}. Overall {len(p['done'])}/100")


def main():
    sys.stdout.reconfigure(errors="replace")  # old Windows consoles can't print ✓
    args = sys.argv[1:]
    cat = catalog()
    p = load()
    if not args:
        status(cat, p)
    elif args[0] == "next":
        nxt = next((e for _, e in all_exercises(cat) if e["id"] not in p["done"]), None)
        if nxt:
            run(cat, p, [nxt])
        else:
            print("All done!")
    elif args[0] == "all":
        run(cat, p, [e for _, e in all_exercises(cat)])
    elif args[0] in ("done", "undo") and len(args) == 2:
        ids = [e["id"] for e in find(cat, args[1])]
        for i in ids:
            if args[0] == "done":
                p["done"].setdefault(i, datetime.date.today().isoformat())
            else:
                p["done"].pop(i, None)
        save(p)
        push(cat, ids, args[0] == "done")
        print(f"{'Ticked' if args[0] == 'done' else 'Unticked'} {', '.join(ids)}")
    elif args[0] == "sync":
        sync(cat, p)
    elif args[0] == "connect" and len(args) >= 2:
        write_config(args[1].strip(), args[2].strip() if len(args) > 2 else "")
        print("Saved to config.js. Checking the connection...")
        if sheet_call() is not None:
            print("Connected. Now run: python check.py sync")
    elif re.fullmatch(r"\d{1,2}(\.[1-5])?", args[0]):
        run(cat, p, find(cat, args[0]))
    else:
        print(__doc__)


if __name__ == "__main__":
    main()
