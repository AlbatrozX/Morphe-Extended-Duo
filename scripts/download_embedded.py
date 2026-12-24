#!/usr/bin/env python3
import json, pathlib, re, urllib.request
ROOT=pathlib.Path(__file__).resolve().parents[1]
OUT=ROOT/"app/src/main/assets/embedded"; OUT.mkdir(parents=True,exist_ok=True)
def latest_stable(repo,pattern):
    req=urllib.request.Request(f"https://api.github.com/repos/{repo}/releases?per_page=20",headers={"User-Agent":"morphe-with-microg"})
    for r in json.load(urllib.request.urlopen(req)):
        if r["prerelease"]: continue
        for a in r["assets"]:
            if re.fullmatch(pattern,a["name"]): return r["tag_name"],a["browser_download_url"]
    raise SystemExit(f"no stable asset {repo}")
for repo,pattern,name in [("MorpheApp/morphe-manager",r"morphe-manager-.*\.apk","morphe-manager.apk"),
                          ("MorpheApp/MicroG-RE",r"microg-.*-icon-arm64-v8a\.apk","microg-re.apk")]:
    tag,url=latest_stable(repo,pattern); print(name,tag,url)
    req=urllib.request.Request(url,headers={"User-Agent":"morphe-with-microg"})
    (OUT/name).write_bytes(urllib.request.urlopen(req).read())
