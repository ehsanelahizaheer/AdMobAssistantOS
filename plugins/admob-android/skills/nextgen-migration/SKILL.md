---
name: nextgen-migration
description: Step-by-step migration from play-services-ads to GMA Next-Gen SDK (Android), including rollout and rollback.
---
# Next-Gen migration
Deck: Next-Gen is the default/recommended Android SDK; legacy is in maintenance mode; up to 27% faster banner latency; GameAdZone +78% ARPDAU (vendor-reported, 500+ apps, staged rollout).
1. Baseline ANR, ARPDAU, ad view rate, latency.
2. Gradle: remove `com.google.android.gms:play-services-ads(-lite)`, add `com.google.android.libraries.ads.mobile.sdk:ads-mobile-sdk:<latest>` (docs showed 1.7.0). Exclude legacy modules transitively pulled by mediation adapters (see migration guide).
3. Init: `MobileAds.initialize(context, InitializationConfig.Builder(APP_ID).build())` on `Dispatchers.IO`.
4. Replace `AdRequest`/load callbacks with Next-Gen request and callback types per format; callbacks may come from background threads, so hop to main before UI.
5. Replace manual caching with preloading for app open, interstitial, rewarded, rewarded interstitial.
6. Test ads + Ad Inspector. Ship behind a remote flag: 10% -> 30% -> 50% -> 100%, gating on ANR, crash-free, revenue/DAU.
7. Rollback = flag off (keep legacy path one release).
Official guide: https://developers.google.com/admob/android/next-gen/migration (also lists agent skills for migration).
