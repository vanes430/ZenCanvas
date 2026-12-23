# Backports from DivineMC (`BX-Team/DivineMC`)

[Docs home](README.md) · [Backports](BACKPORTS.md) · [Quick feature](QUICK_FEATURE.md) · [Leaf](BACKPORTS-LEAF.md) · [DivineMC](BACKPORTS-DIVINEMC.md) · [Lophine](BACKPORTS-LOPHINE.md) · [26.2](BACKPORTS-26.2.md) · [26.2 commands](BACKPORTS-26.2-COMMANDS.md) · [26.2 regionized data](BACKPORTS-26.2-REGIONIZED-DATA.md) · [26.3](BACKPORTS-26.3.md) · [26.4](BACKPORTS-26.4.md) · [Magnolia](BACKPORTS-MAGNOLIA.md) · [Redstone audit](REDSTONE-THREAD-AUDIT.md)

> **Hub:** [BACKPORTS.md](BACKPORTS.md)  
> **Source:** [`BX-Team/DivineMC`](https://github.com/BX-Team/DivineMC) (`ver/26.3` @ `b747337`) · **Status:** COMPLETE (6/6 ported)

| Outcome | Count |
|---|---:|
| Triaged | 6 |
| Ported fixes & optimizations | 6 |

---

## Ported (6)

| DivineMC Patch | Commit | Status | Summary |
|---|---|---|---|
| `0073` | `108d049c` | `DONE` | Skip `AcquirePoi` job site scan for `PoiType.NONE` (nitwit and jobless villagers) |
| `0074` | `aa101d07` | `DONE` | Skip `AdultSensor` and `VillagerBabiesSensor` for non-baby entities |
| `0056` | `35a0d044` | `DONE` (adapted) | Update all four chunk heightmaps in a single downward pass & add `Heightmap.isOpaque()` |
| `0019` | `7918c119` | `DONE` (adapted) | Compact all-zero `PalettedContainer` bit storage to single-value storage on `read()` |
| `0066` | `4c36a30c` | `DONE` (adapted) | Fix MC-73719: sync `NoAI` Ender Dragon part positions and client snap packets |
| `0044` | `cc4b386c` | `DONE` (adapted) | Limit pending Moonrise chunk writes: soft/hard backpressure in `MoonriseRegionFileIO.scheduleSave` (`chunkSystem.chunkDataCacheSoftLimit` 8192 / `chunkDataCacheLimit` 32678) |

> Full per-commit rationale and adaptation notes are in the git commit messages (`git show <commit>`).

### 26.1.2 adaptation notes (summary)

- **`108d049c` (`0073`):** No functional adaptation; `poiType == PoiType.NONE` returns early right after the vanilla reschedule.
- **`aa101d07` (`0074`):** No functional adaptation; both `doTick` guards erase the respective memory and return when `!body.isBaby()`.
- **`35a0d044` (`0056`):** Retains Canvas's vendored `io.canvasmc.canvas.world.chunk.CombinedHeightmapUpdate` helper and adds `Heightmap.isOpaque()`.
- **`7918c119` (`0019`):** Upstream `DivineConfig` gate dropped (runs unconditionally); compaction runs before `addPresetValues()` / `updateData(this.data)` so Anti-Xray presets and Moonrise fast-palette caches stay valid.
- **`4c36a30c` (`0066`):** Upstream `DivineConfig` gate dropped; 26.3 `MovementPacket` / `PositionPath` APIs mapped to 26.1.2 equivalents in `ServerEntity` (`positionPartsWithoutAi()` in `EnderDragon`, ±128-block detour snap packet for `NoAI` dragons).
- **`cc4b386c` (`0044`):** Original `0044` caps `IOWorker.pendingWrites`, which is inert on the live Moonrise path in 26.1.2 (`IOWorker` is only used by `RecreatingSimpleRegionStorage`); adapted as producer backpressure in `scheduleSave` using `RegionDataController.getTotalWorkingTasks`, with soft grace-admit and hard park below 75% of soft.

---

## License & Attribution

| License | Origin (via `BX-Team/DivineMC`) | Items |
|---|---|---|
| **LGPL-3.0** | Lithium (`CaffeineMC/lithium`) | `0073` (`108d049c`), `0074` (`aa101d07`), `0056` (`35a0d044`) |
| **MIT** | C2ME (`RelativityMC/C2ME-fabric`) | `0044` — ported (adapted), based on C2ME `MixinStorageIoWorker` by ishland (`RelativityMC/C2ME-fabric`) |
| **GPL-3.0** | ModernFix (`embeddedt/ModernFix`) | `0019` (`7918c119`) |
| **GPL-3.0** | BX-Team/DivineMC | `0066` (`4c36a30c`) and DivineMC (`ver/26.3` @ `b747337`) as distribution source |

Original patches by **NONPLAYT (BX-Team)**; Lithium-derived optimizations additionally credit Lithium's authors (including `2No2Name` for `0056`), and `0019` is based on ModernFix's `PalettedContainerMixin` by `embeddedt`. Attribution is preserved per commit (`git show <commit>`).
