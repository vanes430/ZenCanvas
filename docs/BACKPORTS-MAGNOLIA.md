# MagnoliaLLC/Canvas (`upstream/ver/26.3..magnolia/main`) Read-Only Audit for ZenCanvas 26.1.2

[Docs home](README.md) · [Backports](BACKPORTS.md) · [Quick feature](QUICK_FEATURE.md) · [Leaf](BACKPORTS-LEAF.md) · [DivineMC](BACKPORTS-DIVINEMC.md) · [Lophine](BACKPORTS-LOPHINE.md) · [26.2](BACKPORTS-26.2.md) · [26.2 commands](BACKPORTS-26.2-COMMANDS.md) · [26.2 regionized data](BACKPORTS-26.2-REGIONIZED-DATA.md) · [26.3](BACKPORTS-26.3.md) · [26.4](BACKPORTS-26.4.md) · [Magnolia](BACKPORTS-MAGNOLIA.md) · [Redstone audit](REDSTONE-THREAD-AUDIT.md)

> **Scope**: `git log --reverse --oneline upstream/ver/26.3..magnolia/main` contains **291 total commits**:
> - **67 upstream Canvas `dev/26.4` base port commits** (`bcb266b4..b8fb1e95`, authors Dueris & Toffikk) — MC 26.4-rc-1 port, Paper upstream bumps, AT fixups, and 4 small upstream Canvas commits (`6022b64a`, `31f55e0b`, `43e2e9a5`, `b8fb1e95`).
> - **224 custom MagnoliaLLC commits** (`5d727285..24839617`, M#001–M#224, authored by RootBeer + `1ccdff76` Extended View Distance).
>
> Every single commit below was classified by inspecting its actual `git show <hash> --stat` and `git show <hash>` diff, cross-checked against ZenCanvas 26.1.2 (`origin/master`).
>
> **December 2026 refresh:** MagnoliaLLC/Canvas later rewrote `main` (old hashes from this audit, including `24839617`, no longer exist in the upstream repository). The historical M#001–M#224 audit below is kept verbatim; the new commits after the audited tail are tracked in [December 2026 Refresh](#december-2026-refresh-main--1d8933ec-m225m231) at the bottom.

## All 224 Custom MagnoliaLLC Commits (M#001–M#224)

| # | Hash | Category | Summary & Diff-Verified Reason |
|---|---|---|---|
| M#001 | `5d727285` | SKIP / ALREADY-PRESENT | Paper 26.4 upstream ref bump & patch context refresh only |
| M#002 | `6e687814` | SKIP / ALREADY-PRESENT | Paper 26.4 `paperRef` bump in `gradle.properties` only |
| M#003 | `9810b570` | FIX (`DONE`) | World unload hangs on plugin teleports & loses players in transit (`0004-Region-Threading.patch`); sends in-transit players back on region stop |
| M#004 | `e55e13ea` | PERFORMANCE (`DONE`) | Replaces `LongOpenHashSet` with flat bitset/bounds array in `PoiAccess` BFS & `PoiManager` |
| M#005 | `10b9fad7` | PERFORMANCE (`DONE`) | Short-circuits `PoiCompetitorScan` job-site POI lookup if no nearby villager claims it |
| M#006 | `7f9a6aa7` | PERFORMANCE (`DONE`) | Counts mobs for `NaturalSpawner` from region loaded entities instead of scanning chunk slices |
| M#007 | `5237f8aa` | PERFORMANCE (`DONE`) | Configures `FlushConsolidationHandler` with `consolidateWhenNoReadInProgress=true` in `ServerConnectionListener` |
| M#008 | `4696cd4d` | PERFORMANCE (`DONE`) | Replaces `Object2IntOpenHashMap<MobCategory>` with `int[]` indexed by ordinal in `LocalMobCapCalculator` |
| M#009 | `8e00beb5` | PERFORMANCE (`DONE`) | Iterates `EquipmentSlot.VALUES` directly in `EnchantmentHelper#tickEffects`, skipping empty/no-tick items |
| M#010 | `59b0fd4d` | PERFORMANCE (`DONE`) | Checks `this.effects.has(...)` before building `LootContext` in `Enchantment` effect methods |
| M#011 | `d26ec87b` | PERFORMANCE (`DONE`) | Replaces allocating `BlockPos.betweenClosed` in `BlockGetter#forEachBlockIntersectedBetween` with `MutableBlockPos` |
| M#012 | `8b413e09` | PERFORMANCE (`DONE`) | Pre-sizes `Sensing` `seen`/`unseen` `IntOpenHashSet(2)` to reduce per-mob memory |
| M#013 | `9fe09bc4` | PERFORMANCE (`DONE`) | Removes redundant `data.copy()` in `ClientboundLightUpdatePacketData` |
| M#014 | `3d6e7d5c` | PERFORMANCE (`DONE`) | Computes `WaypointTransmitter` azimuth directly with scalar math instead of `Vec3` allocations |
| M#015 | `0edcc51e` | PERFORMANCE (`DONE`) | Caches anti-xray codecs & reads chunk section palettes without codec overhead in `SerializableChunkData` |
| M#016 | `cc0cf01c` | PERFORMANCE (`DONE`) | Reuses `level.palettedContainerFactory()` instead of recreating in `LevelChunk` constructor |
| M#017 | `1c458a54` | PERFORMANCE (`DONE`) | Fast-paths `AdventureComponent#equals` by comparing `.adventure` before `deepConverted()` |
| M#018 | `faba7a60` | PERFORMANCE (`DONE`) | Replaces `computeIfAbsent` lambda allocation per fluid hole check in `FlowingFluid` |
| M#019 | `f77eb02a` | PERFORMANCE (`DONE`) | Caches `suckInAction` `BooleanSupplier` lambda on `HopperBlockEntity` |
| M#020 | `3c7344b6` | PERFORMANCE (`DONE`) | Skips `NaturalSpawner` entity counting in `ServerChunkCache` when mob spawning is disabled or no local players |
| M#021 | `411a4e96` | PERFORMANCE (`DONE`) | Avoids blocking region threads on Netty futures when switching protocols / closing `Connection` |
| M#022 | `a86f377d` | FIX (`DONE`) | Adds `canvas$ticksAwaitingClient` timeout in `ServerConfigurationPacketListenerImpl` to disconnect stalled clients |
| M#023 | `4200d42e` | PERFORMANCE (`DONE`) | Caches per-`ServerLevel` predicate of entity types with biome spawn costs to skip `NaturalSpawner` lookups |
| M#024 | `c8e2ce0b` | PERFORMANCE (`DONE`) | Fast-paths `CraftItemStack#hasItemMeta()` without constructing/comparing full `ItemMeta` |
| M#025 | `d3ae07c6` | PERFORMANCE (`DONE`) | Guards `unpackLootTable(null)` with `this.lootTable != null` in `RandomizableContainerBlockEntity#getItem` |
| M#026 | `1f73905c` | FEATURE / CUSTOM (`SKIP`) | Skips `TicketType.PORTAL` chunk loading for non-player entities without player passengers (changes vanilla chunkloader behavior) — not in this tree (vanilla portal-ticket behavior retained) |
| M#027 | `f076e559` | FIX (`SKIP`) | Preserves fallback component in `AdventureCodecs` `OBJECT_CONTENTS_MAP_CODEC` (Adventure 5.2+ only; 26.1.2 uses Adventure 4.26.1 without `ObjectComponent#fallback()`) |
| M#028 | `a383196c` | FIX (`DONE`) | Fixes vehicles retaining stale passengers after cross-region/dismount transitions (`Entity` & `0004-Region-Threading.patch`) |
| M#029 | `f08f41b6` | FIX (`DONE`) | Lazily creates console `CommandSourceStack` if `input.source.getLevel() == null` in `DedicatedServer` |
| M#030 | `f29773ff` | PERFORMANCE (`DONE`, PR #44, issue #36) | Bitmask-indexes `PoiType` per `PoiChunk`/`PoiSection` (`PoiTypeMasks`) to skip non-matching POI sections |
| M#031 | `4a3c4fe6` | PERFORMANCE (`DONE`) | Replaces class-map lookups in `ChunkEntitySlices`/`EntityLookup` with `EntityClassIndex` array indexing |
| M#032 | `276e7d94` | PERFORMANCE (`DONE`) | Skips mob cap counting on ticks where `NaturalSpawner.canvas$anySpawnDue(...)` is false |
| M#033 | `dfaf1b37` | PERFORMANCE (`DONE`) | Tracks per-chunk `short[]` ticking block counts to skip empty sections during random ticks |
| M#034 | `83bf395b` | SKIP / ALREADY-PRESENT | Caches `canvas$worldState` on `BlockEntity`; later reverted by M#174 (`f725c14c`) |
| M#035 | `776913b3` | PERFORMANCE (`DONE`) | Adds `CraftPlayer#canvas$canSeeChunkMapUpdate` reading `entity.visibleByDefault` directly in `ChunkMap` |
| M#036 | `5c202d0b` | PERFORMANCE (`DONE`) | Caches `NearbyPlayers.TrackedChunk` on tracked entities in `ChunkMap` with removal flag |
| M#037 | `fb3537a2` | PERFORMANCE (`DONE`) | Caches `canvas$fullChunk` on `NewChunkHolder` / `LevelChunk` to avoid repeated full-status lookups |
| M#038 | `fb49096b` | PERFORMANCE (`DONE`) | Precomputes `canvas$mobJumpHeight` once in `WalkNodeEvaluator#prepare` per pathfinding search |
| M#039 | `18ebf207` | PERFORMANCE (`DONE`) | Caches configured behavior tick rate table lookup in `Behavior` |
| M#040 | `990716d8` | PERFORMANCE (`DONE`) | Checks replaceable horizontal sides before running `FlowingFluid` slope search |
| M#041 | `761f9ad7` | PERFORMANCE (`DONE`) | Lazily loads `chunk.getSections()` in `ServerLevel#tickChunk` only when a section has ticking blocks |
| M#042 | `ad9ba7a1` | PERFORMANCE (`DONE`) | Skips `getBiome` in `ServerLevel#tickPrecipitation` when clear weather has no water source below top |
| M#043 | `f2859f70` | PERFORMANCE (`DONE`) | Replaces `EnumMap` with `WrappedGoal[]` array and skips no-op bookkeeping in `GoalSelector` |
| M#044 | `0dc62241` | PERFORMANCE (`DONE`) | Uses `ClassValue<Boolean>` to skip `checkInsideBlocks` when no block in swept area overrides `entityInside` |
| M#045 | `862fa97e` | PERFORMANCE (`DONE`) | Checks `this.getRemainingFireTicks() > 0` before `this.isInRain()` in `Entity` |
| M#046 | `3737a0ba` | PERFORMANCE (`DONE`) | Direct slot reads for `PLAIN_CONTAINERS` (Chest/Barrel/Dispenser/Dropper) in `HopperBlockEntity` |
| M#047 | `cde2a8aa` | FIX (`DONE`) | Moves `Sensor` `TargetingConditions` to per-region `RegionizedWorldData#sensorTargeting` (fixes cross-region mutation) |
| M#048 | `57e88891` | FIX (`DONE`) | Builds `ArmadilloAi` and `WardenAi` `OneShot` behaviors per brain instead of shared static instances (thread-safety) |
| M#049 | `1ccdff76` | SKIP / N/A | Adds Extended View Distance (visual view distance fake chunks) feature (`0006-Extended-View-Distance.patch`) — not in this tree |
| M#050 | `6e7a817f` | SKIP / N/A | Fixes fake chunk caching and light in Extended View Distance feature — Extended View Distance is not in this tree |
| M#051 | `498b63d2` | SKIP / N/A | Fixes fake chunk hollowing and build starvation in Extended View Distance feature — Extended View Distance is not in this tree |
| M#052 | `eb79a811` | SKIP / N/A | Speeds up fake chunk shaping in Extended View Distance feature — Extended View Distance is not in this tree |
| M#053 | `1c764caa` | PERFORMANCE (`DONE`) | Indexes `Brain` memory slots (`canvas$memorySlots`) to skip behaviors whose memory checks fail |
| M#054 | `3e8e2dfc` | FIX (`DONE`) | Keys `Behavior` memory mod-count cache by `Brain` instance (fixes profession-change brain swap mid-loop) |
| M#055 | `2af30170` | PERFORMANCE (`SKIP`) | Skips no-op `ServerEntity` movement packets once entity is settled (`SETTLED_UPDATES = 60`; skipped: requires 26.2+ `MovementPacket`/`MoveSimulationType` APIs, empty 60-tick heartbeat already filtered in 26.1.2) |
| M#056 | `8a28265f` | PERFORMANCE (`DONE`) | Checks `enchantment.effects().has(TICK)` before `matchingSlot(slot)` in `EnchantmentHelper` |
| M#057 | `6a9b28f0` | SKIP / N/A | Reuses `ThreadLocal<int[][]>` block ID scratch arrays in Extended View Distance fake chunk shaping — Extended View Distance is not in this tree |
| M#058 | `30b6fc99` | PERFORMANCE (`SKIP`) | Uses indexed `for` loop instead of iterator over `fluidTrackers` in `EntityFluidInteraction` (skipped: 26.1.2 uses `Reference2ObjectArrayMap#get(fluid)` instead of `fluidTrackers` list) |
| M#059 | `69c62aa8` | PERFORMANCE (`DONE`) | Computes `checkInsideBlocks` pre-check bounding area with scalar coords instead of `AABB` allocations |
| M#060 | `b483819b` | PERFORMANCE (`DONE`) | Reuses single lazy `CanvasSlotCopy` per `AbstractContainerMenu#broadcastChanges()` |
| M#061 | `e093796b` | PERFORMANCE (`DONE`) | Reuses per-region `visited` set and `SlopeDistanceNodeDeque` in `FlowingFluid` slope search |
| M#062 | `38ae8fee` | PERFORMANCE (`DONE`) | Tracks `canvas$neighborDanger` per section to skip pathfinding neighbor danger scans when none exist |
| M#063 | `e2e8290c` | PERFORMANCE (`DONE`, PR #45, issue #37) | Tracks `PatchedDataComponentMap` / `EntityEquipment` dirty state to skip unchanged equipment checks |
| M#064 | `5c62e6c6` | PERFORMANCE (`DONE`, PR #45, issue #37) | Memoizes failed `HopperBlockEntity` push/pull transfers until source or destination container changes |
| M#065 | `7d1cadd7` | PERFORMANCE (`DONE`) | Caches resolved target container on `HopperBlockEntity` while the target block state holds |
| M#066 | `6d4e37ba` | PERFORMANCE (`DONE`) | Adds `ChunkEntitySlices#canvas$noneOfClass` to skip hopper container-entity searches on empty chunks |
| M#067 | `ba145895` | PERFORMANCE (`DONE (adapted)`, PR #40, issue #35) | Skips travel/physics for resting entities while supporting/surrounding chunk sections remain unchanged (ported with M#102 `db6fd381`; adapted for 26.1.2 — no `FRICTION_MODIFIER`/`AIR_DRAG_MODIFIER`, tracks `shouldDiscardFriction()`/`getEffectiveGravity()`) |
| M#068 | `8e061844` | PERFORMANCE (`DONE`) | Defers entity collision push sync to the next tracker update in `Entity#push` |
| M#069 | `9efdfe57` | PERFORMANCE (`DONE`) | Avoids syncing `DATA_AIR_SUPPLY_ID` over network for non-`ServerPlayer` entities |
| M#070 | `eee81340` | PERFORMANCE (`DONE`) | Syncs `Wolf` persistent anger extension only when client copy is about to expire |
| M#071 | `69024d60` | FEATURE / CUSTOM (`SKIP`) | Keeps disarmed `TripWireBlock` static (skips shape updates when `DISARMED` is true) — not in this tree |
| M#072 | `0b09e6e2` | PERFORMANCE (`DONE`) | Introduces `ReusableLZ4BlockOutputStream` to reuse LZ4 compression buffers across chunk saves |
| M#073 | `b90ae343` | PERFORMANCE (`DONE`) | Skips players with empty hidden-entity sets when an entity is removed (`CraftPlayer`) |
| M#074 | `47503041` | PERFORMANCE (`DONE`) | Short-circuits unchanged `AbstractContainerMenu` slots when `lastSlots` & `remoteSlots` both match |
| M#075 | `1edfe0e6` | PERFORMANCE (`SKIP`) | Batches drained `Connection` `PacketSendAction`s into a single Netty event-loop task (`sendPackets`; skipped: already present in 26.1.2 via `batch queued packet writes` / `submitBatch`) |
| M#076 | `8619a97c` | PERFORMANCE (`DONE`) | Overrides `AdventureComponent#tryCollapseToString()` to return plain `TextComponent` without conversion |
| M#077 | `210df9b3` | PERFORMANCE (`DONE`) | Caches `AdventureComponent` -> vanilla `Component` conversions in a weak-key Guava cache (max 8192) |
| M#078 | `fbc733fc` | FIX (`DONE`) | Bounds-checks `index >= tickList.size()` in `ServerLevel` random tick loop when list shrinks mid-tick |
| M#079 | `b7b94032` | FIX (`DONE`) | Re-reads `tickingBlockCounts[sectionIndex]` in `ServerLevel` random tick loop so newly added ticking blocks are eligible |
| M#080 | `33635e5b` | FIX (`DONE`) | Fixes and speeds up light data copying in `CraftChunkSnapshot` / `FeatureHooks#copyLightDataLayer` |
| M#081 | `06ce0361` | PERFORMANCE (`DONE`) | Indexes `WorldConfiguration` despawn ranges by `MobCategory` ordinal in `@PostProcess` |
| M#082 | `e5ca7ac6` | PERFORMANCE (`DONE`) | Checks `canvas$noneTempting()` before searching players/ranges in `TemptGoal` |
| M#083 | `0963d000` | PERFORMANCE (`DONE`) | Schedules each chunk's random ticks by the pick they land on, reducing RNG calls without bias |
| M#084 | `e54de8a1` | PERFORMANCE (`DONE`) | Uses Netty `SingleThreadEventExecutor#lazyExecute` for non-flushed packets in `Connection` |
| M#085 | `506e5951` | PERFORMANCE (`DONE`) | Writes 3- to 5-byte `VarInt` and `VarLong` values in whole words (`writeMedium`/`writeInt`) |
| M#086 | `bedd3083` | PERFORMANCE (`DONE`) | Uses `VarHandle` big-endian view to copy fixed-size `long[]` into heap `FriendlyByteBuf` in one pass |
| M#087 | `22903ae4` | PERFORMANCE (`DONE`) | Assigns registry IDs to `Attribute` for O(1) array lookups in `AttributeMap` and `AttributeSupplier` |
| M#088 | `84ed07f8` | PERFORMANCE (`DONE`) | Caches `maxStackSize` on `PatchedDataComponentMap` to avoid repeated component lookups on `ItemStack` |
| M#089 | `882697bc` | PERFORMANCE (`DONE`) | Skips `getBlockSpeedFactor()` when horizontal delta movement is zero in `Entity#move` |
| M#090 | `0f76b637` | PERFORMANCE (`DONE`) | Skips `LivingEntity#tickEffects` iteration when `activeEffects.isEmpty()` and skips unchanged frozen ticks |
| M#091 | `b89ef49d` | PERFORMANCE (`DONE`) | Caches block entity ticker lookups and indexes `gameEventListenerRegistrySections` in an array on `LevelChunk` |
| M#092 | `01d84ae6` | PERFORMANCE (`DONE`) | Checks `GenericGameEvent.getHandlerList().getRegisteredListeners().length != 0` before allocating event |
| M#093 | `967aefb0` | PERFORMANCE (`DONE`) | Adds `StarLightInterface#isRawBrightnessAtLeast` using already-fetched chunk for grass/mycelium spread |
| M#094 | `4b9218df` | PERFORMANCE (`DONE`) | Precomputes `PISTON_BASE_WITH_MOVING_HEAD_SHAPES` array in `PistonMovingBlockEntity` |
| M#095 | `155234af` | PERFORMANCE (`DONE`) | Short-circuits `ServerLevel#canSpreadFireAround` when `FIRE_SPREAD_RADIUS_AROUND_PLAYER == 0` |
| M#096 | `afbeca8e` | PERFORMANCE (`DONE`) | Reads section `PalettedContainer` palette once per collision scan in `CollisionUtil` |
| M#097 | `c332ff1e` | PERFORMANCE (`DONE`) | Combines `Sensing` `seen`/`unseen` sets into a single `Int2IntOpenHashMap` |
| M#098 | `d769c0a1` | PERFORMANCE (`DONE`) | Passes chunk into `ChunkGenerator#getMobsAt` and stops at first matching structure start |
| M#099 | `f240cbf8` | PERFORMANCE (`DONE`) | Uses section palette predicates to skip block searches (`RemoveBlockGoal`, sensors) through sections that cannot hold target blocks |
| M#100 | `afdf304e` | FIX (`DONE`) | Deduplicates logging/kicking on bursts of out-of-order keepalive responses in `ServerCommonPacketListenerImpl` |
| M#101 | `6764f9db` | PERFORMANCE (`DONE`) | Skips physics for resting `ItemEntity` and caches `SignBlockEntity` update tag until changed |
| M#102 | `db6fd381` | FIX (`DONE`, PR #40, issue #35) | Tracks `canvas$changes` on `LevelChunkSection`/`PalettedContainer` to wake resting mobs on direct section writes/swaps (ported together with M#067) |
| M#103 | `5e11676b` | FIX (`DONE`) | Reads region `TickRegionScheduler` game time instead of `level().getGameTime()` in `Wolf#canvas$syncAnger` (fix for M#070) |
| M#104 | `79b782f9` | FIX (`DONE`) | Copy-on-write `RecipeManager#recipes` so region threads never observe concurrent recipe map mutations |
| M#105 | `85c1cda0` | FEATURE / CUSTOM (`DONE`) | Adds custom `PermissionResolver` API (`0002-Permission-Resolver.patch`) |
| M#106 | `e33113c1` | FIX (`DONE`) | Checks `TickThread.isTickThreadFor(target)` in `PrepareRamNearestTarget` so goats stop ramming targets that left the region |
| M#107 | `d2cb4aa4` | PERFORMANCE (`DONE`) | Stores `entity.canvas$worldData` directly on `Entity` to answer `RegionizedWorldData` ownership without hash lookup |
| M#108 | `453ba577` | FIX (`DONE`) | Checks `waypoints.remove(waypoint)` before untracking non-player waypoints in `0004-Region-Threading.patch` |
| M#109 | `9a0a4fc6` | FEATURE / CUSTOM (`DONE`) | Adds custom `ComposterOutput` API (`0007-Composter-Output.patch`) |
| M#110 | `efabccf2` | FEATURE / CUSTOM (`DONE`) | Adds custom `ComposterInput` API (`0008-Composter-Input.patch`) |
| M#111 | `c5bda64e` | PERFORMANCE (`DONE`) | Caches `LivingEntity` health in a `float canvas$health` field to avoid `SynchedEntityData` lookups |
| M#112 | `8263e8f7` | FEATURE / CUSTOM (`DONE`) | Changes `GlobalConfiguration`/`WorldConfig` defaults to Magnolia production tuning |
| M#113 | `4fabd907` | PERFORMANCE (`DONE`) | Marks chunks loaded from disk at current data version as clean so unchanged chunks are not re-saved |
| M#114 | `5c5abfe1` | PERFORMANCE (`DONE`) | Shares cached `BlockData` with `BlockPhysicsEvent` in `Level` / `NeighborUpdater` |
| M#115 | `323878d6` | PERFORMANCE (`DONE`) | Counts `RedstoneTorchBlock` toggles per position in `RegionizedWorldData` instead of scanning a global deque |
| M#116 | `22c531d2` | PERFORMANCE (`DONE`) | Caches `canvas$sourceOwned` byte in `CollectingNeighborUpdater` to check source region ownership once |
| M#117 | `da627519` | FIX (`DONE`) | Adds `ChunkAccess#canvas$markReadSaved()` so unchanged chunks loaded off-region do not read region game time (fix for M#113) |
| M#118 | `01f134d3` | PERFORMANCE (`DONE`) | Holds 1-step `ServerEntity` head rotation changes (`canvas$lastSeenYHeadRot`) until head stops or turns further |
| M#119 | `ec5de722` | PERFORMANCE (`DONE`) | Limits bare `Interaction` entity tracking range to `INTERACTION_TRACKING_MARGIN = 16.0` in `ChunkMap` |
| M#120 | `f690d69b` | FIX (`DONE`) | Routes exact and predicate `ShapelessRecipe` ingredients through Paper's `isBukkit` matching |
| M#121 | `ce106b11` | PERFORMANCE (`DONE`) | Caches canceled entity tracking in `canvas$refusedBy` on `TrackedEntity` until player leaves view |
| M#122 | `af1394a1` | PERFORMANCE (`DONE`) | Coalesces entity tracker packet sends (`canvas$holdingSends`) into one Netty hand-off per connection per tick |
| M#123 | `d322fbb1` | PERFORMANCE (`DONE`) | Refines `ChunkEntitySlices#canvas$noneOfClass` to check section-by-section AABB bounds for hopper entity searches |
| M#124 | `31cd3156` | PERFORMANCE (`DONE`) | Tracks `vehicles` set on `RegionizedWorldData` so passenger desync check only iterates vehicles |
| M#125 | `dbdef1b2` | SKIP / ALREADY-PRESENT | Bumps Netty BOM to `4.2.20.Final` (superseded by M#213 `696f9519` -> `4.2.22.Final`) |
| M#126 | `fe70d0f3` | PERFORMANCE (`DONE`) | Adds scalar-coord `CollisionUtil#voxelShapeIntersectNoEmpty` to find supporting block without `AABB` allocations |
| M#127 | `cc2fb48f` | FIX (`DONE`) | Replaces non-thread-safe `IdentityHashMap` `FlowingFluid#shapes` cache with thread-safe map across regions |
| M#128 | `4e38cef9` | FIX (`DONE`) | Fixes region-threading gaps in advancements, death loot, ender pearls (`CopyOnWriteArrayList`), and `/spreadplayers` |
| M#129 | `1fb05ee9` | PERFORMANCE (`DONE`) | Rests unchanged `Interaction` and `Display` entities in entity tracker (`0009-Rest-Unchanged-Tracked-Entities.patch`) |
| M#130 | `21d66139` | SKIP / N/A | Rebrands Canvas to Filter (`Brand-Name`, `CanvasVersionFetcher`) — Magnolia rebrand only |
| M#131 | `d9d02585` | FIX (`DONE`) | Searches treasure map structures from nearest ring within `WorldBorder` in `ChunkGenerator` |
| M#132 | `43a84dcb` | FIX (`DONE`) | Fixes patrol, wandering trader, and cat spawn rates per player across regions (`0004-Region-Threading.patch`) |
| M#133 | `73f7f429` | FIX (`DONE`) | Verifies `belowState.is(this)` before bonemealing lower half of `SmallDripleafBlock` |
| M#134 | `51701060` | SKIP / ALREADY-PRESENT | Bumps Netty BOM to `4.2.21.Final` (superseded by M#213 `696f9519` -> `4.2.22.Final`) |
| M#135 | `c21bfa6d` | FIX (`DONE`, PR #47, issue #39) | Serializes entity visibility changes per viewer and target across regions (`0004-Region-Threading.patch`, `ChunkMap`) |
| M#136 | `8dd4ab0e` | FIX (`DONE`) | Introduces `PostedWrites` to preserve packet ordering when `Connection` drains queued writes on Netty event loop (fix for M#075/M#084) |
| M#137 | `83b9738d` | FIX (`DONE`) | Consumes `RespawnAnchorBlock` charge on the anchor's owning region instead of player's destination region |
| M#138 | `c329b6a4` | FIX (`DONE`) | Preserves entity rotation when teleported via `/tp` without explicit rotation (`TeleportCommand`) |
| M#139 | `60288535` | FIX (`DONE`) | Stops `CraftWorld#isChunkGenerated` from blocking/waiting on another region thread |
| M#140 | `8e750c2c` | FIX (`DONE`) | Adds `TickGuard.guard` to `CraftChunk#getHandle(ChunkStatus)` to prevent unsafe cross-region chunk access |
| M#141 | `ff60f664` | FIX (`DONE`) | Replaces `AsyncCatcher` with `TickGuard.guard` on `CraftPlayer#getSentChunkKeys()` / sent chunk API |
| M#142 | `42bd4fe3` | FIX (`DONE`) | Returns `CraftOfflinePlayer` respawn location without unsafe cross-region validation |
| M#143 | `425f5b1a` | SKIP / N/A | Uses `world.canvas$loadOrRunAtChunksAsync(blockPos, 2, ...)` to load full stand-up area before async respawn validation — no `getRespawnLocationAsync` API in ZenCanvas 26.1.2 |
| M#144 | `29363a70` | FIX (`DONE`) | Adds `TickGuard.guard` to `CraftInventoryPlayer` mutation methods to prevent cross-region inventory writes |
| M#145 | `5742ae36` | PERFORMANCE (`DONE`) | Staggers `ActivationRange` entity activation checks (`CHECK_INTERVAL = 4`) |
| M#146 | `3954b08a` | PERFORMANCE (`DONE`) | Offloads `PlayerDataStorage` disk writes off region threads with `awaitPendingSaves()` on shutdown/save-all |
| M#147 | `ecc7fd50` | PERFORMANCE (`DONE`, PR #46, issue #38) | Replaces world-wide regionizer lock with per-region `ReentrantKeyLock` and `ConcurrentChainedLong2ReferenceHashTable` |
| M#148 | `67f218d0` | FIX (`DONE`) | Looks up profiled region's split successor by section key (`sectionChunkShift`) in `SchedulerUtil.onRegionSplit` |
| M#149 | `c790c353` | FIX (`DONE`) | Resolves Canvas `RegionizedWorldData` from `regionData` instead of `TickRegionScheduler.getCurrentRegionizedWorldData()` in `CanvasRegionizedWorldData` |
| M#150 | `66d5d63d` | FIX (`DONE`) | Caches `RegionizedWorldData`'s Canvas data from its own `regionData` via `CanvasRegionizedWorldData.getWorldData` |
| M#151 | `eabae1e3` | FIX (`DONE`) | Checks `getPoiChunkIfLoaded` in `PoiCompetitorScan` to skip job-site competition while POI chunk is unloaded |
| M#152 | `a3a942cf` | FIX (`DONE`) | Tracks `canvas$scheduledSections` on `LevelChunk` to attach random tick schedules to sections swapped in by world editors (fix for M#083) |
| M#153 | `f1c314ac` | FIX (`DONE`) | Rejects `MinecraftExecutorServiceImpl` tasks with `ServerStopRejectedExecutionException` once server stops |
| M#154 | `527edb79` | FIX (`DONE`) | Guards `CriteriaTriggers` (`EFFECTS_CHANGED`, `THROWN_ITEM_PICKED_UP_BY_PLAYER`, `CHANNELED_LIGHTNING`) and allay `getLikedPlayer` with `TickThread.isTickThreadFor` for cross-region entities |
| M#155 | `3c78188b` | FIX (`DONE`) | Marks block entities opened from item meta as `real = false` (adds Paper `real` field) so `BarrelBlockEntity`/`ChestBlockEntity`/`ShulkerBoxBlockEntity` `startOpen`/`stopOpen` skip world state |
| M#156 | `51e811b1` | FIX (`DONE`) | Preserves `TeleportFlag.Relative` flags (including velocity) on async teleports in `CraftEntity.teleportAsync` |
| M#157 | `b3abc142` | FIX (`DONE`) | Samples another world's `EnvironmentAttributeSystem` from a safe copy instead of current region's data |
| M#158 | `69ae017e` | FIX (`DONE`) | Reads destination entity's rotation on its owning region in `/tp` (`copyRotation` parameter on `TeleportUtils.teleport`) |
| M#159 | `cb8a38ff` | FIX (`DONE`) | Passes `Locale.ROOT` to `String.format`/`DecimalFormat` in `CpuInfoReport`, `RegionizedRamBar`, `RegionizedTpsBar` (no `truncateToSecondDecimal` in our `Util`) |
| M#160 | `25f0cc5e` | FIX (`DONE`) | Tracks `canvas$witherSkullHitTick` on `LivingEntity` so wither roses drop even if the wither is on another region |
| M#161 | `347656e1` | FIX (`DONE`) | Region-thread-checks the full bounding area of structure, test, and jigsaw block actions in `ServerGamePacketListenerImpl` |
| M#162 | `debce2ba` | FIX (`DONE`) | Clears `this.finalMovementsThisTick` on entity teleport in `Entity.resetStoredPositions` |
| M#163 | `734d263a` | FIX (`DONE`) | Schedules `acceptConversationInput` onto `player.getBukkitEntity().taskScheduler` instead of throwing `UnsupportedOperationException` |
| M#164 | `e91d32b8` | PERFORMANCE (`DONE`) | Replaces world-wide monitor on `PoiManager` village distance reads with `StampedLock` |
| M#165 | `4181072f` | FIX (`DONE`) | Computes region tick length `1_000_000_000.0D / rate` in double precision and clamps `DEFAULT_TICK_RATE` |
| M#166 | `981c1553` | FIX (`DONE`) | Prevents `int` overflow in `ExperienceOrb` fast-orb merging (`orb.getValue() > Integer.MAX_VALUE - this.getValue()`) |
| M#167 | `8b19bec4` | FIX (`DONE`) | Checks chained `EndCrystal` invulnerability (dragon damage source) and notifies `EnderDragonFight#onCrystalDestroyed` in `ServerExplosion` |
| M#168 | `fab8f4ed` | FIX (`DONE`) | Checks `input.ingredientCount() == this.ingredients.size()` and falls back to full matching when `ShapelessRecipe` shortcut fails |
| M#169 | `791da641` | FIX (`DONE`) | Cleans up sword blocking state whenever item use stops in `LivingEntity` / `SwordItem` |
| M#170 | `8891cc86` | FIX (`DONE`) | Spawns `NaturalSpawner` group members in the chunk they actually land in (fixes cross-chunk spawn bug) |
| M#171 | `b2109051` | PERFORMANCE (`DONE`) | Wakes idle tick runners (`idleThreads`) when regions are queued so they don't wait for next tick steal |
| M#172 | `46944ede` | FIX (`DONE`) | Combines and hands over save tickets when regions merge or split; `/save-all` holds its count until every region has a ticket |
| M#173 | `6714c57c` | FIX (`DONE`) | Tracks `successors` on `ScheduledHandleTickState` to preserve region pause/sprint across merges and splits |
| M#174 | `f725c14c` | SKIP / ALREADY-PRESENT | Reverts M#034 (`83bf395b`) `canvas$worldState` caching on `BlockEntity` (reads from chunk again) |
| M#175 | `99a237d1` | FIX (`DONE`) | Copies `EntityRegionTransferState` and fixes post-teleport/portal events for entities copied across regions |
| M#176 | `c5a2bb6e` | FIX (`DONE`, PR #41, issue #34) | Hardens world unload safety for entities moving into or out of an unloading world — unload marking (`canvas$unloading`), second player scan, place-back, shutdown claiming, teleport refusal and respawn fallback |
| M#177 | `b801c23d` | FIX (`DONE`) | Sets `invalidPlayerWorld[0] = true` in `PrepareSpawnTask` to spawn players whose saved world is gone at main world spawn |
| M#178 | `2ee48f62` | FIX (`DONE`) | Tracks `Entity#canvas$placing` to refuse re-entrant teleports triggered while an entity is being placed |
| M#179 | `5a58cfc6` | SKIP / N/A | Locks and region-checks `MapItemSavedData#tickOnCursor` — our Paper base predates the map holder rework (PaperMC/Paper#14534); `tickOnCursor` does not exist here |
| M#180 | `86b43d3c` | FIX (`DONE`) | Keys `TicketType.END_CREDITS` ticket per player ID and checks `hasDisconnected()` on credits exit |
| M#181 | `051af017` | PERFORMANCE (`DONE`) | Sends nearby block events and sounds to the region's own players when the range is owned by the ticking region (`PlayerList#broadcast`) |
| M#182 | `f4d524b5` | FIX (`DONE`) | Moves `CrafterBlock` `RecipeCache` to per-region `RegionizedWorldData#crafterRecipeCache` (thread-safety) |
| M#183 | `9cc69324` | PERFORMANCE (`DONE`) | Only cleans up hidden-entity entries for removed entities that a player actually hid (`CraftPlayer`, `ServerLevel`) |
| M#184 | `2f865a7b` | PERFORMANCE (`DONE`) | Caches moving block collision shapes in `PistonMovingBlockEntity` and `VoxelShape` |
| M#185 | `f8a779af` | PERFORMANCE (`DONE`) | Batches StarLight light changes per region tick (`ChunkHolderManager`, `StarLightInterface`, `RegionizedTaskQueue`) |
| M#186 | `63fd2693` | FIX (`DONE`) | Wakes sleeping `AbstractFurnaceBlockEntity` on `CraftFurnace` / `ContainerData` changes and only sleeps when idle |
| M#187 | `df9f19e8` | FIX (`DONE`) | Defers cross-region API teleports by a tick in `CraftEntity` so caller's region state isn't mutated mid-tick |
| M#188 | `4c471993` | FIX (`DONE`) | Adds `canSleep()` check to `BrewingStandBlockEntity` and wakes on `CraftBrewingStand` changes |
| M#189 | `1e376887` | FIX (`DONE`) | Calls `wakeUpNow()` on sleeping campfire when modified via `CraftCampfire#setItem` |
| M#190 | `0e5f74df` | FIX (`DONE`) | Defers teleports redirected out of the region by an event listener by a tick (`Entity`, `0004-Region-Threading.patch`) |
| M#191 | `13514af1` | FEATURE / CUSTOM (`DONE`) | Hides offline-mode startup warning in `DedicatedServer` when running behind an online proxy |
| M#192 | `9b7ce14b` | PERFORMANCE (`DONE`) | Replaces `PriorityQueue` in `LevelChunkTicks` with `Long2ReferenceAVLTreeMap<OrderedTickQueue>` bucketed by trigger tick/priority |
| M#193 | `c4c06bd3` | PERFORMANCE (`DONE`) | Adds `ChunkEntitySlices#canvas$getMergeCandidates` filtering by `Item` type during `ItemEntity` merge scans |
| M#194 | `70c41038` | SKIP / N/A | Relights Extended View Distance visual chunks whose stored light is not usable (`0006-Extended-View-Distance.patch`) |
| M#195 | `28f8ff0d` | PERFORMANCE (`DONE`) | Introduces `SectionTicketExpiry` in `ChunkHolderManager` to expire chunk tickets on the exact tick they are due |
| M#196 | `7d515a91` | FEATURE / CUSTOM (`DONE`) | Adds `ThreadDumps` utility to name locks and plugins behind a stuck region in watchdog dumps |
| M#197 | `18953f3d` | PERFORMANCE (`DONE`) | Adds reusable `InsideBlockScan` on `Entity` to check inside blocks without per-tick allocations |
| M#198 | `9fd5f2ec` | PERFORMANCE (`DONE`) | Reuses `RecordedEffect` slots and `positionsInStep` arrays between steps in `InsideBlockEffectApplier` |
| M#199 | `6e337eec` | PERFORMANCE (`DONE`) | Skips `CraftLocation.toBukkit` allocations in `AbstractBoat` and `AbstractMinecart` when vehicle did not move |
| M#200 | `75f0050a` | PERFORMANCE (`DONE`) | Reuses cached supporting block in `Level` when the entity remains on the same block |
| M#201 | `be476e04` | PERFORMANCE (`DONE`) | Indexes crafting recipes by ingredient count in `RecipeMap`/`RecipeManager` for faster lookups |
| M#202 | `04d66db9` | FIX (`DONE`) | Tracks `WeakReference<RecipeMap> canvas$cachedRecipes` in `RecipeCache` to clear stale crafter cache when recipes change |
| M#203 | `f181747d` | PERFORMANCE (`DONE`) | Increases per-region crafter recipe cache capacity in `RegionizedWorldData` |
| M#204 | `3ba9cdbb` | PERFORMANCE (`DONE`) | Caches `canvas$lastChunkSource` / `canvas$lastChunk` per tick thread runner to avoid repeated full-chunk lookups |
| M#205 | `6a609607` | PERFORMANCE (`DONE`) | Leaves claimed chunk ticket updates to their owning thread during the tick (`ChunkHolderManager`, `ThreadedTicketLevelPropagator`) |
| M#206 | `e4faba45` | PERFORMANCE (`DONE`) | Reads `PistonBaseBlock#getNeighborSignal` directly on `ServerLevel` without per-block capture checks |
| M#207 | `a61c4bc4` | SKIP / N/A | Removes redundant `entries.isEmpty()` check before map lookup in `ViewerVisibility` (`canSee`/`entries` map not in this tree) |
| M#208 | `638e2281` | PERFORMANCE (`DONE`) | Adds `TickSlices` helper thread pool for pure parallelizable work split from a tick thread |
| M#209 | `888f67f8` | PERFORMANCE (`DONE`) | Parallelizes `NaturalSpawner` mob cap counting using `TickSlices` (`canvas$countInSlices`) |
| M#210 | `75bfbee4` | PERFORMANCE (`DONE`) | Parallelizes `ChunkMap` entity tracker viewer decisions using `TickSlices` (`TrackerDecisions`) |
| M#211 | `de8a8b19` | FIX (`DONE`) | Resets stored entity positions before placing a teleported entity (Folia#555) |
| M#212 | `f8ee5039` | PERFORMANCE (`DONE`) | Reuses already-fetched `RegionizedWorldData` in `ActivationRange`, `NaturalSpawner`, `FlowingFluid`, and `ClientboundUpdateAttributesPacket` |
| M#213 | `b17ed849` | FIX (`DONE`) | Updates Netty BOM to `4.2.22.Final` for security/bug fixes (`canvas-server/build.gradle.kts.patch`) |
| M#214 | `60a1c434` | FIX (`DONE`) | Passes `true` to `CraftBlock#getState(true)` so captured block states snapshot block entities in `Level` |
| M#215 | `e8c6e385` | FIX (`DONE`) | Guards `Block#popExperience` with `!this.getCurrentWorldData().captureBlockStates` so reverted block changes don't leak XP |
| M#216 | `09efa497` | SKIP / N/A | `SuggestionBox`/`CommandBox` node-conversion classes don't exist in 26.1.2 (commands packet builds directly from brigadier nodes via `ClientboundCommandsPacket.NodeInspector`); requirements pass through unwrapped so `RestrictedMarker` can't be lost |
| M#217 | `a21e95af` | FIX (`DONE`) | Fixes retrogen chunk load status handling via `ChunkTaskScheduler.isGeneratedTo` (adapted to `BelowZeroRetrogen`), used by `CraftChunk#isGenerated` and `CraftWorld#isChunkGenerated` |
| M#218 | `c8f1e17c` | FEATURE / CUSTOM (`DONE`) | Adds per-world compass spawn support via `ServerLevel#getCompassRespawnData` (overworlds send their own spawn; nether/end keep the server's) |
| M#219 | `0ba8449c` | SKIP / N/A | Extended View Distance is not in this tree (same as M#194) |
| M#220 | `cd2775d0` | PERFORMANCE (`DONE`) | Stops the entity push scan once it holds the collision cap and enough non-passengers to cram (`canvas$getPushableEntities` through `EntityLookup`/`ChunkEntitySlices`) |
| M#221 | `c111f6f3` | SKIP / N/A | Extended View Distance visual chunk packets are not in this tree (same as M#194/M#219) |
| M#222 | `d609719b` | PERFORMANCE (`DONE`) | Reserves headroom in `PacketEncoder`/`CompressionEncoder` so `Varint21LengthFieldPrepender` writes length in-place |
| M#223 | `d82fe2ef` | PERFORMANCE (`DONE`) | Removes unused `AtomicBoolean consumed` allocation from `Connection.WrappedConsumer` |
| M#224 | `24839617` | SKIP / N/A | `NoiseBasedChunkGenerator` has no `customGenerator` field/`buildTerrain` in this tree — Bukkit generators wrap the vanilla generator via `CustomChunkGenerator`/`InternalChunkGenerator` (delegate pattern), and `fillFromNoise` already honors `shouldGenerateNoise` (`paper-server/.../generator/CustomChunkGenerator.java:262`) |

## Upstream Canvas `dev/26.4` Base Commits (`bcb266b4..b8fb1e95`, 67 commits)

The first 67 commits in `upstream/ver/26.3..magnolia/main` (authored by Dueris & Toffikk) are the upstream Canvas MC `26.4-rc-1` port and Paper upstream updates (all **SKIP / ALREADY-PRESENT** as 26.4-only port work, except 4 small upstream Canvas commits worth noting: `6022b64a` Fixup orb merging, `31f55e0b` Remove duplicate `isPushable` call in `EntitySelector`, `43e2e9a5` Optimize nearest POI search, `b8fb1e95` Reuse acquire POI trigger).

## December 2026 Refresh (`main` @ `1d8933ec`, M#225–M#231)

MagnoliaLLC/Canvas rewrote `main` after the audit above: `ver/26.3..main` is now **230 commits** (`0cb80d2c` Paper bump, `46ea08cd` stale-waypoint fix, `ebe6de42` 26.4 Update, `d8400615` Fix #394, then 226 custom commits ending at `1d8933ec`). The rows above stay as the historical audit of the previous stream (PR #22); the new commits after the previously audited tail (`0bc803c6`, old M#223) are recorded below, continuing the numbering at M#225.

| # | Hash | Category | Summary & Diff-Verified Reason |
|---|---|---|---|
| U#1 | `0cb80d2c` | SKIP / ALREADY-PRESENT | Paper upstream bump on `main` (`Update Upstream (Paper)`, Toffikk) — no bundled Canvas fix |
| U#2 | `46ea08cd` | FIX (`DONE`) | Stale locator-bar waypoints after leaving a world (#395, Lương Tuấn Anh): waypoint updates queued on the player still ran after `removePlayer()` cleared their connections; `createConnection()` now returns early when `players` no longer contains the player. ZenCanvas 26.1.2 class is `RegionThreadingWaypointManager`; also recorded in [BACKPORTS-26.4.md](BACKPORTS-26.4.md) |
| U#3 | `ebe6de42` | SKIP / N/A | `26.4 Update (#390)` (Dueris) — wholesale 26.4 port (Paper bump, Amethyst profiler, 26.4 patch/AT rebase); 26.4-only surface, not applicable to 26.1.2 |
| U#4 | `d8400615` | SKIP / N/A | `Fix #394` (Dueris) — `CanvasVersionFetcher` reads CPU name through `io.canvasmc.amethyst.environment.HostProbe.cpuModel()`; Amethyst and the 26.4.1 version-check bug do not exist in 26.1.2 (uses OSHI `SystemInfo`) |
| M#225 | `b34cfbe5` | FIX (`DONE`) | `BalancedChunkSystem#getAliveThreads` / `getCoreThreads` copied `WorkerThread[]` into `Thread[]` and threw `ArrayStoreException` while the pool had a worker; both now map each worker to its `thread` (ZenCanvas file lives at `canvas-server/src/main/java/io/canvasmc/canvas/world/chunk/BalancedChunkSystem.java`) |
| M#226 | `88657ec6` | PERFORMANCE (`DONE`) | Park block-entity tickers that cannot tick: new `BlockEntityTickers` ordered list with an awake bitset per region, skipping sleeping tickers and tickers in chunks that don't tick blocks until woken on removal, rebind or chunk `BLOCK_TICKING`. Adapted to 26.1.2's Lithium-style `SleepingBlockEntity` and `canvas$fullStatus` (`canvas$setFullStatus`) |
| M#227 | `9a35aa22` | PERFORMANCE (`DONE`) | Count down a hopper's cooldown before reading its block: `BlockEntity#canvas$tickWithoutState` default + `HopperBlockEntity` override lets `BoundTickingBlockEntity#tick` skip the block-state read/validation while `cooldownTime > 1` |
| M#228 | `cb7fe6c8` | PERFORMANCE (`DONE`) | Remember the sections a ticking region owns: `TickThreadRunner#canvas$ownsSection` caches up to 64 owned sections for the tick (`canvas$forgetOwnedSections` on region set/unset) and `TickThread#isTickThreadFor` uses the fast path for single-chunk and range checks |
| M#229 | `5d2c2cc8` | PERFORMANCE (`DONE`) | Test block collisions without moving the shape: `CollisionUtil#voxelShapeIntersectNoEmpty` takes a shape offset (dx/dy/dz), `collideWithHardCollisions` only moves the shape when collecting, and `BambooStalkBlock` caches its 256 moved collision shapes |
| M#230 | `666c6250` | PERFORMANCE (`DONE`) | Wake tracker helpers only where they save time: join helpers from 32,768 entity/player pairs, size slices to ~4,096 checks (`canvas$CHECKS_PER_SLICE` / `canvas$PARALLEL_CHECKS`); small regions stay on the region thread |
| M#231 | `1d8933ec` | PERFORMANCE (`DEFERRED`) | `Compress chunk saves with libdeflate`: `LibdeflateOutputStream` + `RegionFileVersion.VERSION_DEFLATE` rely on Paper 26.4's `io.papermc.crumple:crumple:1.0.0` (`Crumple`/`CrumpleCompressor`/`CrumpleBuffers`), a dependency not present in 26.1.2; needs a new external/native dependency and stays deferred |
