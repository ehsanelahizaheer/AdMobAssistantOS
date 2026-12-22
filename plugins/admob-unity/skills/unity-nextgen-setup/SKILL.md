---
name: unity-nextgen-setup
description: Unity Google Mobile Ads setup and Next-Gen SDK upgrade guidance with rollout gating.
---
Deck: Next-Gen support for Unity and Flutter is live. Steps: back up project; update the plugin from the official docs (https://developers.google.com/admob/unity/quick-start); resolve Android/iOS dependencies (EDM4U); set app IDs in Assets > Google Mobile Ads > Settings; run `MobileAds.Initialize(status => ...)` once; use test ads/test devices; staged rollout 10/30/50/100% with Firebase Remote Config and gates (ARPDAU, ad view rate, ANR/crash-free, D1 retention). Status: Next-Gen Unity API specifics not verified here; confirm against docs before editing code.
