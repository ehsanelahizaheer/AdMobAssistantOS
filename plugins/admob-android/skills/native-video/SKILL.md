---
name: native-video
description: Native video ad setup rules for Android to raise eCPM without hurting UX.
---
# Native video (open beta)
1. One ad unit per placement (full-screen vs medium differ). 2. Enable image + video demand in the ad unit. 3. MediaView >= 120x120dp (match_parent to a fixed device-relative size); total area >= 27,600 dp^2. 4. Leave aspect ratio ANY. 5. Cache only visible ads; destroy ads on exit; clear/reload cache after 1h. 6. Hardware acceleration on. 7. Clear "Ad"/"Sponsored" label. 8. Drama shorts: show when swiping between dramas in recommendations; A/B frequency.
Template: `templates/NativeAdLoaderHelper.kt`.
