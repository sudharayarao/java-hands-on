#!/usr/bin/env python3
"""Publish the labs to GitHub Pages: https://sudharayarao.dev/java-hands-on/

    python tools/publish.py

Copies this folder into a local clone of the sudharayarao/java-hands-on repo (.site-repo/), commits and pushes.
Left out of the public copy: your progress.json and the passphrase in config.js. The Sheet URL IS published,
so every phone and browser shows your progress; the sheet only accepts changes that carry the passphrase
(ACCESS_KEY in Apps Script), so visitors can look but not tick.
"""
import pathlib
import re
import shutil
import subprocess
import sys
import time

ROOT = pathlib.Path(__file__).resolve().parent.parent
SITE = ROOT / ".site-repo"
REPO = "https://github.com/sudharayarao/java-hands-on.git"
SKIP = {".site-repo", "progress.json", "__pycache__", ".git"}


def public_config():
    """config.js for the public copy: the Sheet URL (reading is open), never the passphrase."""
    text = (ROOT / "config.js").read_text(encoding="utf-8") if (ROOT / "config.js").exists() else ""
    m = re.search(r"api:\s*'([^']*)'", text)
    return (
        "// The Google Sheet tracker. Reading progress is open; changing it needs the passphrase,\n"
        "// which is not published. Enter it under \"Connect sheet\" to tick exercises on this page.\n"
        f"window.TRACKER = {{ api: '{m.group(1) if m else ''}', key: '' }};\n"
    )


def git(*args):
    subprocess.run(["git", "-C", str(SITE), *args], check=True)


def main():
    if not (SITE / ".git").exists():
        subprocess.run(["git", "clone", REPO, str(SITE)], check=True)
        # push as the gh login (sudharayarao), not whatever account Windows' credential manager has saved
        git("config", "--local", "credential.helper", "")
        git("config", "--local", "--add", "credential.helper", "!gh auth git-credential")
    if subprocess.run(["git", "-C", str(SITE), "rev-parse", "-q", "--verify", "HEAD"], capture_output=True).returncode == 0:
        git("pull", "--ff-only")  # (a brand-new empty repo has nothing to pull)
    for p in SITE.iterdir():  # mirror: remove what's gone, then copy everything fresh
        if p.name != ".git":
            shutil.rmtree(p) if p.is_dir() else p.unlink()
    for p in ROOT.iterdir():
        if p.name in SKIP:
            continue
        dest = SITE / p.name
        if p.is_dir():
            shutil.copytree(p, dest, ignore=shutil.ignore_patterns(*SKIP))
        else:
            shutil.copy2(p, dest)
    (SITE / "config.js").write_text(public_config(), encoding="utf-8")
    # a new ?v= on every publish, so browsers and phones don't keep an old cached config.js
    page = SITE / "index.html"
    page.write_text(page.read_text(encoding="utf-8").replace(
        'src="config.js"', f'src="config.js?v={int(time.time())}"'), encoding="utf-8", newline="\n")
    (SITE / ".nojekyll").write_text("", encoding="utf-8")
    git("add", "-A")
    if subprocess.run(["git", "-C", str(SITE), "diff", "--cached", "--quiet"]).returncode == 0:
        print("Nothing changed since the last publish.")
        return
    msg = sys.argv[1] if len(sys.argv) > 1 else "Update the labs"
    git("commit", "-m", msg + "\n\nCo-Authored-By: Claude Opus 5.5 <noreply@anthropic.com>")
    git("push", "-u", "origin", "HEAD:main")
    print("Published. Live in about a minute: https://sudharayarao.dev/java-hands-on/")


if __name__ == "__main__":
    main()
