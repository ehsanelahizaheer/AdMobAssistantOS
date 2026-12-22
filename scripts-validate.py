import json,glob,re,sys
bad=0
m=json.load(open(".claude-plugin/marketplace.json"))
for p in m["plugins"]:
    import os
    assert os.path.isfile(p["source"]+"/.claude-plugin/plugin.json"),p
for f in glob.glob("plugins/*/.claude-plugin/plugin.json")+glob.glob("plugins/*/hooks/hooks.json"): json.load(open(f))
for f in glob.glob("plugins/*/agents/*.md")+glob.glob("plugins/*/commands/*.md")+glob.glob("plugins/*/skills/*/SKILL.md"):
    t=open(f).read(); mm=re.match(r"---\n(.*?)\n---\n",t,re.S)
    if not mm or "description:" not in mm.group(1): print("BAD frontmatter",f); bad+=1
    if "/agents/" in f and "name:" not in mm.group(1): print("agent missing name",f); bad+=1
print("OK" if not bad else f"{bad} problems")
sys.exit(bad)
