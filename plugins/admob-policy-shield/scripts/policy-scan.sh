#!/usr/bin/env bash
# Heuristic ad-placement scan (read-only). Usage: policy-scan.sh [dir]
D="${1:-.}"; n=0
flag(){ echo "[$1] $2"; n=$((n+1)); }
# 1. fixed-height ad containers
grep -rnE --include=*.xml 'AdView|adview|BannerAd' "$D" 2>/dev/null | grep -E 'layout_height="[0-9]+dp"' | while read l; do flag WARN "fixed-height ad container (use wrap_content): $l"; done
# 2. auto-refresh hacks
grep -rniE --include=*.kt --include=*.java --include=*.cs 'loadAd\(.*(Handler|postDelayed|Timer)|InvokeRepeating.*(Load|Show)' "$D" 2>/dev/null | while read l; do flag WARN "possible manual ad refresh loop: $l"; done
# 3. native ads without label
if grep -rqsE 'NativeAd' "$D" --include=*.kt --include=*.java --include=*.xml 2>/dev/null; then grep -rqsiE 'Advertisement|Sponsored|>Ad<' "$D" --include=*.xml --include=*.kt --include=*.java 2>/dev/null || flag WARN "native ads found but no 'Advertisement'/'Sponsored' label detected"; fi
# 4. legacy SDK
grep -rqsE 'play-services-ads' "$D" --include=*.gradle --include=*.kts 2>/dev/null && flag INFO "legacy play-services-ads in use (migrate to Next-Gen)"
# 5. stored preloaded ads / old anchored API
grep -rnE --include=*.kt --include=*.java 'getCurrentOrientationAnchoredAdaptiveBannerAdSize|getPortraitAnchoredAdaptiveBannerAdSize' "$D" 2>/dev/null | while read l; do flag INFO "anchored adaptive API (migrate to large anchored): $l"; done
echo "Scan complete (heuristic; manual review required)."
