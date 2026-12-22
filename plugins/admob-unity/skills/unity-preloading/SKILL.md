---
name: unity-preloading
description: Keep an interstitial/rewarded ad ready in Unity (manual preload verified; built-in preloader API unverified).
---
Verified (Unity docs): ads are one-time use. Load -> store -> Show -> `Destroy()` -> on `OnAdFullScreenContentClosed` load the next. Use `Template: templates/InterstitialManager.cs`.
Deck says preloading APIs exist for Unity ("Android | iOS | Unity"); the Unity page was not retrievable at build time, so confirm the official preloader class names at developers.google.com/admob/unity before adopting; keep <= 2 ads per ad unit; A/B test.
