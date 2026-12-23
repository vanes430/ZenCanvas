# Backports from Leaf (`Winds-Studio/Leaf`)

[Docs home](README.md) · [Backports](BACKPORTS.md) · [Quick feature](QUICK_FEATURE.md) · [Leaf](BACKPORTS-LEAF.md) · [DivineMC](BACKPORTS-DIVINEMC.md) · [Lophine](BACKPORTS-LOPHINE.md) · [26.2](BACKPORTS-26.2.md) · [26.2 commands](BACKPORTS-26.2-COMMANDS.md) · [26.2 regionized data](BACKPORTS-26.2-REGIONIZED-DATA.md) · [26.3](BACKPORTS-26.3.md) · [26.4](BACKPORTS-26.4.md) · [Magnolia](BACKPORTS-MAGNOLIA.md) · [Redstone audit](REDSTONE-THREAD-AUDIT.md)

> **Hub:** [BACKPORTS.md](BACKPORTS.md)  
> **Source:** [`Winds-Studio/Leaf`](https://github.com/Winds-Studio/Leaf) (`ver/26.2` @ `644546ba`, PR [#1002](https://github.com/Winds-Studio/Leaf/pull/1002), GPL-3.0; `ver/26.3` patches `0231`, `0176`, `0278`, `0140`, `0142`, `0205`, `0197`, `0102`) · **Status:** COMPLETE (9/9 ported: 6 gameplay fixes + 3 optimizations)

| Outcome | Count |
|---|---:|
| Ported gameplay fixes | 6 |
| Ported optimizations | 3 |
| Skipped / deferred | — |

---

## Ported (9)

| Leaf PR / Patch | Upstream | Commit | Status | Summary |
|---|---|---|---|---|
| [#1002](https://github.com/Winds-Studio/Leaf/pull/1002) | `644546ba` (Paper [#13586](https://github.com/PaperMC/Paper/issues/13586)) | `b7d9bad2` | `DONE` (adapted) | Propagate block destruction cancellation through `LevelWriter.DestroyBlockResult`; skip `setBlock` after a cancelled destruction in end portal creation, the end platform, and the end podium to prevent container item dupes |
| `0231` (`ver/26.3`) | Paper#13536 / Paper PR [#13537](https://github.com/PaperMC/Paper/pull/13537) | `a0463c6c` | `DONE` (adapted) | Prevent rooted dirt drop duplication when the hoe event is cancelled: capture drops via `RegionizedWorldData` and only re-spawn them when the placement/fertilize event succeeds |
| `0176` (`ver/26.3`) | Paper#12123 / Paper PR [#12124](https://github.com/PaperMC/Paper/pull/12124) | `73556fce` | `DONE` (adapted) | Stop consuming arrows/ammo when `EntityShootBowEvent` is cancelled for bows and crossbows |
| `0278` (`ver/26.3`) | Leaf `0278-fix-skeleton-horse-trap-NPE.patch` | `621c0ab8` | `DONE` | Avoid NPE/CME when a skeleton horse trap triggers by toggling `SkeletonTrapGoal.doTrap` instead of removing the goal mid-iteration |
| `0140` (`ver/26.3`) | MC-270656 | `83833336` | `DONE` (adapted) | Reset stale wind charge impulse impact before fall tracking and teleports so it no longer cancels later fall damage |
| `0142` (`ver/26.3`) | MC-152094 | `03b0c1e4` | `DONE` (adapted) | Keep End City ships inside structure reference bounds (±8 chunks) without colliding with other pieces |
| `0205` (`ver/26.3`) | FxMorin/RailOptimization via Leaf | `2bb4714a` | `DONE` (adapted) | Optimize `PoweredRailBlock` signal propagation by walking straight rail lanes once via `OptimizedPoweredRails` instead of recursive per-rail searches |
| `0197` (`ver/26.3`) | Yive/Pluto via Leaf | `15a75863` | `DONE` (adapted) | Pre-check `canSurvive` before cactus growth placement, avoiding place-then-destroy churn in dense farms |
| `0102` (`ver/26.3`) | MrPowerGamerBR/SparklyPaper via Leaf | `e6d4f547` | `DONE` (adapted) | Skip `MapItem#update()` when the held map has no `CraftMapRenderer` (custom plugin image maps), avoiding per-tick terrain sampling |

> Full per-commit rationale and adaptation notes are in the git commit messages (`git show <commit>`).

### 26.1.2 adaptation notes (summary)

- **`b7d9bad2` (Leaf #1002):** `ItemStack` keeps block-state capture flags on `RegionizedWorldData` (`worldData.captureBlockStates`/`captureTreeGeneration`) rather than `Level`, preserving Folia/Canvas region-threading semantics.
- **`a0463c6c` (`0231`):** Drops are captured through `worldData.captureDrops` (`RegionizedWorldData`) instead of `level.captureDrops`, gated on `HoeItem` (the sole 26.1.2 block-transforming item that drops an item).
- **`73556fce` (`0176`):** Retains the vanilla `1.0F` uncertainty argument and uses `ChargedProjectiles.itemCopies()` as a `List<ItemStack>` directly on 26.1.2.
- **`621c0ab8` (`0278`):** Applied verbatim apart from line offsets; `SkeletonTrapGoal.stop()` clears `eligiblePlayers`.
- **`83833336` (`0140`):** Retains the 26.1.2 field name `currentImpulseImpactPos` and `EntityType.WIND_CHARGE`; the Leaf config gate is dropped so the fix runs unconditionally.
- **`03b0c1e4` (`0142`):** `ReferenceBounds` is inlined as a private nested record inside `EndCityPieces`; the Leaf config gate is dropped so the fix runs unconditionally.
- **`2bb4714a` (`0205`):** `PoweredRailBlock.updateState` delegates unconditionally to `io.canvasmc.canvas.world.level.block.OptimizedPoweredRails`; lane reads use `TickThread.isTickThreadFor(level, pos, 25)` + `getBlockStateIfLoaded`, replayed `neighbourChanged` calls are tick-thread-checked, and Paper's `BlockRedstoneEvent` veto is preserved per flipping rail.
- **`15a75863` (`0197`):** `CactusBlock.randomTick` unconditionally checks `canSurvive(level, pos.above())` before the grow event/placement at AGE 15, faking vanilla breaking if it cannot survive while retaining the 26.1.2 chunk-lookup optimization.
- **`e6d4f547` (`0102`):** `MapItem.inventoryTick` calls `update(...)` only when at least one renderer is `org.bukkit.craftbukkit.map.CraftMapRenderer`, preserving the 26.1.2 signature and its `synchronized(data)` Folia block.

---

## License & Attribution

All items in this log are ported under **GNU General Public License v3.0 (GPL-3.0)** from [`Winds-Studio/Leaf`](https://github.com/Winds-Studio/Leaf). Author attribution is preserved under GPL-3.0 §7(b) per commit (`git show <commit>`):

| Author (GPL-3.0 §7(b)) | Origin | Items |
|---|---|---|
| **HaHaWTH** `<102713261+HaHaWTH@users.noreply.github.com>` | Winds-Studio/Leaf & Paper | `b7d9bad2` (Leaf PR [#1002](https://github.com/Winds-Studio/Leaf/pull/1002) / Paper [#13586](https://github.com/PaperMC/Paper/issues/13586)); `a0463c6c` (`0231`, Paper PR [#13537](https://github.com/PaperMC/Paper/pull/13537)); `83833336` (`0140`, MC-270656); `03b0c1e4` (`0142`, MC-152094) |
| **Tamion** `<70228790+notTamion@users.noreply.github.com>` | Paper via Winds-Studio/Leaf | `73556fce` (`0176`, Paper PR [#12124](https://github.com/PaperMC/Paper/pull/12124)) |
| **hayanesuru** `<hayanesuru@outlook.jp>` | Winds-Studio/Leaf | `621c0ab8` (`0278`) |
| **Dreeam** `<61569423+Dreeam-qwq@users.noreply.github.com>` / **FxMorin** (RailOptimization) | Winds-Studio/Leaf, based on `FxMorin/RailOptimization` | `2bb4714a` (`0205`) |
| **Yive** `<6853318+Yive@users.noreply.github.com>` / Pluto | `Yive/Pluto` via Winds-Studio/Leaf | `15a75863` (`0197`) |
| **MrPowerGamerBR** `<git@mrpowergamerbr.com>` / SparklyPaper | `SparklyPower/SparklyPaper` via Winds-Studio/Leaf | `e6d4f547` (`0102`) |
