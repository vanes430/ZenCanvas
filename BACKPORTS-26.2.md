# Backports from Canvas 26.2 (`CraftCanvasMC/Canvas`)

> **Hub:** [BACKPORTS.md](BACKPORTS.md)  
> **Source:** [`CraftCanvasMC/Canvas`](https://github.com/CraftCanvasMC/Canvas/tree/ver/26.2) (`ver/26.2` @ `a631d9d7`, GPL-3.0) · **Basis:** [`CraftCanvasMC/Canvas`](https://github.com/CraftCanvasMC/Canvas/tree/ver/26.1.2) (`ver/26.1.2` @ `abd7a65b`) · **Status:** IN PROGRESS (5 ported on this branch)

Comparison range: `ver/26.1.2..ver/26.2` (284 commits, merge-base `9f444cf0`). Items are ported individually from `ver/26.2` onto the `ver/26.1.2` basis; upstream version-bump commits are not ported wholesale.

| Outcome | Count |
|---|---:|
| Ported fixes | 5 |
| Ported performance | 0 |
| Skipped (reason required) | 21 |

---

## Fixes (5)

| Upstream | Commit | Status | Summary |
|---|---|---|---|
| [`3d5c3d14`](https://github.com/CraftCanvasMC/Canvas/commit/3d5c3d14) | `included` | `DONE (adapted)` | Fix worlds with no overrides at all causing a startup crash (hardened `PerWorldDistanceConfig` null/`-1` default handling for 26.1.2 `AtomicInteger`) |
| [`932871ae`](https://github.com/CraftCanvasMC/Canvas/commit/932871ae) | `included` | `DONE (adapted)` | Don't store `RegionizedWorldData` in region bars (resolve via `TickRegionScheduler`; adapted `RegionizedWorldData` call sites) |
| [`1771aead`](https://github.com/CraftCanvasMC/Canvas/commit/1771aead) | `included` | `DONE` | Fix MC-261810 (#265): prevent attached firework rockets from being discarded below the world while the rider is in the same tick region (`vanillaFixes.mc261810`) |
| [`123c5a2a`](https://github.com/CraftCanvasMC/Canvas/commit/123c5a2a) | `included` | `DONE (adapted)` | Cleanup and improve Canvas commands, rewrite help command (`CanvasCommands`, `HelpCommand`, `SubCommand` refactor adapted for 26.1.2 `src/sources`) |
| [`10be3ea5`](https://github.com/CraftCanvasMC/Canvas/commit/10be3ea5) | `included` | `DONE` | Improve "Go back" button in help command (use `ClickEvent.callback` with permission check to avoid operator confirmation prompt) |

---

## Performance (0)

| Upstream | Commit | Status | Summary |
|---|---|---|---|

---

## Skipped (21)

| Upstream | Status | Reason | Summary |
|---|---|---|---|
| [`7aed2223`](https://github.com/CraftCanvasMC/Canvas/commit/7aed2223) | `SKIP` | Depends on skipped `b6d291de` (removes 1 unused import in `AbstractCommandExecution.java`). | Remove unused import |
| [`b6d291de`](https://github.com/CraftCanvasMC/Canvas/commit/b6d291de) | `SKIP` | Massive (~4,000-line) 26.2 command-execution framework rewrite across `0004-Fixup-Region-Threading.patch`; not a self-contained 26.1.2 backport. | Improve Vanilla command execution with region threading |
| [`225439d7`](https://github.com/CraftCanvasMC/Canvas/commit/225439d7) | `SKIP` | Structural 26.2 Gradle source-set merge (`src/sources` → `src/main`); no functional fix or optimization. | [ci-skip] Merge source sets |
| [`2499b002`](https://github.com/CraftCanvasMC/Canvas/commit/2499b002) | `SKIP` | Patch-series regeneration commit (no standalone change). | rebuild patches |
| [`66f866e0`](https://github.com/CraftCanvasMC/Canvas/commit/66f866e0) | `SKIP` | Upstream GitHub Actions / CI workflow change only. | [ci-skip] check cached too |
| [`6ed1328d`](https://github.com/CraftCanvasMC/Canvas/commit/6ed1328d) | `SKIP` | Upstream GitHub Actions / CI workflow change only. | [ci-skip] verify patches are properly rebuilt in test pr workflow |
| [`3e478b78`](https://github.com/CraftCanvasMC/Canvas/commit/3e478b78) | `SKIP` | Upstream GitHub Actions / CI workflow change only. | [ci-skip] Add github actions checks for pull requests (#305) |
| [`3d30635b`](https://github.com/CraftCanvasMC/Canvas/commit/3d30635b) | `SKIP` | Upstream GitHub issue template change only. | [ci-skip] Convert issue template preflight prompts to checkboxes (#304) |
| [`233a666c`](https://github.com/CraftCanvasMC/Canvas/commit/233a666c) | `SKIP` | Upstream Canvas 26.2 release channel metadata only. | Mark channel as stable |
| [`c471f6f9`](https://github.com/CraftCanvasMC/Canvas/commit/c471f6f9) | `SKIP` | Upstream CI / bot housekeeping only. | [ci-skip] robot robot robot |
| [`afba9d2c`](https://github.com/CraftCanvasMC/Canvas/commit/afba9d2c) | `SKIP` | Upstream CI / bot housekeeping only. | [ci-skip] 🤖 |
| [`722e6e2f`](https://github.com/CraftCanvasMC/Canvas/commit/722e6e2f) | `SKIP` | Patch-series regeneration commit (no standalone change). | Rebuild patches |
| [`573a467f`](https://github.com/CraftCanvasMC/Canvas/commit/573a467f) | `SKIP` | Patch-series regeneration commit (no standalone change). | Rebuild Patches |
| [`b6373a67`](https://github.com/CraftCanvasMC/Canvas/commit/b6373a67) | `SKIP` | Upstream GitHub issue templates and policies only. | [ci-skip] Issue templates and policies |
| [`72cbf8f5`](https://github.com/CraftCanvasMC/Canvas/commit/72cbf8f5) | `SKIP` | Upstream Canvas 26.2 release channel metadata only. | [ci-skip] promote channel to BETA |
| [`b9a11d01`](https://github.com/CraftCanvasMC/Canvas/commit/b9a11d01) | `SKIP` | Upstream branch merge commit; individual changes are triaged separately. | Merge branch 'master' into feat/rewrite-autosave |
| [`44820b76`](https://github.com/CraftCanvasMC/Canvas/commit/44820b76) | `SKIP` | Upstream branch merge commit; individual changes are triaged separately. | [ci-skip] remove outdated AT entries |
| [`482e50e6`](https://github.com/CraftCanvasMC/Canvas/commit/482e50e6) | `SKIP` | Patch-series regeneration commit (no standalone change). | Rebuild patches |
| [`ec38b056`](https://github.com/CraftCanvasMC/Canvas/commit/ec38b056) | `SKIP` | Upstream branch merge commit; individual changes are triaged separately. | Merge branch 'master' into feat/rewrite-autosave |
| [`0013ae66`](https://github.com/CraftCanvasMC/Canvas/commit/0013ae66) | `SKIP` | Upstream branch merge commit; individual changes are triaged separately. | Merge branch 'master' into feat/rewrite-autosave |
| [`7acc9c38`](https://github.com/CraftCanvasMC/Canvas/commit/7acc9c38) | `SKIP` | MC 26.2 version bump; not ported wholesale onto 26.1.2. | Update to 26.2 |

> Full per-commit rationale and adaptation notes are in the git commit messages (`git show <commit>`).

---

## License & Attribution

All items in this log are ported under **GNU General Public License v3.0 (GPL-3.0)** from [`CraftCanvasMC/Canvas`](https://github.com/CraftCanvasMC/Canvas) `ver/26.2`. Attribution is preserved per commit (`git show <commit>`).
