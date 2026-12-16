# Backports from Canvas 26.2 (`CraftCanvasMC/Canvas`)

> **Hub:** [BACKPORTS.md](BACKPORTS.md)  
> **Source:** [`CraftCanvasMC/Canvas`](https://github.com/CraftCanvasMC/Canvas/tree/ver/26.2) (`ver/26.2` @ `a631d9d7`, GPL-3.0) · **Basis:** [`CraftCanvasMC/Canvas`](https://github.com/CraftCanvasMC/Canvas/tree/ver/26.1.2) (`ver/26.1.2` @ `abd7a65b`) · **Status:** IN PROGRESS (39 ported on this branch)

Comparison range: `ver/26.1.2..ver/26.2` (284 commits, merge-base `9f444cf0`). Items are ported individually from `ver/26.2` onto the `ver/26.1.2` basis; upstream version-bump commits are not ported wholesale.

| Outcome | Count |
|---|---:|
| Ported fixes | 95 |
| Ported performance | 6 |
| Deferred (temporary skip) | 11 |
| Skipped (reason required) | 44 |

---

## Fixes (95)

| Upstream | Commit | Status | Summary |
|---|---|---|---|
| [`3d5c3d14`](https://github.com/CraftCanvasMC/Canvas/commit/3d5c3d14) | `included` | `DONE (adapted)` | Fix worlds with no overrides at all causing a startup crash (hardened `PerWorldDistanceConfig` null/`-1` default handling for 26.1.2 `AtomicInteger`) |
| [`932871ae`](https://github.com/CraftCanvasMC/Canvas/commit/932871ae) | `included` | `DONE (adapted)` | Don't store `RegionizedWorldData` in region bars (resolve via `TickRegionScheduler`; adapted `RegionizedWorldData` call sites) |
| [`1771aead`](https://github.com/CraftCanvasMC/Canvas/commit/1771aead) | `included` | `DONE` | Fix MC-261810 (#265): prevent attached firework rockets from being discarded below the world while the rider is in the same tick region (`vanillaFixes.mc261810`) |
| [`123c5a2a`](https://github.com/CraftCanvasMC/Canvas/commit/123c5a2a) | `included` | `DONE (adapted)` | Cleanup and improve Canvas commands, rewrite help command (`CanvasCommands`, `HelpCommand`, `SubCommand` refactor adapted for 26.1.2 `src/sources`) |
| [`10be3ea5`](https://github.com/CraftCanvasMC/Canvas/commit/10be3ea5) | `included` | `DONE` | Improve "Go back" button in help command (use `ClickEvent.callback` with permission check to avoid operator confirmation prompt) |
| [`94f88d5a`](https://github.com/CraftCanvasMC/Canvas/commit/94f88d5a) | `included` | `DONE` | Update Canvas HTTP Client (`io.canvasmc.httpclient:httpclient` `1.0.0` → `1.0.1` for improved debug logging) |
| [`1ba18455`](https://github.com/CraftCanvasMC/Canvas/commit/1ba18455) | `included` | `DONE (adapted)` | Make per-world distance save data use `Optional` and `LockedReference` (preserving `3d5c3d14` null-safe handling) |
| [`64dfd633`](https://github.com/CraftCanvasMC/Canvas/commit/64dfd633) | `included` | `DONE (adapted)` | Refactor ender pearl persistence to use Minecraft's `SavedDataStorage` and fix pearl duplication on shutdown |
| [`af9b2857`](https://github.com/CraftCanvasMC/Canvas/commit/af9b2857) | `included` | `DONE` | Add `logEnderPearlRewriteActions` config and use class logger in `EnderPearls` |
| [`d6e7ad4a`](https://github.com/CraftCanvasMC/Canvas/commit/d6e7ad4a) | `included` | `DONE (adapted)` | Lay groundwork for new global/per-world tick autosave format (`autosaveSafeWorldData` and generalized `SavedDataStorage#saveSpecific`) |
| [`a008767c`](https://github.com/CraftCanvasMC/Canvas/commit/a008767c) | `included` | `DONE (adapted)` | Make bossbars (`BossEvent`, `ServerBossEvent`, `CustomBossEvent`, `CustomBossEvents`) fully thread-safe |
| [`f3209ecb`](https://github.com/CraftCanvasMC/Canvas/commit/f3209ecb) | `included` | `DONE (adapted)` | Update Paper `CraftBossBar` API callers to use thread-safe bossbar accessors (folded with `a008767c`) |
| [`f6b813f2`](https://github.com/CraftCanvasMC/Canvas/commit/f6b813f2) | `included` | `DONE (adapted)` | Enable autosave for `CustomBossEvents` under region threading |
| [`039ccc02`](https://github.com/CraftCanvasMC/Canvas/commit/039ccc02) | `included` | `DONE (adapted)` | Make `ServerClockManager` clocks thread-safe on global tick and include clocks in global/per-world safe autosave |
| [`159ce8f9`](https://github.com/CraftCanvasMC/Canvas/commit/159ce8f9) | `included` | `DONE` | Add access transformer entry for `ServerClockManager$ClockInstance#timeMarkers` |
| [`b34c0499`](https://github.com/CraftCanvasMC/Canvas/commit/b34c0499) | `included` | `DONE (adapted)` | Enable `WeatherData` autosave, add global-tick weather guards, and use `TickGuard.ensureGlobalOrStartup` in `ServerClockManager#packState` |
| [`04163ee7`](https://github.com/CraftCanvasMC/Canvas/commit/04163ee7) | `included` | `DONE` | Autosave `EnderDragonFight` on its owning region and trigger save on `/save-all` |
| [`64a540a9`](https://github.com/CraftCanvasMC/Canvas/commit/64a540a9) | `included` | `DONE (adapted)` | Autosave `GameRuleMap` with thread-safe codec copy and synchronized `keySet()` snapshot |
| [`4c842889`](https://github.com/CraftCanvasMC/Canvas/commit/4c842889) | `included` | `DONE` | Pull Folia#391 (#268): add `Server#getRegionAverageTickTimes` API and `CraftServer` implementation |
| [`08e054c4`](https://github.com/CraftCanvasMC/Canvas/commit/08e054c4) | `included` | `DONE (adapted)` | Add `/enchant` command config options (`uncapMaxLevel`, `allowEnchantsOnUnsupportedItems`, `allowEnchantingWithIncompatibleEnchants`) |
| [`95f34160`](https://github.com/CraftCanvasMC/Canvas/commit/95f34160) | `included` | `DONE (adapted)` | Cleanup ender pearls: always track ender pearls on `ServerPlayer` and remove `restoreVanillaEnderPearlBehavior` toggle |
| [`4ad5c341`](https://github.com/CraftCanvasMC/Canvas/commit/4ad5c341) | `included` | `DONE (adapted)` | Fix JSON-RPC server with region threading (tick on global tick, extract `SaveAllCommand#triggerSaveEverything`, make JSON-RPC services region-aware) |
| [`91776872`](https://github.com/CraftCanvasMC/Canvas/commit/91776872) | `included` | `DONE (adapted)` | Improve `/save-all` command logging with 1-second throttled progress and elapsed completion time |
| [`b107787a`](https://github.com/CraftCanvasMC/Canvas/commit/b107787a) | `included` | `DONE (adapted)` | Add `disableLocatorBarInAllWorlds` config option to globally disable the locator bar rewrite |
| [`d3519838`](https://github.com/CraftCanvasMC/Canvas/commit/d3519838) | `included` | `DONE (adapted)` | Fully exit `FoliaWatchdogThread` on shutdown and make `TickRegionScheduler` tick rate fields `volatile` |
| [`be3e6546`](https://github.com/CraftCanvasMC/Canvas/commit/be3e6546) | `included` | `DONE (adapted)` | Extract `set*Raw` helper methods in `PlayerTeam` (adapted for 26.1.2 `TeamData` and `ChatFormatting`) |
| [`2b498431`](https://github.com/CraftCanvasMC/Canvas/commit/2b498431) | `included` | `DONE (adapted)` | Fail hard on `PlayerList#saveAll` player save crashes with player name, crash category, and UUID details |
| [`97d6fd44`](https://github.com/CraftCanvasMC/Canvas/commit/97d6fd44) | `included` | `DONE` | Use `Maps.newConcurrentMap()` for `LevelStorageSource.LevelStorageAccess#resources` (#272) |
| [`0b867e60`](https://github.com/CraftCanvasMC/Canvas/commit/0b867e60) | `included` | `DONE (adapted)` | Fixup autosave dirty tracking in `EnderPearls`, rename `isShuttingDown`, and restore `CustomBossEvent#setPlayers` under `playerLock` |
| [`9584ea5c`](https://github.com/CraftCanvasMC/Canvas/commit/9584ea5c) | `included` | `DONE` | Cap uncapped `/enchant` level at 255 to prevent extreme-level oddities |
| [`4920e986`](https://github.com/CraftCanvasMC/Canvas/commit/4920e986) | `included` | `DONE` | Fix `ActivityArrayMap#hashCode()` (#279) so map/entry hashing uses `Activity` key hash consistently with `equals()` |
| [`b726918f`](https://github.com/CraftCanvasMC/Canvas/commit/b726918f) | `included` | `DONE` | Add old `pearls.dat` saved-data migration (#276) so legacy pearl files wrap under `data` without losing pearls |
| [`ed2a35d0`](https://github.com/CraftCanvasMC/Canvas/commit/ed2a35d0) | `included` | `DONE (adapted)` | Schedule `WorldShutdownThread` uncaught exceptions to global tick and make `Entity` teleport origin/destination fields `volatile` |
| [`d5553b6f`](https://github.com/CraftCanvasMC/Canvas/commit/d5553b6f) | `included` | `DONE (adapted)` | Allow global tick thread to own disconnecting `ServerPlayer` during `Scoreboard` operations via `tryThreadCheckScoreHolder` |
| [`989ae18b`](https://github.com/CraftCanvasMC/Canvas/commit/989ae18b) | `included` | `DONE` | Fix `EntitySelector#addEntities` tripping region thread checks when selection AABB exceeds region bounds |
| [`98102b62`](https://github.com/CraftCanvasMC/Canvas/commit/98102b62) | `included` | `DONE` | Fix tamable entity cross-region teleports to owners (`TamableAnimal#canTeleportTo` `getBlockStateIfLoaded` + `TickThread.isTickThreadFor`) |
| [`332533c7`](https://github.com/CraftCanvasMC/Canvas/commit/332533c7) | `included` | `DONE (adapted)` | Fix non-player `LivingEntity` waypoint transmitter cast in `RegionThreadingWaypointManager` |
| [`17f40c83`](https://github.com/CraftCanvasMC/Canvas/commit/17f40c83) | `included` | `DONE` | Throw `UnsupportedOperationException` in `MCUtil#ensureMain(String, Supplier)` under region threading |
| [`e5b85ba6`](https://github.com/CraftCanvasMC/Canvas/commit/e5b85ba6) | `included` | `DONE` | Allow async iteration of scoreboard objectives and score access in `Scoreboard` (#294) |
| [`2bef2604`](https://github.com/CraftCanvasMC/Canvas/commit/2bef2604) | `included` | `DONE (adapted)` | Port Folia upstream fixes: `Entity#fixPassengerDesync()` on region tick and disconnect guard for out-of-region teleport accept packets |
| [`14553ed3`](https://github.com/CraftCanvasMC/Canvas/commit/14553ed3) | `included` | `DONE` | Thread-check `PlayerAdvancements#award` / `revoke` and schedule per-player advancement reload in `CraftMagicNumbers#loadAdvancement` |
| [`2624a2dc`](https://github.com/CraftCanvasMC/Canvas/commit/2624a2dc) | `included` | `DONE` | Schedule per-player advancement and recipe reloads in `PlayerList` for `CraftServer#updateResources` |
| [`612d903b`](https://github.com/CraftCanvasMC/Canvas/commit/612d903b) | `included` | `DONE` | Disable `CraftServer#reload` with `UnsupportedOperationException` under region threading |
| [`497a5408`](https://github.com/CraftCanvasMC/Canvas/commit/497a5408) | `included` | `DONE` | Disable `PaperDatapack#setEnabled` with `UnsupportedOperationException` under region threading |
| [`8aba8c2b`](https://github.com/CraftCanvasMC/Canvas/commit/8aba8c2b) | `included` | `DONE (adapted)` | Thread-check `SimpleCriterionTrigger` / `ServerRecipeBook` and schedule cross-region criterion triggers (`LivingEntity`, `ZombieVillager`, `AbstractArrow`, `TargetBlock`, `LightningBolt`, `EnderDragonFight`) |
| [`df0f2ebb`](https://github.com/CraftCanvasMC/Canvas/commit/df0f2ebb) | `included` | `DONE` | Refresh `EnderDragonFight` player list before triggering `SUMMONED_ENTITY` on respawn stage change (#295) |
| [`653a85c5`](https://github.com/CraftCanvasMC/Canvas/commit/653a85c5) | `included` | `DONE` | Disable `CraftServer#reloadData`, `CraftServer#restart`, and `RestartCommand#restart`, remove dead `dispatchCmdAsync`, and add `TickThread` checks to `PaperMobGoals` |
| [`f569db16`](https://github.com/CraftCanvasMC/Canvas/commit/f569db16) | `included` | `DONE` | Use `ConcurrentHashMap` for `PlayerList#playersByName` under region threading (#297) |
| [`8be62a4d`](https://github.com/CraftCanvasMC/Canvas/commit/8be62a4d) | `included` | `DONE` | Remove unneeded `TickThread` check in `CraftPlayer#setScoreboardOverride` |
| [`457ac093`](https://github.com/CraftCanvasMC/Canvas/commit/457ac093) | `included` | `DONE` | Restore vanilla `level.getNearestPlayer` in `NaturalSpawner` instead of reusing chunk-level `closestPlayer` |
| [`d8b03895`](https://github.com/CraftCanvasMC/Canvas/commit/d8b03895) | `included` | `DONE` | Disable `moonrise$executeMidTickTasks()` during `ServerChunkCache#iterateTickingChunksFaster` random-tick iteration |
| [`0edfd9d1`](https://github.com/CraftCanvasMC/Canvas/commit/0edfd9d1) | `included` | `DONE` | Add `regionScheduler.preventExcessiveVelocityMoveOutOfRegion` config and pre-collision velocity guard in `Entity#move` |
| [`28c7ab99`](https://github.com/CraftCanvasMC/Canvas/commit/28c7ab99) | `included` | `DONE` | Throw `IllegalStateException` in `Entity#canvas$ensureCanTeleportAsync` when teleporting a `ServerPlayer` during login or logout |
| [`843d9d71`](https://github.com/CraftCanvasMC/Canvas/commit/843d9d71) | `included` | `DONE (adapted)` | Null-check `PlayerScores#get(objective)` before wrapping in `ReadOnlyScore` in `Scoreboard#getPlayerScoreInfo` |
| [`f404f274`](https://github.com/CraftCanvasMC/Canvas/commit/f404f274) | `included` | `DONE` | Remove duplicate `TickThread` check in `CraftWorld#createExplosion` |
| [`73bef3f8`](https://github.com/CraftCanvasMC/Canvas/commit/73bef3f8) | `included` | `DONE` | Remove unused dead-code `MinecraftServer#haltCurrentRegion()` method |
| [`992acfc9`](https://github.com/CraftCanvasMC/Canvas/commit/992acfc9) | `included` | `DONE` | Restore read-only `/datapack list` and `/datapack list enabled` without reloading `PackRepository` |
| [`caecb9e0`](https://github.com/CraftCanvasMC/Canvas/commit/caecb9e0) | `included` | `DONE` | Add `entities.experienceOrbsImmuneToExplosions` world config and `ExperienceOrb#isInvulnerableToBase` override |
| [`0c7cdcea`](https://github.com/CraftCanvasMC/Canvas/commit/0c7cdcea) | `included` | `DONE` | Fix `BiomeManager#getBiome` pruning lower-bound calculation (`minDistanceX/Y/Z` with `<=`) (#311) |
| [`72e34530`](https://github.com/CraftCanvasMC/Canvas/commit/72e34530) | `included` | `DONE (adapted)` | Handle missing `"level"` entry gracefully in `EnderPearls.Pearl#spawn()` instead of throwing |
| [`29615ea1`](https://github.com/CraftCanvasMC/Canvas/commit/29615ea1) | `included` | `DONE` | Skip `conn.tick()` when `conn.handleConnectionDisconnectOnNextTick` is set in `RegionizedServer` and `RegionizedWorldData` |
| [`0530aafa`](https://github.com/CraftCanvasMC/Canvas/commit/0530aafa) | `included` | `DONE (adapted)` | Add `@io.canvasmc.canvas.Unsupported` annotation and mark unsupported Bukkit/Paper APIs (`Datapack#setEnabled`, `Server#reload*`/`unloadWorld`, `ServerTickManager`, `BukkitScheduler`, `Entity#teleport`, `World#getTickableTileEntityCount`) |
| [`990ca258`](https://github.com/CraftCanvasMC/Canvas/commit/990ca258) | `included` | `DONE (adapted)` | Improve non-player waypoint handling: concurrent sets in `RegionThreadingWaypointManager`, cached volatile transmit/receive ranges, volatile `Entity#visibleByDefault`, and `CraftPlayer#canSeeNMS` |
| [`a6c8e792`](https://github.com/CraftCanvasMC/Canvas/commit/a6c8e792) | `included` | `DONE (adapted)` | Port Folia upstream fix: private `ReferenceList<Connection>` with `hasConnection`/`addConnection`/`removeConnection` + flush suspend/resume in `MinecraftServer#tickChildren` |
| [`4addbe88`](https://github.com/CraftCanvasMC/Canvas/commit/4addbe88) | `included` | `DONE` | Fix waypoint jitteriness: make `updateWaypointCache()` public and restore live `getAttributeValue` checks in `isTransmittingWaypoint()` / `isReceivingWaypoints()` |
| [`6a4e150e`](https://github.com/CraftCanvasMC/Canvas/commit/6a4e150e) | `included` | `DONE (adapted)` | Pull Leaf 216 (#312): add `networking.flushLocationWhileKnockback` config to flush player channels and sync location on knockback |
| [`9d9403bc`](https://github.com/CraftCanvasMC/Canvas/commit/9d9403bc) | `included` | `DONE` | Guard delayed leash restore in `Leashable#restoreLeashFromSave` with `TickThread.isTickThreadFor` |
| [`649a3c36`](https://github.com/CraftCanvasMC/Canvas/commit/649a3c36) | `included` | `DONE` | Exempt `EnderDragon` from `ServerEntity` velocity-packet filter so summoned dragons don't flap abnormally fast |
| [`2d8cd129`](https://github.com/CraftCanvasMC/Canvas/commit/2d8cd129) | `included` | `DONE` | Use `minecraft:tp` namespace in `/tps` click-to-teleport commands in `CommandServerHealth` |
| [`9ad41deb`](https://github.com/CraftCanvasMC/Canvas/commit/9ad41deb) | `included` | `DONE` | Schedule `BRED_ANIMALS` criterion trigger and `ANIMALS_BRED` stat in `Animal` and `Turtle` onto player task scheduler |
| [`66e84257`](https://github.com/CraftCanvasMC/Canvas/commit/66e84257) | `included` | `DONE` | Use `ServerLevel#getLocalPlayers` in `LightningBolt` and `EnderDragonFight#updatePlayers()` instead of global `getPlayers` + `TickThread` filter |
| [`021409f8`](https://github.com/CraftCanvasMC/Canvas/commit/021409f8) | `included` | `DONE` | Schedule `BRED_ANIMALS` criterion trigger and `ANIMALS_BRED` stat in `Fox.FoxBreedGoal#breed()` onto player task scheduler |
| [`3c1f3d15`](https://github.com/CraftCanvasMC/Canvas/commit/3c1f3d15) | `included` | `DONE` | Pass `entityPlayer` lambda parameter instead of outer `player` in `PlayerList#reloadAdvancementData()` and `reloadRecipes()` |
| [`8ecc784d`](https://github.com/CraftCanvasMC/Canvas/commit/8ecc784d) | `included` | `DONE` | Restore safe End portal falling-block duplication (#307) via source-side continuation entity when `allow-unsafe-end-portal-teleportation` is enabled |
| [`52c9f1f6`](https://github.com/CraftCanvasMC/Canvas/commit/52c9f1f6) | `included` | `DONE` | Stop mob navigation in `Mob#removeAfterChangingDimensions()` on async teleport |
| [`6836f455`](https://github.com/CraftCanvasMC/Canvas/commit/6836f455) | `included` | `DONE (adapted)` | Add `EntityRegionTransferState` tracking, `TickThread#getEntityContext` / `ThreadViolationException` verbose thread checks, and `WorldShutdownThread` transfer-state integration (#306) |
| [`ef4570e0`](https://github.com/CraftCanvasMC/Canvas/commit/ef4570e0) | `included` | `DONE` | Remove redundant `TickGuard` check in `ServerLevel#addEntity` (already checked in `ServerEntityLookup`) |
| [`9e963f25`](https://github.com/CraftCanvasMC/Canvas/commit/9e963f25) | `included` | `DONE` | Extend `EntityRegionTransferState.AbstractTransferState#toString()` to include extra info and full calltrace |
| [`86aa9cb1`](https://github.com/CraftCanvasMC/Canvas/commit/86aa9cb1) | `included` | `DONE` | Clear `EntityRegionTransferState` in `Entity#teleportAsync` when `TeleportValidationException` precheck fails |
| [`a1943fae`](https://github.com/CraftCanvasMC/Canvas/commit/a1943fae) | `included` | `DONE` | Pass `entityPearl` instead of `player` to `eventEntityDamager` in `ThrownEnderpearl#attemptTeleport` and clean up region-threading diff |
| [`71fb6726`](https://github.com/CraftCanvasMC/Canvas/commit/71fb6726) | `included` | `DONE (adapted)` | Refactor Folia end credits fix: `END_CREDITS` ticket, `RespawnArgs` / `respawnPart2`, and region-queued `exitEndCredits()` |
| [`eae884e3`](https://github.com/CraftCanvasMC/Canvas/commit/eae884e3) | `included` | `DONE (adapted)` | Track `endCreditsPlayers` in `RegionizedWorldData` (merge/split + packetProcessor drain in `MinecraftServer`) and remove global-tick `CraftPlayer` workaround |
| [`11f9083d`](https://github.com/CraftCanvasMC/Canvas/commit/11f9083d) | `included` | `DONE` | Thread-check `PathNavigation#createPath` targets and `PathNavigation#tick` next position so mobs don't delete when pathing out of region |
| [`62451aa1`](https://github.com/CraftCanvasMC/Canvas/commit/62451aa1) | `included` | `DONE` | Port Folia upstream fixes: `TickThread` guards in `RedstoneWireTurbo#breadthFirstWalk` and `GameEventDispatcher#post` |
| [`a7d7a7b6`](https://github.com/CraftCanvasMC/Canvas/commit/a7d7a7b6) | `included` | `DONE (adapted)` | Add `/canvas mobcaps get|set|reset <category> [value]` subcommand + `StringSuggestionProvider` + `CraftServer#spawnCategoryLimit` AT |
| [`54115b94`](https://github.com/CraftCanvasMC/Canvas/commit/54115b94) | `included` | `DONE` | Use `upper` in `MobCapsSubCommand` `SpawnCategory.valueOf(upper)` parsing (folded with `a7d7a7b6`) |
| [`e63c4aa7`](https://github.com/CraftCanvasMC/Canvas/commit/e63c4aa7) | `included` | `DONE` | Add `-DCanvas.isRunningInIDE` system property override for `SharedConstants#IS_RUNNING_IN_IDE` (#332) |
| [`42ab9439`](https://github.com/CraftCanvasMC/Canvas/commit/42ab9439) | `included` | `DONE (adapted)` | Synchronize `TicketHolder#pop()`/`propagate()`, consume pending `canvas$saveAllTicket` in `TickRegions#onRegionDestroy`, and check dead regions in `CraftServer` world-unload waiter |
| [`0dfaf2e0`](https://github.com/CraftCanvasMC/Canvas/commit/0dfaf2e0) | `included` | `DONE (adapted)` | Catch `Throwable` instead of `Exception` around `conn.tick()` in `RegionizedServer` and `RegionizedWorldData` |
| [`3e7736fa`](https://github.com/CraftCanvasMC/Canvas/commit/3e7736fa) | `included` | `DONE (adapted)` | Port Folia #278: per-region `EnvironmentAttributeSystem` sampler cloning (`AttributeTrackSampler#copy()`, `RegionizedWorldData#attributeSamplers`, global tick `invalidateTickCache()`) |
| [`902d2611`](https://github.com/CraftCanvasMC/Canvas/commit/902d2611) | `included` | `DONE (adapted)` | Track waypoint transmitters before `isLocatorBarDisabled()` early return and guard `remakeConnections()` in `RegionThreadingWaypointManager` |
| [`2d9de2ea`](https://github.com/CraftCanvasMC/Canvas/commit/2d9de2ea) | `included` | `DONE (adapted)` | Fix `RegionProfiler.STATE` check-then-get NPE races and restore thread interrupt flag in `FoliaWorldInfoProvider` |
| [`1862e7ff`](https://github.com/CraftCanvasMC/Canvas/commit/1862e7ff) | `included` | `DONE (adapted)` | Spark `FoliaWorldInfoProvider` race & interrupt fixes (folded with `2d9de2ea`) |
| [`87aa9217`](https://github.com/CraftCanvasMC/Canvas/commit/87aa9217) | `included` | `DONE (adapted)` | Mark `AffinitySchedulerThreadPool.ScheduledState#ownedBy` `volatile` for cross-thread visibility in `notifyTasks()` |
| [`5f5bb692`](https://github.com/CraftCanvasMC/Canvas/commit/5f5bb692) | `included` | `DONE` | Use `buildInfo.buildNumber().orElse(-1)` in `Metrics.java` so dev builds without a build number fall back to `"DEV"` instead of throwing `NoSuchElementException` |

---

## Performance (6)

| Upstream | Commit | Status | Summary |
|---|---|---|---|
| [`bf8f7378`](https://github.com/CraftCanvasMC/Canvas/commit/bf8f7378) | `included` | `DONE (adapted)` | Significantly improve autosave and `/save-all` command (async `SavedDataStorage#saveSpecific` for scoreboards/stopwatches and cleaner regionized save flow) |
| [`5d3c0856`](https://github.com/CraftCanvasMC/Canvas/commit/5d3c0856) | `included` | `DONE (adapted)` | Use Paper's cached `volatile locatorBarEnabled` flag in `RegionThreadingWaypointManager` instead of per-call gamerule lookups |
| [`565ad42d`](https://github.com/CraftCanvasMC/Canvas/commit/565ad42d) | `included` | `DONE` | Optimize `EnderPearls#equals` and `#hashCode` (avoid varargs `Objects.hash` allocation and redundant class check) |
| [`9435110b`](https://github.com/CraftCanvasMC/Canvas/commit/9435110b) | `included` | `DONE` | Add identity fast-path (`o == this`) to `EnderPearls.Pearl#equals` |
| [`a806b29f`](https://github.com/CraftCanvasMC/Canvas/commit/a806b29f) | `included` | `DONE` | Optimize treasure map structure locating in `ChunkGenerator` (search at `maxSearchRadius` directly instead of scanning every ring) |
| [`45a770dd`](https://github.com/CraftCanvasMC/Canvas/commit/45a770dd) | `included` | `DONE` | Make treasure map locating optimization configurable (`chunkSystem.optimizeTreasureMapLocating`, default `false`) |

---

## Deferred (11)

| Upstream | Status | Reason | Summary |
|---|---|---|---|
| [`c80c0004`](https://github.com/CraftCanvasMC/Canvas/commit/c80c0004) | `DEFERRED` | Temporarily skipped (deferred to end of stream): PR #264 squash of `b6d291de` Vanilla command-execution rewrite; planned to adopt last. | Improve command execution in region threading (#264) |
| [`d64886d6`](https://github.com/CraftCanvasMC/Canvas/commit/d64886d6) | `DEFERRED` | Temporarily skipped (deferred to end of stream): direct follow-up to `b6d291de` (`AbstractCommandExecution.java`); will be adopted together with `b6d291de`. | If scheduling failed run callback |
| [`66e05fb3`](https://github.com/CraftCanvasMC/Canvas/commit/66e05fb3) | `DEFERRED` | Temporarily skipped (deferred to end of stream): direct follow-up to `b6d291de` (`AbstractCommandExecution.java`); will be adopted together with `b6d291de`. | Make CSEs not throw a runtime exception |
| [`381a1757`](https://github.com/CraftCanvasMC/Canvas/commit/381a1757) | `DEFERRED` | Temporarily skipped (deferred to end of stream): direct follow-up to `b6d291de` (`AdvancementCommands` `ExecutionCallbacks` variable rename); will be adopted together with `b6d291de`. | Change ac/pc var names to Vanilla varients |
| [`60523c66`](https://github.com/CraftCanvasMC/Canvas/commit/60523c66) | `DEFERRED` | Temporarily skipped (deferred to end of stream): removes `ensureGlobalTickThread` guard in `BossBarCommands#getBossBar` introduced by `b6d291de` (not present in 26.1.2). | Remove bossbar fetch thread check |
| [`ba7618ec`](https://github.com/CraftCanvasMC/Canvas/commit/ba7618ec) | `DEFERRED` | Temporarily skipped (deferred to end of stream): structural refactor renaming base patches (`0005`–`0009`) and moving fields to `CanvasRegionizedWorldData`. | Move our regionized data to CanvasRegionizedWorldData type |
| [`16768923`](https://github.com/CraftCanvasMC/Canvas/commit/16768923) | `DEFERRED` | Temporarily skipped (deferred to end of stream): direct follow-up to `b6d291de` (`AbstractCommandExecution.java`); will be adopted together with `b6d291de`. | Fix typo |
| [`5c11f22b`](https://github.com/CraftCanvasMC/Canvas/commit/5c11f22b) | `DEFERRED` | Temporarily skipped (deferred to end of stream): direct follow-up to `b6d291de` (`AbstractCommandExecution.java`); will be adopted together with `b6d291de`. | Improve error handling in ACE API |
| [`3697b18a`](https://github.com/CraftCanvasMC/Canvas/commit/3697b18a) | `DEFERRED` | Temporarily skipped (deferred to end of stream): direct follow-up to `b6d291de` (`AbstractCommandExecution.java`); will be adopted together with `b6d291de`. | Use BlockPos.containing instead of casting x/z to integers |
| [`7aed2223`](https://github.com/CraftCanvasMC/Canvas/commit/7aed2223) | `DEFERRED` | Temporarily skipped (deferred to end of stream): direct follow-up to `b6d291de` (`AbstractCommandExecution.java`); will be adopted together with `b6d291de`. | Remove unused import |
| [`b6d291de`](https://github.com/CraftCanvasMC/Canvas/commit/b6d291de) | `DEFERRED` | Temporarily skipped (deferred to end of stream): large (~4,000-line) Vanilla command-execution rewrite across `0004-Fixup-Region-Threading.patch`; planned to adopt last. | Improve Vanilla command execution with region threading |

---

## Skipped (44)

| Upstream | Status | Reason | Summary |
|---|---|---|---|
| [`052303e0`](https://github.com/CraftCanvasMC/Canvas/commit/052303e0) | `SKIP` | Comment-only cleanup; no code change. | Clean comment |
| [`454bf18f`](https://github.com/CraftCanvasMC/Canvas/commit/454bf18f) | `ALREADY-PRESENT` | Already backported in `c089fbc5` (`-DCanvas.AggressiveChunkSystem` / `AGGRESSIVE_VARIANT` in `MoonriseCommon`). | Make aggressive chunk system configurable and disabled by default |
| [`63da288c`](https://github.com/CraftCanvasMC/Canvas/commit/63da288c) | `ALREADY-PRESENT` | Already backported in `ver/26.1.2` basis (`abd7a65b` precipitation opt fixes). | Remove broken precipitation optimization |
| [`b3b09576`](https://github.com/CraftCanvasMC/Canvas/commit/b3b09576) | `ALREADY-PRESENT` | Already backported in `ver/26.1.2` basis (`abd7a65b` precipitation opt fixes). | Remove isRaining early-return in precipitation optimizations |
| [`a6c7b343`](https://github.com/CraftCanvasMC/Canvas/commit/a6c7b343) | `SKIP` | Only contains Paper 26.2 API adaptations (`TeleportTransition.PassengerTeleportationMode`, `EndGatewayBlock#withCause()`, `PaperMSPTCommand`); no new Folia fixes for 26.1.2. | Update Upstream (Paper & Folia) |
| [`28c39aec`](https://github.com/CraftCanvasMC/Canvas/commit/28c39aec) | `SKIP` | Breaking removal of legacy default-respawn-world config; not a bugfix or perf optimization, kept for 26.1.2 config compatibility. | Remove config that no longer is applicable |
| [`bf8da26e`](https://github.com/CraftCanvasMC/Canvas/commit/bf8da26e) | `SKIP` | Prep for 26.2 Affinity scheduler rewrite that removes existing 26.1.2 `midTickTasks`/`workStealing` config toggles. | Remove mid tick tasks and work stealing configs, keep enabled |
| [`6390316b`](https://github.com/CraftCanvasMC/Canvas/commit/6390316b) | `SKIP` | Large 15-file removal of C2ME/structure chunkgen opts and config keys (#292); kept in 26.1.2 to preserve config compatibility. | Remove ineffective chunkgen opts (#292) |
| [`0d4958ba`](https://github.com/CraftCanvasMC/Canvas/commit/0d4958ba) | `SKIP` | Fixes NPE in 26.2 `CanvasRegionizedWorldData` refactor; 26.1.2 `Projectile.java:67-68` already null-checks `getCurrentWorldData()` directly. | Fix nullable canvasWorldData in Projectiles (#314) |
| [`41de6d49`](https://github.com/CraftCanvasMC/Canvas/commit/41de6d49) | `SKIP` | Targets Paper 26.2 netty task-scheduling helper not present in 26.1.2; 26.1.2 `Connection.java` already carries Folia queue-and-flush guards. | Fix Folia packet ordering issue with latest upstream |
| [`ad63055e`](https://github.com/CraftCanvasMC/Canvas/commit/ad63055e) | `SKIP` | Only modifies Paper 26.2 netty task helper (absent in 26.1.2) and equivalent `flushingQueue` CAS refactor; no new Folia bugfix for 26.1.2. | Update Upstream (Folia & Paper) |
| [`a9553e44`](https://github.com/CraftCanvasMC/Canvas/commit/a9553e44) | `SKIP` | Upstream logo patch formatting only; no functional change. | Modify logo update patch to match upstream formatting |
| [`63d2b8b8`](https://github.com/CraftCanvasMC/Canvas/commit/63d2b8b8) | `SKIP` | Upstream logo patch test fix only; no functional change. | Fix logo patch test failure (#323) |
| [`27c56222`](https://github.com/CraftCanvasMC/Canvas/commit/27c56222) | `SKIP` | Upstream bStats metrics addition only; no functional fix or optimization. | Add scheduler type to BSTATs metrics |
| [`96005900`](https://github.com/CraftCanvasMC/Canvas/commit/96005900) | `SKIP` | Upstream version-command branding string tweak only; no functional fix. | Better naming when build number isnt present in version command |
| [`e197fc98`](https://github.com/CraftCanvasMC/Canvas/commit/e197fc98) | `ALREADY-PRESENT` | Already present in `ServerLevel.java:1884` (`4d768944` uses `getLocalPlayers()` in `destroyBlockProgress`). | Dont send block destroy progress packet to out of region players |
| [`ddc374bb`](https://github.com/CraftCanvasMC/Canvas/commit/ddc374bb) | `ALREADY-PRESENT` | Already present in `Creaking.java:153,245-254` (`40869a61` `Creaking.java.patch` has identical `TickThread.isTickThreadFor` guards). | Folia fix for Creaking mobs |
| [`2f391488`](https://github.com/CraftCanvasMC/Canvas/commit/2f391488) | `SKIP` | 26.2-specific outdated AT cleanup (`[ci-skip]`); 26.1.2 patches still rely on existing AT entries. | [ci-skip] remove outdated ATs |
| [`4944078a`](https://github.com/CraftCanvasMC/Canvas/commit/4944078a) | `SKIP` | Branch commit duplicated by PR #268 squash commit `4c842889` (`Pull Folia#391 (#268)`). | Pull Folia#391 |
| [`f7eb5590`](https://github.com/CraftCanvasMC/Canvas/commit/f7eb5590) | `ALREADY-PRESENT` | Already backported in `ver/26.1.2` basis (`453a372d` restoration of Paper `enablePlayerCollisions` config). | Fix the Paper enablePlayerCollisions option (#266) |
| [`ba4eae7f`](https://github.com/CraftCanvasMC/Canvas/commit/ba4eae7f) | `SKIP` | Patch-file numbering reorder only (`[ci-skip]`); no code change. | [ci-skip] reorder some patches |
| [`e56b0c88`](https://github.com/CraftCanvasMC/Canvas/commit/e56b0c88) | `SKIP` | Comment-only note about wandering traders; no code change. | Add note about wandering traders |
| [`316db7eb`](https://github.com/CraftCanvasMC/Canvas/commit/316db7eb) | `SKIP` | Comment-only TODO removal; no code change. | Remove TODO on world clocks |
| [`605253bf`](https://github.com/CraftCanvasMC/Canvas/commit/605253bf) | `ALREADY-PRESENT` | Already present in `ver/26.1.2` basis (`02195868` FancyNPCs `ClientboundUpdateAttributesPacket` fix). | Update upstream (ver/26.1.2) |
| [`e637ef9a`](https://github.com/CraftCanvasMC/Canvas/commit/e637ef9a) | `SKIP` | 2-line javadoc-only fixup (`[ci-skip]`); no functional change. | [ci-skip] fixup javadoc for Util#getLevelName |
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
