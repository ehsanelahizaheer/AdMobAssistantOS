---
name: adaptive-banners
description: Large anchored adaptive banners (open beta) and Picture-in-Picture banners (open beta) with layout and policy rules.
---
# Large anchored adaptive banners
- Replace `getCurrentOrientationAnchoredAdaptiveBannerAdSize` style calls with `AdSize.getLargeAnchoredAdaptiveBannerAdSize(activity, widthDp)`; build `BannerAdRequest.Builder(adUnitId, adSize)`; `adView.loadAd(request, AdLoadCallback<BannerAd>)`.
- Deck: max height 100dp, early 10-15% eCPM uplift, anchored adaptive API will be deprecated.
- Height is device-dependent (up to 20% of screen or 150dp). Use ConstraintLayout/fluid containers sized to the ad slot; no fixed heights; reserve a buffer so it never overlaps prompt inputs, generate buttons or nav (policy + accidental clicks).
- Inline adaptive for scrolling feeds; collapsible only where UX tested.
# PiP (open beta)
Floating ~12.5%-of-screen unit, dismissible after 3s, draggable to corners. Place after first N turns or during loading moments (AI apps), content browsing (drama). Android/iOS. Check current docs: Next-Gen docs list "Picture-in-picture (beta)" under Native. Deck case: 2.3x eCPM vs same-screen banner (vendor-reported).
Template: `templates/LargeBanner.kt`.
