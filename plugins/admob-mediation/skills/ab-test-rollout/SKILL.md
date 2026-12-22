---
name: ab-test-rollout
description: Staged rollout and A/B experiment design for ad changes (SDK, preloading, formats, bidders).
---
Template: hypothesis, variant, split, primary metric (ARPDAU), guardrails (D1/D7 retention, session length, ANR, crash-free, ad complaints), min 7 days or stat. power, decision rule. Stages 10%->30%->50%->100% (GameAdZone pattern). Link AdMob with Firebase for unified analysis (Aparteko). Test preloading buffer 1 vs 2. Never test during code-freeze without a kill switch.
