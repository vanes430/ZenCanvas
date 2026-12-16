# Canvas 26.2 Deferred Backport: Vanilla Command Execution Rewrite

Tracks the backport of the Canvas `ver/26.2` Vanilla command-execution rewrite (`AbstractCommandExecution` / ACE API) and its follow-up fixes onto ZenCanvas 26.1.2.

- **Parent backport log:** [`BACKPORTS-26.2.md`](./BACKPORTS-26.2.md#deferred-11) (originally deferred during #11 / PR #12 due to ~4,000-line scope)
- **Upstream source:** `CraftCanvasMC/Canvas` `ver/26.2` (PR [#264](https://github.com/CraftCanvasMC/Canvas/pull/264) + follow-ups)
- **Branch:** `canvas-26.2/vanilla-command-execution`

---

## Summary

| Category | Count |
|---|---:|
| Total commits tracked | 10 |
| Completed | 1 |
| Pending | 9 |

---

## Commits

| Upstream | Status | Summary |
|---|---|---|
| [`b6d291de`](https://github.com/CraftCanvasMC/Canvas/commit/b6d291de) | `DONE (adapted)` | Improve Vanilla command execution with region threading (`AbstractCommandExecution` / ACE API rewrite across 45 Minecraft files + 9 Canvas helpers) |
| [`c80c0004`](https://github.com/CraftCanvasMC/Canvas/commit/c80c0004) | `PENDING` | Improve command execution in region threading (PR #264 squash of `b6d291de`) |
| [`d64886d6`](https://github.com/CraftCanvasMC/Canvas/commit/d64886d6) | `PENDING` | If scheduling failed run callback (`AbstractCommandExecution.java`) |
| [`66e05fb3`](https://github.com/CraftCanvasMC/Canvas/commit/66e05fb3) | `PENDING` | Make CSEs not throw a runtime exception (`AbstractCommandExecution.java`) |
| [`381a1757`](https://github.com/CraftCanvasMC/Canvas/commit/381a1757) | `PENDING` | Change `ac`/`pc` var names to Vanilla variants (`AdvancementCommands` `ExecutionCallbacks`) |
| [`60523c66`](https://github.com/CraftCanvasMC/Canvas/commit/60523c66) | `PENDING` | Remove bossbar fetch thread check (`BossBarCommands#getBossBar`) |
| [`16768923`](https://github.com/CraftCanvasMC/Canvas/commit/16768923) | `PENDING` | Fix typo (`AbstractCommandExecution.java`) |
| [`5c11f22b`](https://github.com/CraftCanvasMC/Canvas/commit/5c11f22b) | `PENDING` | Improve error handling in ACE API (`AbstractCommandExecution.java`) |
| [`3697b18a`](https://github.com/CraftCanvasMC/Canvas/commit/3697b18a) | `PENDING` | Use `BlockPos.containing` instead of casting x/z to integers (`AbstractCommandExecution.java`) |
| [`7aed2223`](https://github.com/CraftCanvasMC/Canvas/commit/7aed2223) | `PENDING` | Remove unused import (`AbstractCommandExecution.java`) |
