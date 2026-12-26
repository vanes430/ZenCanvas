# Backports to ZenCanvas 26.1.2

[Docs home](README.md) · [Backports](BACKPORTS.md) · [Quick feature](QUICK_FEATURE.md) · [Leaf](BACKPORTS-LEAF.md) · [DivineMC](BACKPORTS-DIVINEMC.md) · [Lophine](BACKPORTS-LOPHINE.md) · [26.2](BACKPORTS-26.2.md) · [26.2 commands](BACKPORTS-26.2-COMMANDS.md) · [26.2 regionized data](BACKPORTS-26.2-REGIONIZED-DATA.md) · [26.3](BACKPORTS-26.3.md) · [26.4](BACKPORTS-26.4.md) · [Magnolia](BACKPORTS-MAGNOLIA.md) · [Redstone audit](REDSTONE-THREAD-AUDIT.md)

This branch (`master`) forks [Canvas](https://github.com/CraftCanvasMC/Canvas) at `abd7a65b` (**Canvas 26.1.2**) and selectively ports verified bug fixes, region-threading guards, and performance optimizations from upstream forks and newer Minecraft lines.

> Server admin quick summary: [QUICK_FEATURE.md](QUICK_FEATURE.md) · **Total curated patches:** 22

## Backport streams

| Stream | Source | Log |
|---|---|---|
| Curated third-party patches | Leaf / DivineMC / Lophine (`ver/26.3`) | tables below |
| Canvas `ver/26.2` | [`CraftCanvasMC/Canvas`](https://github.com/CraftCanvasMC/Canvas/tree/ver/26.2) | [BACKPORTS-26.2.md](BACKPORTS-26.2.md) (+ [commands](BACKPORTS-26.2-COMMANDS.md), [regionized data](BACKPORTS-26.2-REGIONIZED-DATA.md)) |
| Canvas `ver/26.3` | [`CraftCanvasMC/Canvas`](https://github.com/CraftCanvasMC/Canvas/tree/ver/26.3) | [BACKPORTS-26.3.md](BACKPORTS-26.3.md) |
| Canvas `dev/26.4` | [`CraftCanvasMC/Canvas`](https://github.com/CraftCanvasMC/Canvas/tree/dev/26.4) | [BACKPORTS-26.4.md](BACKPORTS-26.4.md) |
| MagnoliaLLC/Canvas audit | [`MagnoliaLLC/Canvas`](https://github.com/MagnoliaLLC/Canvas) `main` (M#001–M#224 + December 2026 refresh M#225–M#231) | [BACKPORTS-MAGNOLIA.md](BACKPORTS-MAGNOLIA.md) |
| Region-threading audit | in-tree scan of `canvas-server/src/minecraft/java` + `canvas-server/src/main/java` | [REDSTONE-THREAD-AUDIT.md](REDSTONE-THREAD-AUDIT.md) |

## Overview

| Source | Scope | Ported | Skipped | Log |
|---|---|---:|---:|---|
| **Leaf curated patches** | [`Winds-Studio/Leaf`](https://github.com/Winds-Studio/Leaf) PR [#1002](https://github.com/Winds-Studio/Leaf/pull/1002) (`644546ba`) + `ver/26.3` patches (`0231`, `0176`, `0278`, `0140`, `0142`, `0205`, `0197`, `0102`) | 9 | — | [BACKPORTS-LEAF.md](BACKPORTS-LEAF.md) |
| **DivineMC curated patches** | [`BX-Team/DivineMC`](https://github.com/BX-Team/DivineMC) `ver/26.3` (`0073`, `0074`, `0056`, `0019`, `0066`, `0044`) | 6 | — | [BACKPORTS-DIVINEMC.md](BACKPORTS-DIVINEMC.md) |
| **Lophine selective fixes** | [`LophineLabs/Lophine`](https://github.com/LophineLabs/Lophine) `ver/26.3` (`0008`, `0007`, `0161`, `0163`, `0027`, `0111`, `0016`) | 7 | — | [BACKPORTS-LOPHINE.md](BACKPORTS-LOPHINE.md) |

## Status legend

- **`DONE`** — ported cleanly. `(adapted)` notes structural adjustments for Canvas 26.1.2 and Folia region threading.
- **`SKIP`** — not applicable to 26.1.2 (depends on ≥ 26.2 APIs/classes or bypassed by Moonrise/Folia architecture).
- **`ALREADY-PRESENT`** — equivalent fix already exists in the Canvas 26.1.2 base.

## Patching guidelines

1. **One change per commit** with a clear, descriptive subject and full upstream/license attribution in the commit body.
2. **Never hand-write patch hunks:** edit the applied tree (`canvas-server/src/minecraft/java/` and/or `paper-server/src/main/java/`), then regenerate patches via `fixupMinecraftSourcePatches` + `rebuildMinecraftSourcePatches` (separate Gradle invocations).
3. **Verify before merge:** every pull request passes `./gradlew applyAllPatches` and `./gradlew createPaperclipJar` on JDK 25 before merging into `master`.
