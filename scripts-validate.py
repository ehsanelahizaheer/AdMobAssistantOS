import json, glob, os, re, sys

bad = 0

def load_json(path):
    global bad
    try:
        with open(path, encoding="utf-8") as fh:
            return json.load(fh)
    except (OSError, json.JSONDecodeError) as e:
        print(f"BAD json {path}: {e}")
        bad += 1

def read_text(path):
    global bad
    try:
        with open(path, encoding="utf-8") as fh:
            return fh.read()
    except OSError as e:
        print(f"BAD read {path}: {e}")
        bad += 1
        return ""

m = load_json(".claude-plugin/marketplace.json") or {"plugins": []}
for p in m["plugins"]:
    if not os.path.isfile(p["source"] + "/.claude-plugin/plugin.json"):
        print("missing plugin.json for", p)
        bad += 1
for f in glob.glob("plugins/*/.claude-plugin/plugin.json") + glob.glob("plugins/*/hooks/hooks.json"):
    load_json(f)
for f in glob.glob("plugins/*/agents/*.md") + glob.glob("plugins/*/commands/*.md") + glob.glob("plugins/*/skills/*/SKILL.md"):
    mm = re.match(r"---\n(.*?)\n---\n", read_text(f), re.S)
    if not mm or "description:" not in mm.group(1):
        print("BAD frontmatter", f)
        bad += 1
    elif "/agents/" in f and "name:" not in mm.group(1):
        print("agent missing name", f)
        bad += 1
print("OK" if not bad else f"{bad} problems")
sys.exit(1 if bad else 0)
