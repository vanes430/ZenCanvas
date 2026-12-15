# Backports to ZenCanvas 26.1.2

This branch (`master`) forks [Canvas](https://github.com/CraftCanvasMC/Canvas) at `abd7a65b` (**Canvas 26.1.2**) and selectively ports verified bug fixes, region-threading guards, and performance optimizations from upstream forks and newer Minecraft lines.

> Server admin quick summary: [QUICK_FEATURE.md](QUICK_FEATURE.md) · **Total curated patches:** 21

## Overview

| Source | Scope | Ported | Skipped | Log |
|---|---|---:|---:|---|
| **Leaf curated patches** | [`Winds-Studio/Leaf`](https://github.com/Winds-Studio/Leaf) PR [#1002](https://github.com/Winds-Studio/Leaf/pull/1002) (`644546ba`) + `ver/26.3` patches (`0231`, `0176`, `0278`, `0140`, `0142`, `0205`, `0197`, `0102`) | 9 | — | [BACKPORTS-LEAF.md](BACKPORTS-LEAF.md) |
| **DivineMC curated patches** | [`BX-Team/DivineMC`](https://github.com/BX-Team/DivineMC) `ver/26.3` (`0073`, `0074`, `0056`, `0019`, `0066`, `0044`) | 6 | — | [BACKPORTS-DIVINEMC.md](BACKPORTS-DIVINEMC.md) |
| **Lophine selective fixes** | [`LophineLabs/Lophine`](https://github.com/LophineLabs/Lophine) `ver/26.3` (`0008`, `0007`, `0161`, `0163`, `0027`, `0111`) | 6 | — (1 deferred) | [BACKPORTS-LOPHINE.md](BACKPORTS-LOPHINE.md) |

## Status legend

- **`DONE`** — ported cleanly. `(adapted)` notes structural adjustments for Canvas 26.1.2 and Folia region threading.
- **`SKIP`** — not applicable to 26.1.2 (depends on ≥ 26.2 APIs/classes or bypassed by Moonrise/Folia architecture).
- **`ALREADY-PRESENT`** — equivalent fix already exists in the Canvas 26.1.2 base.

## Patching guidelines

1. **One change per commit** with a clear, descriptive subject and full upstream/license attribution in the commit body.
2. **Never hand-write patch hunks:** edit the applied tree (`canvas-server/src/minecraft/java/` and/or `paper-server/src/main/java/`), then regenerate patches via `fixupMinecraftSourcePatches` + `rebuildMinecraftSourcePatches` (separate Gradle invocations).
3. **Verify before merge:** every pull request passes `./gradlew applyAllPatches` and `./gradlew createPaperclipJar` on JDK 25 before merging into `master`.
