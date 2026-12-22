#!/usr/bin/env bash
# Prints detected mobile ad stack in the current directory. Read-only.
set -u
echo "== AdMob stack detection =="
if grep -rqs "play-services-ads" --include=*.gradle --include=*.kts --include=*.toml . 2>/dev/null; then echo "Android: LEGACY SDK (play-services-ads) -> migrate to Next-Gen"; fi
if grep -rqs "libraries.ads.mobile.sdk" --include=*.gradle --include=*.kts --include=*.toml . 2>/dev/null; then echo "Android: GMA Next-Gen SDK"; fi
[ -d Assets ] && [ -d ProjectSettings ] && echo "Unity project detected" && (grep -rqs "GoogleMobileAds" Assets Packages 2>/dev/null && echo "  GoogleMobileAds present")
[ -f pubspec.yaml ] && grep -qs google_mobile_ads pubspec.yaml && echo "Flutter google_mobile_ads present"
exit 0
