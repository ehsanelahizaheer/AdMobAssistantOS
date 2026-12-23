# AdMob Assistant OS

A Claude Code plugin marketplace that turns Google's *"Master the holiday rush" (AdMob Q4 2026)* webinar deck into an expert monetization assistant, grounded in official AdMob docs.

## Install
```
/plugin marketplace add ehsanelahizaheer/AdMobAssistantOS
/plugin install admob-core@admob-assistant-os   # plus any of the below
```
| Plugin | Agents | Highlights |
|---|---|---|
| admob-core | orchestrator, revenue-strategist | `/admob-audit`, `/admob-plan`, `/admob-checklist`, stack detection hook |
| admob-android | android-ads-engineer, sdk-migration-engineer | Next-Gen migration, preloading, large anchored banners, native video, Kotlin templates |
| admob-unity | unity-ads-engineer | C# interstitial manager, Unity guidance |
| admob-mediation | mediation-optimizer | bidder-by-format matrix, floors, staged A/B rollouts |
| admob-policy-shield | policy-auditor, ivt-risk-analyst | `/policy-scan`, post-edit scan hook, Ad Review Center, IP sharing |
| admob-vertical-packs | vertical-monetization-designer | AI apps, drama shorts, games |

Start with `/admob-audit`, then `/admob-plan`. The orchestrator routes work and always runs the policy gate.

## Honesty notes
- Deck figures are Google-reported; case studies are not guarantees. PiP, large anchored adaptive banners and native video are **open beta** per the deck.
- See `SOURCES.md` for what was verified against developers.google.com and what is still unverified (notably Unity preloader API names, Next-Gen preloader import paths).
- The deck itself is linked in `SOURCES.md`; its text is not copied into this repo.

## Disclaimer
AdMob Assistant OS is an independent project. It is not affiliated with, endorsed by or sponsored by Google. AdMob and Google Mobile Ads are trademarks of Google LLC.

## License
[MIT](LICENSE) © 2026 E3 AI Technologies
