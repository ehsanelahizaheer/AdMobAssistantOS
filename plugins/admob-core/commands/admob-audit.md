---
description: Audit the current project's AdMob implementation against the Q4 holiday checklist and produce a prioritized fix list
---
Use the `admob-orchestrator` agent. Audit this repository:
1. SDK: legacy `play-services-ads`/`GoogleMobileAds` vs Next-Gen. 2. Preloading use for interstitial/rewarded/app open. 3. Banner type (fixed / adaptive / large anchored). 4. Native video setup (ad units per placement, MediaView size, aspect ratio, cache destroy). 5. Mediation bidders present. 6. Policy risks (run `policy-auditor`). 7. Init off main thread.
Run `plugins/admob-core/scripts/detect-stack.sh` if present. Output a table: finding, evidence (file:line), impact, effort, fix command.
