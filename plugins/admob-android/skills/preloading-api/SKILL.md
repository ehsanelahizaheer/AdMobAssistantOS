---
name: preloading-api
description: Ad preloading API recipe (interstitial, rewarded, app open, rewarded interstitial) on GMA Next-Gen for Android.
---
# Preloading
- Start once after init: `InterstitialAdPreloader.start(preloadId, PreloadConfiguration(AdRequest.Builder(adUnitId).build()))`.
- At the placement: `val ad = InterstitialAdPreloader.pollAd(preloadId) ?: return` then `ad.adEventCallback = ...; ad.show(activity)`.
- Don't store the ad, don't poll to "hold" an ad, don't use isAdAvailable to gate holding.
- Buffer: deck says <= 2 per ad unit; docs recommend 2 per preload ID; app-wide default cap 6. A/B test 1 vs 2.
- Changing `PreloadConfiguration` restarts preloading and clears cache; targeting can't change per request, so use single-load for that.
- Single-load is correct for third-party inbound mediation, first-impression time-critical requests, custom per-request params.
- Banner and native do not use preloading.
Template: `templates/AdPreloadManager.kt`.
