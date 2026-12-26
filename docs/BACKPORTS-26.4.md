# Backports from CraftCanvasMC/Canvas `dev/26.4` → ZenCanvas `26.1.2`

[Docs home](README.md) · [Backports](BACKPORTS.md) · [Quick feature](QUICK_FEATURE.md) · [Leaf](BACKPORTS-LEAF.md) · [DivineMC](BACKPORTS-DIVINEMC.md) · [Lophine](BACKPORTS-LOPHINE.md) · [26.2](BACKPORTS-26.2.md) · [26.2 commands](BACKPORTS-26.2-COMMANDS.md) · [26.2 regionized data](BACKPORTS-26.2-REGIONIZED-DATA.md) · [26.3](BACKPORTS-26.3.md) · [26.4](BACKPORTS-26.4.md) · [Magnolia](BACKPORTS-MAGNOLIA.md) · [Redstone audit](REDSTONE-THREAD-AUDIT.md)

> **Source:** `CraftCanvasMC/Canvas` (`upstream/ver/26.3..upstream/dev/26.4`, 67 commits + December 2026 refresh `46ea08cd`, diff-verified)  
> **Target:** ZenCanvas `26.1.2` (branch `canvas-26.4/backport-stream`, PR #24, Closes #23)  
> **Note:** Planning/PR references (branch `canvas-26.4/backport-stream`, PR #24, Closes #23) are merged/historical.

## Summary

| Category | Count |
|---|---:|
| Fixes | 5 |
| Performance | 3 |
| Deferred | 1 |
| Skipped | 59 |
| **Total** | **68** |

---

## Fixes (5)

| Upstream | Commit | Status | Summary |
|---|---|---|---|
| [`272b033f`](https://github.com/CraftCanvasMC/Canvas/commit/272b033f) | `included` | `DONE` | Bundled in `Update MC-B-0004` (`0004-Region-Threading.patch`): guard `OwnableEntity#getOwner()` and `getRootOwner()` with `TickThread.isTickThreadFor(raw) && (raw == null \|\| !raw.isRemoved())`, add `getOwnerRaw()` / `getRootOwnerRaw()`, and use `getOwnerRaw()` in `SitWhenOrderedToGoal`, `HurtByTargetGoal`, and `Wolf` |
| [`c30a714f`](https://github.com/CraftCanvasMC/Canvas/commit/c30a714f) | `included` | `DONE` | Bundled in `ServerExplosion` (`ServerExplosion.java.patch`): add `endCrystal.isRemoved() \|\| endCrystal.isInvulnerableToBase(damageSource)` and `CraftEventFactory.handleNonLivingEntityDamageEvent(...)` checks inside the `chainEndCrystalExplosions` scheduled callback |
| [`5829b968`](https://github.com/CraftCanvasMC/Canvas/commit/5829b968) | `included` | `DONE` | Fix sword `BLOCKS_ATTACKS` component leak by overriding `SwordItem#inventoryTick` to remove `DataComponents.BLOCKS_ATTACKS` when the owner is no longer temporarily blocking with that item |
| [`6022b64a`](https://github.com/CraftCanvasMC/Canvas/commit/6022b64a) | `included` | `DONE` | Fix `fastOrbs` merging cadence in `ExperienceOrb` by moving the `this.tickCount % 2 == 0` check into `tick()` instead of inside `scanForMerges()` (which was still gated by `tickCount % 20 == 1`) |
| [`46ea08cd`](https://github.com/CraftCanvasMC/Canvas/commit/46ea08cdc5a40322c8ea6e822c586d1af3d2ce17) | `included` | `DONE` | Fix stale locator-bar waypoints after leaving a world (#395): `RegionThreadingWaypointManager#createConnection` skips players that are no longer tracked by the manager (`players` no longer contains the player). December 2026 refresh; also recorded as U#2 in [BACKPORTS-MAGNOLIA.md](BACKPORTS-MAGNOLIA.md) |

---

## Performance (3)

| Upstream | Commit | Status | Summary |
|---|---|---|---|
| [`31f55e0b`](https://github.com/CraftCanvasMC/Canvas/commit/31f55e0b) | `included` | `DONE` | Remove redundant `!input.isPushable()` check in `EntitySelector#pushableBy` since `canCollideWithBukkit` already checks `isPushable()` |
| [`43e2e9a5`](https://github.com/CraftCanvasMC/Canvas/commit/43e2e9a5) | `included` | `DONE` | Optimize `PoiAccess#findNearestPoiRecords` with an `anyNearestCandidate` / `anyNearestCandidateInChunk` fast-path pre-check before allocating `Double2ObjectRBTreeMap` |
| [`b8fb1e95`](https://github.com/CraftCanvasMC/Canvas/commit/b8fb1e95) | `included` | `DONE` | Reuse a single `Trigger<PathfinderMob>` lambda in `AcquirePoi` instead of allocating a new trigger per `BehaviorBuilder.apply` call |

---

## Deferred (1)

| Upstream | Commit | Status | Summary |
|---|---|---|---|
| [`2006cc94`](https://github.com/CraftCanvasMC/Canvas/commit/2006cc94) | `N/A` | `DEFERRED` | Move per-world view/simulation distance config and `WorldDistanceSubCommand` into base patch `0008-Per-world-View-and-Simulation-Distance.patch` (366+/329- multi-file structural refactor) |

---

## Skipped (59)

| Upstream | Title | Reason |
|---|---|---|
| [`bcb266b4`](https://github.com/CraftCanvasMC/Canvas/commit/bcb266b4) | `chore: setup repo for the update` | 26.4 update mechanics: enable `gitFilePatches = true` and `oldForkCommit` in `build.gradle.kts` |
| [`c1a7ea1d`](https://github.com/CraftCanvasMC/Canvas/commit/c1a7ea1d) | `move feature patches to unapplied` | 26.4 update mechanics: pure patch directory renames (0 ins, 0 del) |
| [`790eb991`](https://github.com/CraftCanvasMC/Canvas/commit/790eb991) | `Update API patches` | 26.4 update mechanics: disable `gitFilePatches` and re-apply `MapPalette.java.patch` |
| [`0010e97c`](https://github.com/CraftCanvasMC/Canvas/commit/0010e97c) | `Move base patches to unapplied` | 26.4 update mechanics: pure patch directory renames (0 ins, 0 del) |
| [`7f960b9e`](https://github.com/CraftCanvasMC/Canvas/commit/7f960b9e) | `Bump weaver` | Build script: bump weaver plugin to `2.5.4-SNAPSHOT` |
| [`5629e4da`](https://github.com/CraftCanvasMC/Canvas/commit/5629e4da) | `Actually update to 26.4-rc-1` | Version bump: `26.4-rc-1`, `paperRef`, disable `validateATs` temporarily |
| [`0b90e789`](https://github.com/CraftCanvasMC/Canvas/commit/0b90e789) | `Fixup ATs` | 26.4-only AT signature updates (`FlowingFluid` `FluidState`, remove `spawnCategoryLimit`) |
| [`2d463e74`](https://github.com/CraftCanvasMC/Canvas/commit/2d463e74) | `Update API patches` | 26.4 rebase of `canvas-api/paper-patches/base/0002-Region-Threading.patch` |
| [`5fdedbf0`](https://github.com/CraftCanvasMC/Canvas/commit/5fdedbf0) | `Update MC-B-0001` | 26.4 rebase of `0001-Rebrand.patch` |
| [`001c89dc`](https://github.com/CraftCanvasMC/Canvas/commit/001c89dc) | `Update MC-B-0002` | 26.4 rebase of `0002-Remove-Vanilla-Profiler.patch` |
| [`74d7a3cd`](https://github.com/CraftCanvasMC/Canvas/commit/74d7a3cd) | `Update MC-B-0003` | 26.4 rebase of `0003-Remove-Dead-Old-Watchdog-Code.patch` |
| [`3dc2e00a`](https://github.com/CraftCanvasMC/Canvas/commit/3dc2e00a) | `Update PS-B-0001` | 26.4 rebase of `paper-patches/base/0001-Rebrand.patch` |
| [`06cb8131`](https://github.com/CraftCanvasMC/Canvas/commit/06cb8131) | `Fix unintentional author change` | Patch header author fix in `canvas-api/paper-patches/base/0002-Region-Threading.patch` |
| [`55bd425d`](https://github.com/CraftCanvasMC/Canvas/commit/55bd425d) | `Update Upstream (Paper)` | Pure Paper upstream bump (`paperRef`, `jline-terminal-ffm` version context) |
| [`694c593a`](https://github.com/CraftCanvasMC/Canvas/commit/694c593a) | `Update MC-B-0005` | Pure rename of `0005-Canvas-RegionizedWorldData.patch` (0 ins, 0 del) |
| [`c743996f`](https://github.com/CraftCanvasMC/Canvas/commit/c743996f) | `Update PS-B-0002` | 26.4 rebase of `paper-patches/base/0002-Region-Threading.patch` (26.4-only `CraftFrostbite`/`CraftIceBall` thread checks) |
| [`e9927f55`](https://github.com/CraftCanvasMC/Canvas/commit/e9927f55) | `Update PS-B-0003` | 26.4 rebase of `0003-Add-canvas-supported-Flag.patch` |
| [`3c8bed08`](https://github.com/CraftCanvasMC/Canvas/commit/3c8bed08) | `Update PS-B-0004` | Pure rename of `0004-Replace-Moonrise-Executor.patch` (0 ins, 0 del) |
| [`565bb20e`](https://github.com/CraftCanvasMC/Canvas/commit/565bb20e) | `Update MC-B-0006` | Pure rename of `0006-Replace-Moonrise-Executor.patch` (0 ins, 0 del) |
| [`39c14bc1`](https://github.com/CraftCanvasMC/Canvas/commit/39c14bc1) | `Update MC-B-0007` | 26.4 rebase of `0007-Batch-Connection-Packet-Writes.patch` |
| [`d1032cd7`](https://github.com/CraftCanvasMC/Canvas/commit/d1032cd7) | `Apply or move file patches` | 26.4 update mechanics: move clean file patches and rejected file patches |
| [`a0c0ff11`](https://github.com/CraftCanvasMC/Canvas/commit/a0c0ff11) | `SharedConstants` | 26.4 update mechanics: delete obsolete `SharedConstants.java.patch` (moved to `DevUtil` in 26.4) |
| [`0ef862cf`](https://github.com/CraftCanvasMC/Canvas/commit/0ef862cf) | `NonNullList` | 26.4 rebase of `NonNullList.java.patch` |
| [`cdfdb30d`](https://github.com/CraftCanvasMC/Canvas/commit/cdfdb30d) | `Main` | 26.4 rebase of `Main.java.patch` |
| [`96709eb2`](https://github.com/CraftCanvasMC/Canvas/commit/96709eb2) | `Turn off git file patches` | 26.4 update mechanics: disable `gitFilePatches` and strip git patch headers |
| [`5d07bbe2`](https://github.com/CraftCanvasMC/Canvas/commit/5d07bbe2) | `DedicatedServer` | 26.4 rebase of `DedicatedServer.java.patch` |
| [`ea993724`](https://github.com/CraftCanvasMC/Canvas/commit/ea993724) | `DevUtil` | 26.4-only: `IS_RUNNING_IN_IDE` moved from `SharedConstants` to `DevUtil` |
| [`4ebeca59`](https://github.com/CraftCanvasMC/Canvas/commit/4ebeca59) | `PotentialCalculator` | 26.4 rebase of `PotentialCalculator.java.patch` |
| [`450d13aa`](https://github.com/CraftCanvasMC/Canvas/commit/450d13aa) | `ServerLevel` | 26.4 rebase of `ServerLevel.java.patch` |
| [`2a5cda16`](https://github.com/CraftCanvasMC/Canvas/commit/2a5cda16) | `ServerGamePacketListenerImpl` | 26.4 rebase of `ServerGamePacketListenerImpl.java.patch` |
| [`d0b5cfa5`](https://github.com/CraftCanvasMC/Canvas/commit/d0b5cfa5) | `Player` | 26.4 rebase of `Player.java.patch` |
| [`32f0e7a8`](https://github.com/CraftCanvasMC/Canvas/commit/32f0e7a8) | `Snowball` | 26.4-only: `Snowball` hit logic moved to `ThrowableBallProjectile` |
| [`034ce16f`](https://github.com/CraftCanvasMC/Canvas/commit/034ce16f) | `FishingHook` | 26.4 rebase of `FishingHook.java.patch` |
| [`fc0b28ca`](https://github.com/CraftCanvasMC/Canvas/commit/fc0b28ca) | `SetClosestHomeAsWalkTarget` | 26.4 rebase of `SetClosestHomeAsWalkTarget.java.patch` (`PoiTypeIds`) |
| [`67e58290`](https://github.com/CraftCanvasMC/Canvas/commit/67e58290) | `VillagerGoalPackages` | 26.4 rebase of `VillagerGoalPackages.java.patch` (`PoiTypeIds`) |
| [`0876d85a`](https://github.com/CraftCanvasMC/Canvas/commit/0876d85a) | `Brain` | 26.4 rebase of `Brain.java.patch` |
| [`4cf7e27b`](https://github.com/CraftCanvasMC/Canvas/commit/4cf7e27b) | `ServerPlayer` | 26.4 rebase of `ServerPlayer.java.patch` |
| [`2268a0d7`](https://github.com/CraftCanvasMC/Canvas/commit/2268a0d7) | `Entity` | 26.4 rebase of `Entity.java.patch` |
| [`55aa9ae4`](https://github.com/CraftCanvasMC/Canvas/commit/55aa9ae4) | `LivingEntity` | 26.4 rebase of `LivingEntity.java.patch` |
| [`48c94dba`](https://github.com/CraftCanvasMC/Canvas/commit/48c94dba) | `BiomeManager` | 26.4 rebase of `BiomeManager.java.patch` |
| [`509f4d12`](https://github.com/CraftCanvasMC/Canvas/commit/509f4d12) | `BambooStalkBlock` | 26.4 rebase of `BambooStalkBlock.java.patch` |
| [`c69c61f9`](https://github.com/CraftCanvasMC/Canvas/commit/c69c61f9) | `LeavesBlock` | 26.4 rebase of `LeavesBlock.java.patch` |
| [`22794f20`](https://github.com/CraftCanvasMC/Canvas/commit/22794f20) | `FlowingFluid` | 26.4 rebase of `FlowingFluid.java.patch` |
| [`37623b47`](https://github.com/CraftCanvasMC/Canvas/commit/37623b47) | `LevelChunk` | 26.4 rebase of `LevelChunk.java.patch` |
| [`96de79f3`](https://github.com/CraftCanvasMC/Canvas/commit/96de79f3) | `ChunkAccess` | 26.4 rebase of `ChunkAccess.java.patch` |
| [`fea62d2e`](https://github.com/CraftCanvasMC/Canvas/commit/fea62d2e) | `Fixup a few issues` | 26.4-only API fixups (`paperConfig().environment.thunderChance`, `FlowingFluid#canPassThrough`) |
| [`d27feaeb`](https://github.com/CraftCanvasMC/Canvas/commit/d27feaeb) | `Not needed anymore` | 26.4-only: remove obsolete `LivingEntity#updateFrozenEffectMovementSpeedPenalty` hunk |
| [`dbcfd9d6`](https://github.com/CraftCanvasMC/Canvas/commit/dbcfd9d6) | `Apply PS file patches` | 26.4 update mechanics: re-apply Paper server file patches and strip git headers |
| [`7f340b15`](https://github.com/CraftCanvasMC/Canvas/commit/7f340b15) | `Apply all feature patches` | 26.4 rebase of feature patches (`0001`–`0005` MC, `0001` Paper) |
| [`780d56a0`](https://github.com/CraftCanvasMC/Canvas/commit/780d56a0) | `First round of compile fixes` | 26.4-only compile fixes (`PacketProcessor.Handler`, `BlockSoundSets`, `TREE_TYPE_TL`, etc.) |
| [`5d75ee29`](https://github.com/CraftCanvasMC/Canvas/commit/5d75ee29) | `Second round of compile fixes` | 26.4-only compile fixes (`Math.clamp`, `new ArrayList<>`) |
| [`b5200887`](https://github.com/CraftCanvasMC/Canvas/commit/b5200887) | `Finish all compile issues` | 26.4-only compile fixes (`FlowableFluidUtils`, `SuggestionContext`, `SystemInfoFactory`, `ImposterProtoChunk`) |
| [`ca512960`](https://github.com/CraftCanvasMC/Canvas/commit/ca512960) | `Update Upstream (Paper)` | Pure Paper upstream bump + 26.4 command argument renames (`IntegerArgument`, `StringArgument`, etc.); no bundled Canvas fix |
| [`1b45663e`](https://github.com/CraftCanvasMC/Canvas/commit/1b45663e) | `re-enable AT validation and disable oldForkCommit` | Build config (`validateATs = true`, comment out `oldForkCommit`) + 26.4 API patch rebase |
| [`224dda2f`](https://github.com/CraftCanvasMC/Canvas/commit/224dda2f) | `Remove persist argument from setmaxplayers command` | 26.4-only: vanilla saves `max-players` to `server.properties` itself since 26.4 (not true on 26.1.2) |
| [`a4f28da2`](https://github.com/CraftCanvasMC/Canvas/commit/a4f28da2) | `Update Upstream (Paper)` | Pure Paper upstream bump (Moonrise#235 `newSendEntityChanges()` landed in Paper); no bundled Canvas fix |
| [`1d6d2e5d`](https://github.com/CraftCanvasMC/Canvas/commit/1d6d2e5d) | `Update Upstream (Paper)` | Pure Paper upstream bump (`PlayerList` save-before-reload, `ItemStack` `captureDrops`, `@SideEffect`); no bundled Canvas fix |
| [`0cb80d2c`](https://github.com/CraftCanvasMC/Canvas/commit/0cb80d2c) | `Update Upstream (Paper)` | Pure Paper upstream bump on `main` (26.3 branch); no bundled Canvas fix |
| [`7631cbf1`](https://github.com/CraftCanvasMC/Canvas/commit/7631cbf1) | `[ci-skip] Merge branch 'main' into dev/26.4` | Empty merge commit from `main` into `dev/26.4` |
