# Canvas 26.2 Completed Backport: Vanilla Command Execution Rewrite

[Docs home](README.md) · [Backports](BACKPORTS.md) · [Quick feature](QUICK_FEATURE.md) · [Leaf](BACKPORTS-LEAF.md) · [DivineMC](BACKPORTS-DIVINEMC.md) · [Lophine](BACKPORTS-LOPHINE.md) · [26.2](BACKPORTS-26.2.md) · [26.2 commands](BACKPORTS-26.2-COMMANDS.md) · [26.2 regionized data](BACKPORTS-26.2-REGIONIZED-DATA.md) · [26.3](BACKPORTS-26.3.md) · [26.4](BACKPORTS-26.4.md) · [Magnolia](BACKPORTS-MAGNOLIA.md) · [Redstone audit](REDSTONE-THREAD-AUDIT.md)

Tracks the completed backport of the Canvas `ver/26.2` Vanilla command-execution rewrite (`AbstractCommandExecution` / ACE API) and its follow-up fixes onto ZenCanvas 26.1.2.

- **Parent backport log:** [`BACKPORTS-26.2.md`](./BACKPORTS-26.2.md#adopted-via-follow-up-prs-11) (completed; originally deferred from the 26.2 stream for ~4,000-line scope)
- **Upstream source:** `CraftCanvasMC/Canvas` `ver/26.2` (PR [#264](https://github.com/CraftCanvasMC/Canvas/pull/264) + follow-ups)
- **Branch:** `canvas-26.2/vanilla-command-execution`
- **Status:** COMPLETE (10/10 commits)

---

## Summary

| Category | Count |
|---|---:|
| Total commits tracked | 10 |
| Completed | 10 |
| Pending | 0 |

---

## Commits

| Upstream | Status | Summary |
|---|---|---|
| [`b6d291de`](https://github.com/CraftCanvasMC/Canvas/commit/b6d291de) | `DONE (adapted)` | Improve Vanilla command execution with region threading (`AbstractCommandExecution` / ACE API rewrite across 45 Minecraft files + 9 Canvas helpers) |
| [`c80c0004`](https://github.com/CraftCanvasMC/Canvas/commit/c80c0004) | `COVERED` | Improve command execution in region threading (PR #264 squash — fully covered by the 9 individual commits above/below) |
| [`d64886d6`](https://github.com/CraftCanvasMC/Canvas/commit/d64886d6) | `DONE` | If scheduling failed run callback (`AbstractCommandExecution.java`) |
| [`66e05fb3`](https://github.com/CraftCanvasMC/Canvas/commit/66e05fb3) | `DONE` | Make CSEs not throw a runtime exception (`AbstractCommandExecution.java`) |
| [`381a1757`](https://github.com/CraftCanvasMC/Canvas/commit/381a1757) | `DONE` | Change `ac`/`pc` var names to Vanilla variants (`AdvancementCommands` `ExecutionCallbacks`) |
| [`60523c66`](https://github.com/CraftCanvasMC/Canvas/commit/60523c66) | `DONE` | Remove bossbar fetch thread check (`BossBarCommands#getBossBar`) |
| [`16768923`](https://github.com/CraftCanvasMC/Canvas/commit/16768923) | `DONE` | Fix typo (`AbstractCommandExecution.java`) |
| [`5c11f22b`](https://github.com/CraftCanvasMC/Canvas/commit/5c11f22b) | `DONE` | Improve error handling in ACE API (`AbstractCommandExecution.java`) |
| [`3697b18a`](https://github.com/CraftCanvasMC/Canvas/commit/3697b18a) | `DONE` | Use `BlockPos.containing` instead of casting x/z to integers (`AbstractCommandExecution.java`) |
| [`7aed2223`](https://github.com/CraftCanvasMC/Canvas/commit/7aed2223) | `DONE` | Remove unused import (`AbstractCommandExecution.java`) |
