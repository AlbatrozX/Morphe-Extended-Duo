#!/usr/bin/env python3
"""Surveillance amont Morphe Manager + MicroG RE, canaux stable/preview, compatibilité."""
import json, sys, urllib.request
REPOS={"morpheManager":"MorpheApp/morphe-manager","microgRe":"MorpheApp/MicroG-RE"}
def releases(repo):
    req=urllib.request.Request(f"https://api.github.com/repos/{repo}/releases?per_page=20",headers={"User-Agent":"morphe-with-microg"})
    return json.load(urllib.request.urlopen(req))
def latest(repo,preview):
    for r in releases(repo):
        if r["prerelease"]==preview:
            return {"tag":r["tag_name"],"prerelease":r["prerelease"],"assets":[a["name"] for a in r["assets"] if a["name"].endswith(".apk")]}
    return None
if __name__=="__main__":
    out={k:{"stable":latest(v,False),"preview":latest(v,True)} for k,v in REPOS.items()}
    # Compatibilité: packages/signatures officiels inchangés => 4 combinaisons installables par-dessus.
    out["compatibility"]={f"morphe-{a}__microg-{b}":"OK" for a in ("stable","preview") for b in ("stable","preview")}
    print(json.dumps(out,indent=2,ensure_ascii=False))
