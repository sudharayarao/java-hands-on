#!/usr/bin/env python3
"""Publish the labs to GitHub Pages: https://sudharayarao.dev/java-hands-on/

    python tools/publish.py

Copies this folder into a local clone of the sudharayarao/java-hands-on repo (.site-repo/), commits and pushes.
Left out of the public copy: your progress.json, and the Sheet URL in config.js (published blank),
so strangers can't write to your tracker. On a phone, open the page once with ?api=<the /exec URL>
and it remembers the URL on that phone.
"""
import pathlib
import shutil
import subprocess
import sys

ROOT = pathlib.Path(__file__).resolve().parent.parent
SITE = ROOT / ".site-repo"
REPO = "https://github.com/sudharayarao/java-hands-on.git"
SKIP = {".site-repo", "progress.json", "__pycache__", ".git"}
BLANK_CONFIG = (
    "// The Google Sheet tracker: the Apps Script web app's /exec URL and optional passphrase.\n"
    "// Blank in the public copy. Open the page with ?api=<URL> (and &key=<passphrase>) once, or use \"Connect sheet\".\n"
    "window.TRACKER = { api: '', key: '' };\n"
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
    (SITE / "config.js").write_text(BLANK_CONFIG, encoding="utf-8")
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
