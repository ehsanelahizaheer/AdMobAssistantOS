# Sources and verification status
Deck: https://services.google.com/fh/files/misc/holidayrevenueopp.pdf (47 slides). The deck is Google's own material, so this repo links to it and does not copy its text.

## Verified against official docs (fetched Dec 2026)
- Next-Gen quick start/migration: https://developers.google.com/admob/android/next-gen/quick-start , /migration — artifact `com.google.android.libraries.ads.mobile.sdk:ads-mobile-sdk:1.7.0`, `MobileAds.initialize`, `InitializationConfig.Builder`, background-thread requirement.
- Preloading: /admob/android/next-gen/ad-preloading and /interstitial — `PreloadConfiguration`, `InterstitialAdPreloader.start/pollAd`, `AppOpenAdPreloader.start`, buffer size 2 recommended, app-wide cap 6.
- Banner: /admob/android/next-gen/banner — `AdSize.getLargeAnchoredAdaptiveBannerAdSize`, `BannerAdRequest.Builder`, `AdLoadCallback<BannerAd>`.
- Native: /admob/android/next-gen/native — `NativeAdRequest.Builder`, `NativeAdLoader.load`, `NativeAdLoaderCallback`.
- Unity: /admob/unity/interstitial — `InterstitialAd.Load/Show/Destroy`, `CanShowAd`, `OnAdFullScreenContentClosed`.

## NOT verified (confirm before use)
- Kotlin import paths for preloader/ad-event classes; templates were not compiled (no Android toolchain here).
- Unity preloader/Next-Gen API names (docs URL for Unity preloading returned 404).
- Native MediaView/aspect-ratio option identifiers; PiP implementation API (beta).
- Bidder availability per region/format (deck slide used logos).
