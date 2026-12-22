---
name: app-open-lifecycle
description: App open ads with preloading, cold/warm start rules and frequency caps.
---
Preload via `AppOpenAdPreloader.start`. Show only on warm start return (ProcessLifecycleOwner ON_START) after a minimum background time; never on cold-start splash blocking content; cap e.g. 1 per 4 hours; never cover consent/UMP flow; skip if an interstitial was shown in the last N seconds. A/B first impression latency tradeoffs (docs: "Reduce first impression latency").
