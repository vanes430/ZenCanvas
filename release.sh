#!/usr/bin/env bash
set -euo pipefail

# Publishes a numbered `build-<BUILD_NUMBER>` GitHub Release marked `--latest`
# with categorized changelog notes since the last completed, published `build-*` release.
# Required env vars: GH_TOKEN, REPO (owner/name), BUILD_NUMBER.

: "${GH_TOKEN:?GH_TOKEN is required}"
: "${REPO:?REPO is required}"
: "${BUILD_NUMBER:?BUILD_NUMBER is required}"

BASE_COMMIT="abd7a65bc838bdb26e8b1146c3a48f0e0104416d"

JAR=$(ls canvas-server/build/libs/*paperclip*.jar 2>/dev/null | head -1 || true)
if [ -z "$JAR" ]; then
  echo "No paperclip jar found under canvas-server/build/libs/" >&2
  exit 1
fi

JAR_NAME=$(basename "$JAR")
TAG="26.1.2-build.${BUILD_NUMBER}"
TITLE="ZenCanvas 26.1.2 — Build ${BUILD_NUMBER}"
SHA=$(git rev-parse --short HEAD)
BRANCH=$(git branch --show-current)

PREV_TAG=$(gh release list --exclude-drafts --exclude-pre-releases --limit 20 --json tagName \
  --jq '[.[] | select((.tagName | startswith("26.1.2-build.")) or (.tagName | startswith("build-"))) | select(.tagName != "'"$TAG"'")][0].tagName // empty' \
  2>/dev/null || true)

if [ -n "$PREV_TAG" ] && git rev-parse --verify "refs/tags/$PREV_TAG" >/dev/null 2>&1; then
  RANGE="${PREV_TAG}..HEAD"
else
  PREV_TAG=""
  RANGE="${BASE_COMMIT}..HEAD"
fi

NOTES_FILE=$(mktemp)
trap 'rm -f "$NOTES_FILE"' EXIT

PREV_TAG="$PREV_TAG" TAG="$TAG" REPO="$REPO" JAR_NAME="$JAR_NAME" BRANCH="$BRANCH" SHA="$SHA" RANGE="$RANGE" \
python3 - <<'PY' > "$NOTES_FILE"
import os
import re
import subprocess

range_spec = os.environ["RANGE"]
prev_tag = os.environ.get("PREV_TAG", "").strip()
tag = os.environ["TAG"]
repo = os.environ["REPO"]
jar_name = os.environ["JAR_NAME"]
branch = os.environ["BRANCH"]
sha = os.environ["SHA"]

raw = subprocess.check_output(
    ["git", "log", "--no-merges", "--format=%h%x1f%s%x1f%b%x1e", range_spec],
    text=True,
)

perf, fixes, docs_ci = [], [], []

skip_prefixes = (
    "gpl-3.0", "lgpl-3.0", "mit ", "mit:", "license:",
    "original author", "original patch", "source:", "upstream:", "upstream commit",
    "backported from", "backport of", "adapted from", "signed-off-by:", "co-authored-by:",
)

fix_keywords = (
    "guard", "fix", "handoff", "rejection", "diagnostics", "placement",
    "preservation", "sleep", "check", "bounds", "dupe", "npe", "cme",
    "race", "thread", "region", "deadlock", "crash", "valid", "refresh",
    "attach", "prevent", "consume", "cancel", "drop", "copy", "sync",
    "precision", "pause", "sprint", "respawn", "teleport", "portal",
    "disconnect", "keepalive", "timeout", "lookup", "rose",
)

def first_detail(body: str) -> str:
    kept = []
    for line in body.splitlines():
        s = line.strip()
        if not s:
            if kept:
                break
            continue
        if any(s.lower().startswith(p) for p in skip_prefixes):
            continue
        kept.append(s)
    if not kept:
        return ""
    para = " ".join(kept)
    m = re.match(r"(.+?(?<!e\.g)(?<!i\.e)(?<!etc)[.!?])(?:\s+(?=[A-Z0-9`\"'(\[])|$)", para)
    sent = m.group(1) if m else para
    return (sent[:217].rstrip() + "...") if len(sent) > 220 else sent

for rec in raw.split("\x1e"):
    rec = rec.strip()
    if not rec:
        continue
    parts = rec.split("\x1f", 2)
    if len(parts) < 2:
        continue
    h, subj = parts[0].strip(), parts[1].strip()
    body = parts[2].strip() if len(parts) > 2 else ""
    entry = (subj, h, first_detail(body))
    low = subj.lower()
    if low.startswith(("docs:", "ci:", "chore:")):
        docs_ci.append(entry)
    elif any(k in low for k in fix_keywords):
        fixes.append(entry)
    else:
        perf.append(entry)

def emit(title: str, items: list) -> None:
    if not items:
        return
    print(f"### {title}")
    for subj, h, detail in items:
        print(f"* {subj} (`{h}`)")
        if detail:
            print(f"    * {detail}")
    print()

emit("Performance & Optimizations", perf)
emit("Bugfixes & Threading Guards", fixes)
emit("Docs & CI", docs_ci)

if prev_tag:
    print(f"**Full Changelog**: https://github.com/{repo}/compare/{prev_tag}...{tag}\n")

print(f"Artifact: `{jar_name}` (from `{branch}` @ `{sha}`) — self-contained Paperclip; replace the root `server.jar` with it and boot.")
PY

if gh release view "$TAG" >/dev/null 2>&1; then
  gh release upload "$TAG" "$JAR" --clobber
  gh release edit "$TAG" --title "$TITLE" --notes-file "$NOTES_FILE" --latest
else
  gh release create "$TAG" "$JAR" --title "$TITLE" --notes-file "$NOTES_FILE" --latest
fi
