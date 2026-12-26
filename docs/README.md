# ZenCanvas

[Docs home](README.md) · [Backports](BACKPORTS.md) · [Quick feature](QUICK_FEATURE.md) · [Leaf](BACKPORTS-LEAF.md) · [DivineMC](BACKPORTS-DIVINEMC.md) · [Lophine](BACKPORTS-LOPHINE.md) · [26.2](BACKPORTS-26.2.md) · [26.2 commands](BACKPORTS-26.2-COMMANDS.md) · [26.2 regionized data](BACKPORTS-26.2-REGIONIZED-DATA.md) · [26.3](BACKPORTS-26.3.md) · [26.4](BACKPORTS-26.4.md) · [Magnolia](BACKPORTS-MAGNOLIA.md) · [Redstone audit](REDSTONE-THREAD-AUDIT.md)

ZenCanvas is a fork of [Canvas](https://github.com/CraftCanvasMC/Canvas) pinned to **Minecraft 26.1.2** (`abd7a65b`). It selectively ports verified bug fixes, region-threading guards, and performance optimizations from upstream Canvas release branches (`ver/26.2`, `ver/26.3`, `dev/26.4`), third-party Folia forks (Leaf, DivineMC, Lophine), and the MagnoliaLLC/Canvas fork — keeping every change atomic, region-thread-safe, and attributed.

It is a drop-in replacement for stock Canvas 26.1.2: same worlds, configs, and Folia-compatible plugins, no Minecraft version upgrade required.

## Requirements

- **Java 25** (JDK 25 / GraalVM 25 recommended)
- **Folia-compatible plugins** (`folia-supported: true`)
- Server jar: `canvas-paperclip-26.1.2.build.<N>-stable.jar` from GitHub Releases

## Documentation

| Document | Contents |
|---|---|
| [QUICK_FEATURE.md](QUICK_FEATURE.md) | Server-admin summary: what ZenCanvas adds over stock Canvas 26.1.2 |
| [BACKPORTS.md](BACKPORTS.md) | Hub index of every backport stream plus the Leaf / DivineMC / Lophine curated patch logs |
| [BACKPORTS-LEAF.md](BACKPORTS-LEAF.md) | Leaf curated patches (9 ported: 6 gameplay fixes + 3 optimizations) |
| [BACKPORTS-DIVINEMC.md](BACKPORTS-DIVINEMC.md) | DivineMC curated patches (6 ported fixes & optimizations) |
| [BACKPORTS-LOPHINE.md](BACKPORTS-LOPHINE.md) | Lophine selective fixes (7 ported) |
| [BACKPORTS-26.2.md](BACKPORTS-26.2.md) | Canvas `ver/26.2` commit-by-commit triage (95 fixes, 6 perf, 11 adopted via follow-up PRs, 44 skipped) — see also [commands](BACKPORTS-26.2-COMMANDS.md) and [regionized data](BACKPORTS-26.2-REGIONIZED-DATA.md) |
| [BACKPORTS-26.2-COMMANDS.md](BACKPORTS-26.2-COMMANDS.md) | Canvas 26.2 Vanilla command execution rewrite (completed, 10/10 commits) |
| [BACKPORTS-26.2-REGIONIZED-DATA.md](BACKPORTS-26.2-REGIONIZED-DATA.md) | Canvas 26.2 `CanvasRegionizedWorldData` refactor (completed, 1/1 commit) |
| [BACKPORTS-26.3.md](BACKPORTS-26.3.md) | Canvas `ver/26.3` triage (54 ported fixes, 13 perf, 3 deferred, 33 skipped) |
| [BACKPORTS-26.4.md](BACKPORTS-26.4.md) | Canvas `dev/26.4` triage (5 fixes, 3 perf, 1 deferred, 59 skipped) |
| [BACKPORTS-MAGNOLIA.md](BACKPORTS-MAGNOLIA.md) | MagnoliaLLC/Canvas audit, M#001–M#224 plus the December 2026 refresh (M#225–M#231) with per-commit status |
| [REDSTONE-THREAD-AUDIT.md](REDSTONE-THREAD-AUDIT.md) | Manual region-threading audit findings (AC/T/R/F/E/B/K/M IDs) and fix order |

## Status vocabulary

The per-stream logs use slightly different labels; they all mean the same thing:

- `DONE` / `DONE (adapted)` — ported; `(adapted)` marks structural changes for the 26.1.2 base
- `IN REVIEW` — ported and open as a pull request
- `DEFERRED` — intentionally postponed (tracked in GitHub issues where noted; the 3 in 26.3 and 1 in 26.4 currently have no issue)
- `SKIP` / `N/A` / `ALREADY-PRESENT` / `COVERED` — not applicable, already in the base, or covered by another commit

## Contributing

Backport workflow rules (one change per commit, never hand-write patch hunks, `applyAllPatches` + `createPaperclipJar` before merge) are documented in [BACKPORTS.md](BACKPORTS.md#patching-guidelines). Agent-facing workflow notes live in `AGENTS.md` at the repo root.
