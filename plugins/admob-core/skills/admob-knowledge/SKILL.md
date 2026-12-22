---
name: admob-knowledge
description: Core AdMob monetization knowledge, glossary and deck-derived playbook (Q4 2026 holiday deck). Load when reasoning about eCPM, ARPDAU, mediation, formats, SDKs or policy.
---
# AdMob knowledge base

## Glossary
- **eCPM** revenue per 1000 impressions. **ARPDAU** ad revenue / daily active users. **ARPV** avg revenue per viewer. **Match rate** matched / requests. **Show rate** shown / loaded. **Ad view rate**, **ANR** (Application Not Responding).
- **IAA / IAP** in-app advertising / purchase revenue.

## Deck claims (Google internal data, vendor-reported)
| Area | Claim |
|---|---|
| Seasonality | Q4 brings +12% IAA, +9% IAP globally |
| AI apps | revenue +78% YoY (chatbots +138%, companions +97%, productivity +43%, photo/video +18%); in-app ad revenue +40.8% |
| Drama Shorts | ad revenue +111% YoY, DAU +141%, Android downloads +110% (iOS +3%) |
| Next-Gen SDK | up to 27% faster banner request latency; legacy SDK in maintenance mode; Flutter/Unity supported |
| Case: GameAdZone | +78% ARPDAU, +55% ad view rate, -8% latency; staged 10/30/50/100% rollout |
| Case: Aparteko | 2x ad revenue via added SDK bidders, +30% IAP |
| Preloading | formats: interstitial, rewarded, app open, rewarded interstitial; <= 2 ads per ad unit; A/B test |
| High-engagement ads | interstitial skippable <= 12s, rewarded skippable <= 60s, up to 3 exit steps |
| PiP banner (open beta) | 2.3x eCPM vs same-screen banner (ICONIT case); ~12.5% of screen; dismissible |
| Large anchored adaptive (open beta) | max height 100dp, 10-15% eCPM uplift early; may use up to 20% of screen or 150dp; `getLargeAnchoredAdaptiveBannerAdSize` |
| Native video (open beta) | one ad unit per placement; image+video demand; MediaView >= 120x120dp; `MediaAspectRatio.ANY`; clear native cache after 1h |
| Ad Review Center (GA) | search filters, saved searches, alerts, bulk block |

## Verified against official docs (developers.google.com, Dec 2026)
- Next-Gen artifact: `com.google.android.libraries.ads.mobile.sdk:ads-mobile-sdk` (doc showed 1.7.0; check latest).
- `MobileAds.initialize(context, InitializationConfig.Builder(appId).build())` must run on a background thread (ANR otherwise).
- Preloading: `PreloadConfiguration(adRequest)`, `InterstitialAdPreloader.start(id, cfg)`, `pollAd(id)` then `show(activity)`. Do not store the ad; do not poll just to hold. Recommended buffer size 2 per preload ID; app-wide default cap 6 preloaded ads. Updating a `PreloadConfiguration` restarts preloading and clears the cache.
- Preloading is not for banner/native; use single-load for inbound third-party mediation, custom per-request params, or a first-impression request.
- Large anchored banner: `AdSize.getLargeAnchoredAdaptiveBannerAdSize(activity, widthDp)` + `BannerAdRequest.Builder(adUnitId, adSize)`.
- Native: `NativeAdRequest.Builder(adUnitId, listOf(NativeAd.NativeAdType.NATIVE))`, `NativeAdLoader.load`.

## Principles
1. Health before yield (SDK, ANR, latency). 2. Competition raises eCPM (bidders, IP sharing) without raising ad count. 3. Format quality beats density. 4. Policy violations erase revenue; gate everything.
