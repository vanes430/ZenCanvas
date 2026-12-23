# ZenCanvas 26.1.2 — Folia/Canvas Region-Threading Deep Scan (`TickThread` checks)

[Docs home](README.md) · [Backports](BACKPORTS.md) · [Quick feature](QUICK_FEATURE.md) · [Leaf](BACKPORTS-LEAF.md) · [DivineMC](BACKPORTS-DIVINEMC.md) · [Lophine](BACKPORTS-LOPHINE.md) · [26.2](BACKPORTS-26.2.md) · [26.2 commands](BACKPORTS-26.2-COMMANDS.md) · [26.2 regionized data](BACKPORTS-26.2-REGIONIZED-DATA.md) · [26.3](BACKPORTS-26.3.md) · [26.4](BACKPORTS-26.4.md) · [Magnolia](BACKPORTS-MAGNOLIA.md) · [Redstone audit](REDSTONE-THREAD-AUDIT.md)

> **Historical snapshot / resolved in:** This audit predates the fixes. Findings AC-1…AC-7, T-1/T-2, R-1/R-2, F-3, and K-1/K-2 were fixed by later commits (`7db95cb14`, `482885442`, `c4fb984f1`, `847a2511b`, `1cac4804a`, `0c38b35a5`).

**Task:** READ-ONLY audit. No repo source files were edited, no git commit/push/reset, no Gradle run.
**Scope scanned:**

- `canvas-server/src/minecraft/java/alternate/current/` (Alternate Current redstone)
- `canvas-server/src/minecraft/java/` (Paper/Folia/Moonrise + vanilla hot spots)
- `canvas-server/src/main/java/` (Canvas scheduler/spark/util code)

**Baseline compared against:** `io.papermc.paper.redstone.RedstoneWireTurbo#breadthFirstWalk`
(`canvas-server/src/minecraft/java/io/papermc/paper/redstone/RedstoneWireTurbo.java:624-629`), which now skips
off-region nodes with `TickThread.isTickThreadFor(worldIn, upd.self, 24)` (backport `9bbc721d`).

**Severity key**

| Severity | Meaning |
|----------|---------|
| **HIGH** | Cross-region mutation / concurrent chunk-section write, or an `IllegalStateException` thrown mid-tick/update leaving state half-applied. |
| **MEDIUM** | Cross-region read of a loaded chunk/entity slice without ownership, foreign-entity mutation in a narrow border case, or a border-only tick crash. |
| **LOW** | Read-only race on foreign state, diagnostic/off-thread snapshot, or a ±1–2 block read whose downstream caller is already guarded. |

---

## 1. Executive summary

| Area | `TickThread` coverage found | Headline risk |
|------|------------------------------|---------------|
| `alternate/current/wire/` (9 files) | **0 occurrences of `TickThread` in the whole tree** | Unbounded wire-network BFS crosses region borders; direct section writes bypass `Level.setBlock`'s guard; `InstantNeighborUpdater` bypasses the Folia-guarded `CollectingNeighborUpdater`. **HIGH when `ALTERNATE_CURRENT` is enabled** (opt-in, see §2.1). |
| `RedstoneWireTurbo` (Eigencraft) | 1 guard (`:626`, BFS node loop) | Entry/re-entrant/`identifyNode` paths run **before** that guard. **MEDIUM** |
| `RedStoneWireBlock` + vanilla/experimental evaluators | Partial (shape-update path guarded at `:220`) | `updateNeighborsAt(neighbour)` throws instead of skipping at a border. **MEDIUM** |
| Entity-list APIs | Asymmetric: `Level.getEntities` ensures, `Level.getEntitiesOfClass` does not ensure at all | Silent foreign slice iteration, plus border crashes where callers use the ensuring API with an inflate that crosses a section. **MEDIUM** (`HIGH` for the firework `hurtServer` sub-case) |
| `ServerLevel.getPlayers` (all-level list) | `getLocalPlayers` exists as the safe variant, but several tick callers still use `getPlayers` | Foreign-player reads and one foreign `addEffect` mutation loop. **MEDIUM** |
| Bukkit `getChunkAt(x,z)` from `FeatureHooks` / player chunk loader | Uses the **sync-loading, ensuring** overload for arbitrary chunks | Throws for foreign chunks (API + crash-report path). **MEDIUM** |
| `canvas-server/src/main/java` (69 files) | 9 files reference `TickThread` | Mostly scheduler plumbing (OK). Only spark diagnostics are off-thread reads. **LOW** |

Counts from the scan (for scale, not findings): `canvas-server/src/minecraft/java` has 5,274 `.java` files,
102 of which mention `TickThread`; `canvas-server/src/main/java` has 69 files, 9 mentioning `TickThread`.
The vast majority of vanilla `getBlockState` sites are *not* listed below because they are only reachable on
the owning region's tick thread or on chunk-generation threads (see §3). Only sites where a **neighbourhood,
stored-position, foreign-entity, or off-thread** access can cross a region boundary are reported.

---

## 2. Alternate Current — `canvas-server/src/minecraft/java/alternate/current/wire/`

### 2.1 How it is wired (preconditions)

- Selected only when `redstoneImplementation == ALTERNATE_CURRENT`
  (`net/minecraft/world/level/block/RedStoneWireBlock.java:363-364`, `:386-387`, `:418-419`).
  Default is `VANILLA` (`paper-server/.../WorldConfiguration.java:581`), so every finding in this
  section is gated on a server opting into Alternate Current — which is precisely the perf-seeking
  population that enables it.
- One `WireHandler` + one `RedstoneWireTurbo` per `RegionizedWorldData`
  (`io/papermc/paper/threadedregions/RegionizedWorldData.java:491-492,508-509`), i.e. per ticking region.
  `ServerLevel#getWireHandler()` returns the **current** region's handler
  (`net/minecraft/server/level/ServerLevel.java:2976-2977`).
- The handler's own comment already anticipates multi-threading
  (`WireHandler.java:232-235`: *"there should be only one WireHandler per level, in case redstone updates
  in multiple levels at the same time"*). Per-region instances solve the shared-map race **only if** a
  handler is never asked to process a wire owned by another region. Nothing enforces that today (AC-3).

### 2.2 Turbo vs. Alternate Current, side by side

| Aspect | `RedstoneWireTurbo` (Eigencraft) | `WireHandler` (Alternate Current) |
|--------|----------------------------------|-----------------------------------|
| Per-node ownership check before applying a wire update | Yes — `RedstoneWireTurbo.java:626`, `isTickThreadFor(worldIn, upd.self, 24)`, `continue` | **None anywhere in `alternate/current/`** |
| Block-state write | `worldIn.setBlock(...)` at `:910` — passes through `Level.setBlock`'s `ensureTickThread` (`Level.java:1079`) | `LevelHelper.setWireState` (`LevelHelper.java:35,42`) writes the chunk section directly, bypassing `Level.setBlock` entirely |
| Neighbour dispatch | Direct `handleNeighborChanged` at `:663`, but only for nodes that passed the `:626` guard | `InstantNeighborUpdater` (`WireHandler.java:245,264`) → `NeighborUpdater.executeUpdate/executeShapeUpdate` with **no guard at all** |
| Reads of neighbour blocks | 24-neighbour identification is still unguarded on entry paths (T-1) | Every node creation does a sync-load-capable `level.getBlockState(pos)` (AC-2) |

### 2.3 Findings

#### AC-1 — HIGH — `LevelHelper.setWireState` writes chunk sections with no thread check and force-loads chunks

- **Where:** `canvas-server/src/minecraft/java/alternate/current/wire/LevelHelper.java:24-60`
  (`:35` `level.getChunk(x >> 4, z >> 4, ChunkStatus.FULL, true)`, `:42` `section.setBlockState(...)`,
  `:49` `level.getChunkSource().blockChanged(pos)`, `:51` `chunk.markUnsaved()`, `:54-56` shape updates).
  Sole caller: `WireNode#setPower` at `WireNode.java:120`.
- **Why it trips region threading:** This is a hand-rolled replacement for `Level#setBlock` that skips
  `Level.java:1079`'s `TickThread.ensureTickThread((ServerLevel)this, pos, …)`. If the wire network being
  powered extends into a chunk owned by another region (wire runs have no length limit — `searchNetwork`
  at `WireHandler.java:840-870` walks the whole connected network), this thread mutates the other
  region's `LevelChunkSection` concurrently with its owner ticking it: torn palettes/block states,
  lost lighting/heightmap/bookkeeping (`blockChanged`/`markUnsaved` raced), and possible chunk-array
  corruption. The `getChunk(..., true)` at `:35` additionally **sync-loads** a foreign chunk; on a tick
  thread that path throws via `ServerChunkCache.java:99-101` (`syncLoad` → `ensureTickThread`) if the
  chunk is not already present — i.e. the same call either corrupts a loaded foreign chunk or crashes
  the tick, depending on load state.
- **Contrast:** Turbo's write at `RedstoneWireTurbo.java:910` goes through `setBlock` and is additionally
  behind the `:626` skip guard.
- **Minimal fix:** Guard before the write, Turbo-style, and downgrade the load:
  ```java
  // WireHandler.powerNetwork(), for each WireNode before setPower():
  if (!ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(level, wire.pos, 24)) continue;
  ```
  and/or inside `LevelHelper.setWireState` return `false` when
  `!TickThread.isTickThreadFor(level, pos, 24)`, replacing `getChunk(..., FULL, true)` with
  `level.getChunkIfLoaded(...) == null → return false`. Returning `false` from `WireNode.setPower`
  already skips `queueNeighbors`/`updateNeighborShapes` (`WireHandler.java:922-931`), which is the
  desired border behaviour.

#### AC-2 — HIGH — Every neighbour-node creation is an unguarded, sync-load-capable `getBlockState`

- **Where:** `WireHandler.java:285` (`getOrAddNode`: `level.getBlockState(pos)`),
  `WireHandler.java:354` (`revalidateNode`: `level.getBlockState(pos)`), reached from
  `getNeighbor` (`:385-404`, used for every ±1 neighbour), `findRootsAround` (`:556-568`, second ring
  through conductors), `getExternalPower`/`getDirectSignalTo` (`:691-739`), and `Node#set`
  (`Node.java:81`, `state.isRedstoneConductor(level, pos)`) via `getNextNode` (`WireHandler.java:310`).
- **Why:** Node creation expands ±1 block around every wire in the network and ±2 blocks around
  conductors. At a region-section border those positions are in foreign chunks:
  - chunk already loaded by the other region → silent concurrent read of a chunk+section being mutated
    by its owner (`Level.java:1429` fast path; `ServerChunkCache.java:138-142` returns the present
    chunk with no ownership test);
  - chunk absent → `getChunk(FULL, true)` sync-loads, and `ServerChunkCache.java:99-101` throws
    `IllegalStateException` on a tick thread, aborting the whole network update (see AC-6 for the
    half-applied-state consequence).
- **Minimal fix:** Mirror the Folia pattern already used in `CollectingNeighborUpdater.java:150`:
  ```java
  BlockState state = !TickThread.isTickThreadFor(level, pos, 25)
      ? null : level.getBlockStateIfLoaded(pos);
  ```
  and treat `null` as an air/empty node that is never expanded or powered. Apply it in
  `getOrAddNode` (`:285`) and `revalidateNode` (`:354`) so all callers inherit it. Radius 25 (not 24)
  is recommended here because Alternate Current reads a **second ring** through conductors
  (`getDirectSignalTo`, `:723-739`), matching the 25-block convention in `CollectingNeighborUpdater`
  and `PoweredRailBlock.java:106`.

#### AC-3 — HIGH — No entry check on `onWireUpdated` / `onWireAdded` / `onWireRemoved`; wrong-region handler instance processes foreign wires

- **Where:** `WireHandler.java:409-424` (`onWireUpdated`), `:429-443` (`onWireAdded`),
  `:448-471` (`onWireRemoved`). None call `TickThread.ensureTickThread`. Callers:
  `RedStoneWireBlock.java:364` (`onPlace`), `:387` (`affectNeighborsAfterRemoval`), `:419` (`neighborChanged`).
- **Why:** `getWireHandler()` returns the *current* region's handler (§2.1). Callers are normally
  region-owned (the wire's own `neighborChanged` is dispatched through the guarded
  `CollectingNeighborUpdater`), but Alternate Current itself creates unguarded dispatch paths
  (AC-5): while `powerNetwork` runs, a foreign block's `neighborChanged` executes synchronously via
  `InstantNeighborUpdater`, and if that handler places/removes/updates a wire, the re-entrant call lands
  on **this** region's handler for a pos owned by **another** region. Two handler instances then drive
  the same physical network concurrently (each with its own `nodes`/`search`/`updates`/`nodeCache`,
  `WireHandler.java:239-253`), and AC-1 writes make the race a data race on world state, not just on
  handler bookkeeping. Even without re-entrancy, a plugin/API-driven `setBlock`+physics path that
  reaches `neighborChanged` for a border wire has no early, loud failure point.
- **Minimal fix:** Add an entry guard (defence in depth; the BFS skips in AC-4 handle the silent-skip
  semantics for legitimate network expansion):
  ```java
  TickThread.ensureTickThread(level, pos, "Alternate Current wire update off-region");
  ```
  at the top of the three public entry points. (If a silent skip is preferred over a throw for
  `neighborChanged`, return `false`/no-op when `!isTickThreadFor(level, pos, 24)` — but do not leave
  it unchecked.)

#### AC-4 — HIGH — `searchNetwork` / `depowerNetwork` / `powerNetwork` expand and apply the whole network with no per-wire check

- **Where:** `WireHandler.java:840-870` (`searchNetwork`), `:876-892` (`depowerNetwork`),
  `:898-945` (`powerNetwork`: wire branch `:912-931`, non-wire branch `:932-941` → `updateBlock`).
- **Why:** This is the Alternate Current equivalent of Turbo's BFS loop — the exact spot where Turbo
  now has `if (!isTickThreadFor(worldIn, upd.self, 24)) continue;` (`RedstoneWireTurbo.java:626-628`).
  Here, discovery (`discover` `:603-619`, including `wire.state.canSurvive(level, wire.pos)` at `:611`),
  external-power reads (`:672-685`), power transmission (`transmitPower` `:968-983`) and application
  (`setPower` `:922`) all run for wires arbitrarily far from the triggering wire, i.e. across region
  borders on any long wire run that straddles a section boundary. AC-2 covers the *reads* during
  discovery; this finding is the *application* side: foreign wires get depowered/repowered and foreign
  neighbours get `neighborChanged`/shape updates (AC-5).
- **Minimal fix:** Turbo-identical skip at the top of both `powerNetwork` branches, plus a skip in
  `searchNetwork` before `discover(neighbor)`:
  ```java
  if (!TickThread.isTickThreadFor(level, wire.pos, 24)) continue; // owned-side-only application
  ```
  Note the existing `updating` re-entrancy flow (`:903-905`) is unaffected by skipping.

#### AC-5 — HIGH — `updateBlock` / `updateShape` dispatch through `InstantNeighborUpdater`, bypassing every Folia neighbour-updater guard

- **Where:** `WireHandler.java:245` (field), `:264` (`new InstantNeighborUpdater(this.level)`),
  `:1009-1011` (`updateShape` → `neighborUpdater.shapeUpdate`), `:1061-1065` (`updateBlock` →
  `neighborUpdater.neighborChanged`).
  `InstantNeighborUpdater.java:26,31-39` calls `NeighborUpdater.executeShapeUpdate/executeUpdate`
  directly (`NeighborUpdater.java:45-49` `getBlockState` + `updateShape` + `Block.updateOrDestroy`;
  `:77-84` `BlockPhysicsEvent` + `state.handleNeighborChanged`).
- **Why:** The normal path, `CollectingNeighborUpdater`, is Folia-hardened at three layers:
  enqueue-time ownership `ensureTickThread(level, pos, …)` (`CollectingNeighborUpdater.java:69`),
  and per-target `isTickThreadFor(level, pos, 25)` + `getBlockStateIfLoaded` skips in
  `MultiNeighborUpdate.runNext` (`:150`), `ShapeUpdate.runNext` (`:194`) and
  `SimpleNeighborUpdate.runNext` (`:209`). Alternate Current opts out of all three layers: a foreign
  neighbour block gets its shape updated / `neighborChanged` executed **on this region's thread** —
  pistons, observers, repeaters and block entities on the far side of a border then run their logic
  against a chunk this thread does not own, and any `setBlock` they attempt either throws at
  `Level.java:1079` mid-update (AC-6) or, for block-entity state, mutates foreign data silently.
  The synchronous/immediate semantics are intentional for parity (cf. the comment at
  `RedstoneWireTurbo.java:649-663`), which is why the fix below guards the call sites instead of
  swapping in the collecting updater.
- **Minimal fix:** Gate both call sites with the collecting updater's own predicate:
  ```java
  // updateBlock(): if (!TickThread.isTickThreadFor(level, node.pos, 25)) return;
  // updateShape(): same check on node.pos before neighborUpdater.shapeUpdate(...)
  ```
  (`queueNeighbor` at `:1023-1042` already filters wires/air; add the ownership check there or in
  `powerNetwork`'s non-wire branch `:932-941` so the queue never holds foreign nodes.)

#### AC-6 — MEDIUM — Foreign `shouldBreak` handling throws mid-update via `WireNode.setPower`, stranding handler state

- **Where:** `WireNode.java:99-121` (`:104` `level.getBlockState(pos)`, `:111`
  `Block.dropResources(state, level, pos)`, `:112` `level.setBlock(pos, AIR, …)`), called from
  `WireHandler.java:922`. `WireHandler.update()` catches `Throwable` only to reset `updating`
  (`:823-832`) and rethrows; `tryUpdate`'s `nodes.clear()` (`:781-789`) is skipped on the throw path.
- **Why:** `Level.setBlock` *does* enforce ownership (`Level.java:1079`), so a foreign broken wire
  doesn't corrupt silently — it throws `IllegalStateException` out of `powerNetwork`, out of
  `neighborChanged`, through the collecting updater's `runUpdates` finally-block, aborting the rest of
  the network's power changes (wires already depowered at `:876-892` stay depowered) and leaving the
  per-region handler's queues (`search`/`updates`) partially drained for the next call. Border-wire
  removal becomes a tick crash instead of a skipped update.
- **Minimal fix:** The AC-4 skip makes this unreachable for foreign wires; belt-and-braces, early-return
  `false` at the top of `WireNode.setPower` when `!isTickThreadFor(level, pos, 24)` (before `:104`).

#### AC-7 — MEDIUM — `getExternalPower` / `getDirectSignalTo` invoke foreign blocks' signal logic without an ownership or loaded check

- **Where:** `WireHandler.java:708` (`neighbor.state.getSignal(level, neighbor.pos, …)`),
  `:730` (`neighbor.state.getDirectSignal(level, neighbor.pos, …)`), reached from
  `getExternalPower` (`:691-717`) for every conductor/signal-source neighbour, and through
  conductors to their other neighbours (`:723-739`).
- **Why:** Signal implementations are not pure: e.g. a comparator's `getSignal` reads the block (and
  block entity/container) in front of it, a daylight sensor/observer reads its own neighbourhood —
  all on positions 1–2 blocks beyond the wire. If the immediate neighbour block is in a foreign chunk
  (border wire), this executes foreign block logic and reads foreign block-entity state on the wrong
  thread. Turbo mitigates the analogous recursion by toggling
  `RegionizedWorldData.shouldSignal` around `getBestNeighborSignal` (`RedstoneWireTurbo.java:835-842`;
  the flag lives on the *current* region's data, `RegionizedWorldData.java:459`), and
  `RedStoneWireBlock.getSignal` honours it (`RedStoneWireBlock.java:444`). Alternate Current neither
  toggles the flag nor checks ownership; it only skips *direct wire neighbours* (`:698`).
- **Minimal fix:** Ownership+loaded gate per neighbour before calling into block logic (same predicate
  as AC-2), i.e. skip `getSignal`/`getDirectSignal` when
  `!isTickThreadFor(level, neighbor.pos, 25)` or the neighbour state came from the `null`/air
  placeholder. Optionally mirror Turbo's `shouldSignal` toggle around the external-power scan;
  treat that as a parity decision, not a requirement, since wire neighbours are already skipped.

#### AC-8 — LOW — `discover()`'s `canSurvive` check (`WireHandler.java:611`) and `Node#set` conductor test (`Node.java:81`)

- **Why:** `canSurvive(level, wire.pos)` reads the block *below* the wire (`RedStoneWireBlock.java:263-266`)
  — same XZ column, hence same chunk as the wire itself, so it is safe **once the wire node itself is
  ownership-gated** (AC-4). `Node#set`'s `isRedstoneConductor` is a shape/state query that is pure for
  almost all blocks. Listed so the fix order is clear: gate node creation/application first; these two
  become safe by construction, no change needed unless a modded block's `canSurvive`/`isRedstoneConductor`
  reads further afield.

#### Checked clean in `alternate/current/wire/`

- `WireConnectionManager.java`, `WireConnection.java`, `UpdateOrder.java`, `PriorityQueue.java`,
  `SimpleQueue.java`: pure graph/queue bookkeeping, no `Level`/chunk/entity access — only reachable
  with foreign nodes if AC-4 is unfixed.

---

## 3. Semantics that decide several findings (verified in-tree)

These are the reason severity differs between superficially identical `getBlockState` calls:

| API | Thread behaviour today | Consequence |
|-----|------------------------|-------------|
| `Level#getBlockState` (`Level.java:1416-1430`) → `getChunk(FULL, true)` → `ServerChunkCache#getChunkFallback`/`syncLoad` | No check on the loaded-chunk fast path (`ServerChunkCache.java:138-142` returns the present chunk). `syncLoad` throws only when the chunk must be loaded: `if (isTickThread()) ensureTickThread(level, chunkX, chunkZ, …)` (`ServerChunkCache.java:99-101`). On a **generation** thread the ensure is skipped entirely (by design). | Foreign **loaded** chunk: silent concurrent read. Foreign **absent** chunk on a tick thread: `IllegalStateException`. Foreign chunk on a gen thread: allowed. |
| `Level#setBlock` (`Level.java:1078-1079`) | `ensureTickThread((ServerLevel)this, pos, "Updating block asynchronously")` — exact-pos ownership, throws. | Direct `setBlock` misuse crashes (loud) rather than corrupting; bypasses of `setBlock` (AC-1) are worse than uses of it. |
| `Level#getBlockStateIfLoaded` / `getChunkIfLoaded*` (`Level.java:1007-1054`) | Peek-only, **no internal ownership check** (deliberately non-blocking). | Safe only when the caller pairs it with `isTickThreadFor` — the Folia idiom, e.g. `CollectingNeighborUpdater.java:150`, `PoweredRailBlock.java:106`. Unguarded uses are findings below. |
| `Level#getEntities(type, bb, …)` (`Level.java:1907, 1936`) | `ensureTickThread(this, boundingBox, …)` — throws if the AABB is not **fully** owned. | Callers with an inflate that can cross a section edge crash at borders instead of skipping (F-2). |
| `Level#getEntitiesOfClass` (`Level.java:222-228`) | **No ensure, no filter** — straight to Moonrise `EntityLookup`, which has zero `TickThread` references. | Silent iteration of foreign entity slices; predicates run against foreign entities (F-1). |
| `ServerLevel#getPlayers(selector)` (`ServerLevel.java:1667-1680`) vs `getLocalPlayers` (`:1689-1702`) | `getPlayers` iterates the level-wide `players` list applying the predicate to **every** player; `getLocalPlayers` iterates only the current region's data. | Tick-context callers of `getPlayers` read — and in one case mutate — foreign players (F-3). |
| `CollectingNeighborUpdater` (`CollectingNeighborUpdater.java:69,150,194,209`) | Enqueue-ensures the source pos; per-target skip when `!isTickThreadFor(level, pos, 25)` or chunk unloaded. | This is the reference correct pattern. Anything dispatching neighbour updates without it (AC-5, R-2) must replicate the per-target skip or it throws/corrupts at borders. |

---

## 4. `RedstoneWireTurbo` residuals (Eigencraft path)

The `:626` guard covers the BFS application loop. These paths run **outside/before** it:

#### T-1 — MEDIUM — `identifyNode` performs unguarded `getBlockState` (and `removeBlock`/`popResource`) for ±2 neighbours on entry and re-entrant paths

- **Where:** `RedstoneWireTurbo.java:287-330` (`:289` `worldIn.getBlockState(pos)`,
  `:314-317` `canSurvive` → `Block.popResource` + `worldIn.removeBlock(pos, false)`), called from
  `findNeighbors` (`:454-488`, all 24 neighbours), `propagateChanges` (`:545-549`), and crucially from
  **before any guard exists**: `updateSurroundingRedstone` (`:760-815`: `wire.calculateCurrentChanges`
  at `:764`, source `identifyNode` at `:789`, initial `propagateChanges` at `:802`) and
  `scheduleReentrantNeighborChanged` (`:700-752`: `identifyNode` at `:710,722,736`).
- **Why:** The entry wire pos is region-owned (dispatched via the collecting updater), but its
  ±2-block neighbourhood is only guaranteed owned if the pos is ≥2 blocks inside the region-owned
  area. A trigger wire in the border chunk identifies foreign neighbours with sync-load-capable
  reads (silent race if loaded, throw if absent — §3), and a foreign wire that "should break" is
  *removed* (`:317`) by the wrong thread. Inside the BFS loop this is safe because `:626`'s
  radius-24 check on the expanding node covers its ±2 neighbourhood; the entry/re-entrant paths have
  no equivalent.
- **Minimal fix:** At the top of `updateSurroundingRedstone` and `scheduleReentrantNeighborChanged`:
  ```java
  if (!TickThread.isTickThreadFor(worldIn, pos, 24)) return state; // skip, like the BFS guard
  ```
  and in `identifyNode`, treat `!isTickThreadFor(worldIn, pos, 24)` (or a `null` from
  `getBlockStateIfLoaded`) as `Type.OTHER` without touching the world — never `removeBlock` a
  position this thread does not own.

#### T-2 — LOW — `updateNeighborShapes` is public and reachable without the BFS guard

- **Where:** `RedstoneWireTurbo.java:932-943` (`:938` `level.getBlockState(neighborPos)`,
  `:940-941` `updateShape`/`Block.updateOrDestroy` for ±1 neighbours), public entry.
  Called from the BFS path (`:911`, safe — behind `:626`) **and** from
  `RedStoneWireBlock.calculateCurrentChanges` at `RedStoneWireBlock.java:320`
  (`getTurbo(level).updateNeighborShapes(level, pos, state)`) after a vanilla-style `setBlock`.
- **Why:** The vanilla caller owns `pos` exactly, not `pos ± 1`; a wire in a border chunk gets shape
  updates applied to foreign neighbours (sync-load read + `updateOrDestroy` mutation).
- **Minimal fix:** Per-neighbour skip inside the loop:
  `if (!isTickThreadFor(level, neighborPos, 25)) continue;` (Collecting convention) — matching the
  already-guarded `RedStoneWireBlock.updateIndirectNeighbourShapes` at `RedStoneWireBlock.java:220`.

---

## 5. `RedStoneWireBlock` helpers + vanilla/experimental evaluators

#### R-1 — MEDIUM — `updateNeighborsAt(neighbourPos)` throws at borders instead of skipping (several sites)

- **Where:**
  - `DefaultRedstoneWireEvaluator.java:37-43` — for each of `pos` + 6 neighbours:
    `level.updateNeighborsAt(blockPos, this.wireBlock)`.
  - `ExperimentalRedstoneWireEvaluator.java:71-88` — `:76` `getBlockState(neighborPos)`,
    `:78` `level.neighborChanged(neighborState, neighborPos, …)`, `:82` second-ring
    `neighborChanged(neighborPos.relative(direction), …)`.
  - `RedStoneWireBlock.java:349-357` `checkCornerChangeAt` (`:354` `updateNeighborsAt(pos.relative(direction))`),
    `:396-409` `updateNeighborsOfNeighboringWires` (calls it for horizontal neighbours and their
    above/below), `:381-383` in `affectNeighborsAfterRemoval` (all 6 directions).
- **Why:** `ServerLevel.updateNeighborsAt/neighborChanged` delegate to the region's
  `CollectingNeighborUpdater` (`ServerLevel.java:2061-2083`), whose `addAndRun` **ensures** the
  *source* pos (`CollectingNeighborUpdater.java:69`). The per-target radius-25 skip (`:150,209`) only
  protects targets *inside* a `MultiNeighborUpdate`; a direct `updateNeighborsAt(foreignPos)` call
  from these evaluators throws `IllegalStateException` when the neighbour is in a foreign chunk.
  Wire placement/removal/power-change at a section border therefore crashes the tick instead of
  silently dropping the cross-border notification (which is what Folia does everywhere else, e.g.
  `TripWireHookBlock.java:131`). (`onPlace`'s vertical-only updates at `RedStoneWireBlock.java:370-372`
  share the XZ column with `pos` and are safe.)
- **Minimal fix:** Skip per neighbour before the call, mirroring `TripWireHookBlock.java:131`:
  ```java
  if (!TickThread.isTickThreadFor(level, blockPos, 25)) continue;
  ```
  In `checkCornerChangeAt`, guard the `:354` loop the same way.

#### R-2 — LOW — `RedStoneWireBlock.getConnectingSide` / `getMissingConnections` read ±1 blocks with no loaded/owned guard

- **Where:** `RedStoneWireBlock.java:157-168` (`:158` `getBlockState(pos.above())`),
  `:238-260` (`:239,244,247,257` neighbour/above/below reads).
- **Why:** Reachable from `updateShape` (`:189`, normally behind the collecting updater's radius-25
  shape guard — safe), from `getSignal` (`:450`, signal queries are frequently made *by other regions'*
  threads probing this wire — mitigated when callers toggle `shouldSignal`, not universally), and
  from `useWithoutItem` (`:578`, player-region interaction already radius-checked at packet level).
  Residual risk is a sync-loadCapable read of a foreign neighbour when a shape/signal query originates
  from a non-owning thread via an unguarded dispatch (cf. AC-5/T-2).
- **Minimal fix:** In `getConnectingSide`, resolve neighbour states via
  `!isTickThreadFor(level, relativePos, 25) ? null : level.getBlockStateIfLoaded(relativePos)` and
  treat `null` as "does not connect" — the same ternary idiom as `PoweredRailBlock.java:106`.

---

## 6. Entity-list APIs (systemic)

#### F-1 — MEDIUM (HIGH sub-case) — `Level.getEntitiesOfClass` has no ownership filter; callers iterate/mutate foreign entities

- **Root cause:** `Level.java:222-228` (no ensure — contrast `getEntities` at `:1936`) and
  `ca/spottedleaf/moonrise/patches/chunk_system/level/entity/EntityLookup.java` (zero `TickThread`
  references; slice iteration at `:612ff` applies the caller's predicate to entities in slices owned
  by other regions, concurrently with the owners ticking them).
- **Worst callers (tick context, inflate ≫ 1 block):**
  - `world/entity/projectile/FireworkRocketEntity.java:289-304` — `getEntitiesOfClass(LivingEntity, bbox.inflate(5.0))`
    then `target.hurtServer(...)` (**mutation** of a possibly foreign entity, incl. event firing).
    **HIGH** sub-case. Fix: add `TickThread.isTickThreadFor(target)` to the loop predicate (the
    `PaperHooks.java:111,133` part-filter pattern), skipping foreign targets.
  - `world/entity/ai/sensing/NearestItemSensor.java:27,32` — inflate `(32,16,32)`; predicate reads
    foreign items (`closerThan`, `wantsToPickUp`), then `hasLineOfSight(item)` and stores the foreign
    item in brain memory. Fix: per-item `isTickThreadFor(item)` filter in the predicate (same file
    pattern as `ActivationRange.java:168`).
  - `world/entity/ai/sensing/NearestLivingEntitySensor.java:21` — inflate by `FOLLOW_RANGE` (16–32);
    foreign living entities are sorted and stored in `NearestVisibleLivingEntities`. Fix: same
    per-entity filter.
  - `world/entity/vehicle/minecart/OldMinecartBehavior.java:399-407` — `getEntitiesOfClass(AbstractMinecart, hitbox)`
    then `entity.push(minecart)` + collision event on the foreign minecart. Fix: `isTickThreadFor(entity)` filter.
  - `world/entity/npc/CatSpawner.java:51` — inflate 48 around a village spawn pos (read-only count, but
    scans up to 3 chunks into neighbouring regions); `EnderDragon.java:441` crystals inflate 32 (the
    dragon fight is normally single-region, lower practical risk).
- **Minimal systemic fix (preferred over per-caller):** add the per-entity filter inside
  `getEntitiesOfClass` itself — wrap the caller's predicate with
  `e -> TickThread.isTickThreadFor(e) && predicate.test(e)` — matching what `ActivationRange.java:163-170`
  does manually after its deliberate lookup bypass. One-line change in `Level.java:225`; audit other
  direct `moonrise$getEntityLookup().getEntities(...)` callers (`FeatureHooks.java:37`,
  `CollisionUtil.java:2104` hard-colliding branch) separately, as some (collision) intentionally need
  foreign results treated as blocking.

#### F-2 — MEDIUM — Ensuring-API callers (`Level.getEntities`) crash at borders when their AABB crosses a section

- **Where:**
  - `world/entity/ExperienceOrb.java:257-259` `scanForMerges` — `getEntities(..., bbox.inflate(0.5 or 0.9 with fastOrbs), this::canMerge)` then `this.merge(orb)` mutates the other orb. The ensure at `Level.java:1936` throws if the inflated AABB touches a foreign section, so a border orb crashes instead of merging; `awardWithDirection` (`:278-284`) has the same shape (`orb.age = 0; orb.setValue(...)`).
  - `world/level/BaseSpawner.java:223-228` — `getEntities(..., AABB(pos..pos+1).inflate(spawnRange), …).size()` per spawn attempt; border spawner (within `spawnRange`, default 4) of a section edge throws every spawn cycle unless the Canvas `disableMaxNearbyEntitiesCheck` config is on.
  - `ca/spottedleaf/moonrise/patches/collisions/CollisionUtil.java:2101-2102` — hard-colliding branch (`world.getEntities(entity, aabb, predicate)`) reachable from `Entity.move` (`Entity.java:1655-1657`) for boats/minecarts; the block-collision branch right above it (`:1944-1951`) correctly skips per-chunk and treats foreign chunks as blocking, the entity branch does not. (The excessive-velocity guards at `Entity.java:1246-1254,1271-1281` only cover ≥30-block moves, not this.)
  - `PlayerDetector.SHEEP` (`trialspawner/PlayerDetector.java:53,88`) — `getEntities(type, area.inflate(requiredPlayerRange), …)` via the ensuring overload.
- **Why it matters:** these are **crash-at-border** bugs, not corruption: the ensure throws before any
  foreign data is returned. Still user-visible (orb/spawner/boat tick aborts) and trivially triggered by
  placing the block/entity in a border chunk.
- **Minimal fix:** Pre-check and skip/shrink, following `CollisionUtil.java:1944`:
  ```java
  if (!TickThread.isTickThreadFor(level, boundingBox)) return List.of(); // or clamp AABB to owned chunks
  ```
  For `CollisionUtil:2102`, fall back to the non-ensuring hard-colliding lookup (`:2104`) when the AABB
  is not fully owned.

#### F-3 — MEDIUM — `ServerLevel.getPlayers(...)` (level-wide) still used from tick contexts; one mutates foreign players

- **Where:**
  - `world/effect/MobEffectUtil.java:89-108` — predicate reads every player's `gameMode`, team/alliance,
    position and active effects; then `players.forEach(player -> player.addEffect(...))`. `addEffect`
    itself ensures the target's thread (`LivingEntity.java:1216`), so the first foreign player in
    radius turns an elder-guardian/splash application at a border into an `IllegalStateException`
    **after earlier players were already mutated**. Fix: `level.getLocalPlayers(predicate)` — the
    region-local variant already exists for exactly this (`ServerLevel.java:1689-1702`; same migration
    previously done for `LightningBolt`/`EnderDragonFight`).
  - `world/level/block/entity/trialspawner/PlayerDetector.java:26-27,38-39,81` — `SELECT_FROM_LEVEL.getPlayers`
    → `level.getPlayers(selector)`; predicate reads foreign players' position/`isCreative`/
    `affectsSpawning`, then eye-position line-of-sight `clip` (`:72-75`) ray-traces toward foreign
    players (block reads along the ray). Read-only, but runs every trial-spawner detection tick.
    Fix: `getLocalPlayers`, or add `isTickThreadFor(player)` to the detector predicates.
  - Lower-risk same-pattern reads: `WardenSpawnTracker.java:102`, `ServerLevel.java:1718`
    (`getRandomPlayer` returns a foreign player to callers), `Raid.java:237,243` (already
    `isTickThreadFor`-guarded in `validPlayer` — OK).
- **Note:** `EntitySelector.java:245` (commands) also goes through `getPlayers`; command actions
  generally re-dispatch via entity schedulers, so it is not listed as a finding — but any selector-based
  command that reads victim state before scheduling inherits the F-3 read race.

---

## 7. Partial entity guards (level check ≠ region check, owner/hooked/target mutations)

#### E-1 — MEDIUM — `TamableAnimal`: two-step teleport evaluation reads the owner's (foreign) neighbourhood before the Canvas guard

- **Where:** `TamableAnimal.java:253-262` (`tryToTeleportToOwner`: only `owner.isRemoved()` +
  `owner.level() != this.level()` — same *level*, possibly different *region*), then
  `canTeleportTo` at `:315-344` calls `WalkNodeEvaluator.getPathTypeStatic(this, pos)` at `:316`
  **before** the Canvas guards at `:324` (`getBlockStateIfLoaded`) and `:337` (`isTickThreadFor(bbox)`).
  `getPathTypeStatic` reads `level.getBlockState` at the destination and its ±1 neighbours
  (`WalkNodeEvaluator.java:466-485,487-514` → `PathfindingContext.getPathTypeFromState`).
  Also `:265-268` `shouldTryTeleportToOwner` reads foreign owner position (`distanceToSqr`), and
  `:347` `unableToMoveToOwner` reads `getOwner().isSpectator()`.
- **Why:** A pet whose owner is across a region border (common: owner walks away through a border
  while the pet stays) evaluates path types from its own thread at foreign positions — silent race if
  loaded, sync-load throw if not (§3). The subsequent `teleportAsync` scheduling (`:298-308`) is
  correctly cross-region-safe; the evaluation before it is not. (Contrast `PathNavigation`, whose
  targets were guarded in backport `9874c421`: `PathNavigation.java:180,300`, `GroundPathNavigation.java:47`.)
- **Minimal fix:** In `canTeleportTo`, check destination ownership **before** `:316`: if
  `!isTickThreadFor(level, pos, 25)`, skip the path-type evaluation and rely on the existing
  `getBlockStateIfLoaded(pos.below())` check + the `:337` "assume we can, teleportAsync will handle it"
  branch — or simply return `false` (pet retries next tick once regions merge). Add
  `isTickThreadFor(owner)` to the `:257` early-return in `tryToTeleportToOwner`.

#### E-2 — MEDIUM — `Leashable.tickLeash` performs holder interactions guarded only by same-level, not same-region

- **Where:** `Leashable.java:170-185` (level-equality check at `:171`, then `leashDistanceTo(holder)`,
  `whenLeashedTo(holder)` → `holder.notifyLeashHolder(this)` at `:216-218`,
  `checkElasticInteractions(holder, …)` at `:176-178` reading holder velocity), and
  `dropLeash` at `:126-145` (`:142` `leashData.leashHolder.notifyLeasheeRemoved(entity)` — mutates the
  holder's state). The save-restore path in the same file *is* correctly guarded
  (`:97,101`, Canvas region-threading comments) — the live-tick path is not.
- **Why:** Leads routinely cross region borders (player leads a mob through a section edge). The
  mob's region thread then reads holder position/velocity and calls holder-side callbacks
  (brain/memory mutation in `notifyLeashHolder`) on a foreign entity.
- **Minimal fix:** Gate the interaction block (`:172-185`) and the `:142` callback with
  `TickThread.isTickThreadFor(leashHolder)`; when foreign, skip holder callbacks for this tick (keep
  the snap/drop-event logic on the leashed entity itself, which is thread-owned).

#### E-3 — MEDIUM — `FishingHook.retrieve` / `pullEntity` mutate hooked entity and trigger player criterion without the check the tick path has

- **Where:** tick path correctly guards (`FishingHook.java:210` `isTickThreadFor(this.hookedIn)`),
  but `retrieve` (`:504-526`) and `pullEntity` (`:603-617`: `entity.setDeltaMovement(...)`,
  `getCombatTracker().recordDamage(...)`, `CriteriaTriggers.FISHING_ROD_HOOKED.trigger(owner, …)` at `:523`)
  have no `isTickThreadFor(this/hookedIn/owner)` check.
- **Why:** `retrieve` is driven from the *player's* packet thread; a hook cast across a border (or
  left behind when the player crosses) is then pulled mutatively from the wrong region, and the
  advancement trigger hits `PlayerAdvancements`' Canvas `ensureTickThread(player, …)`
  (`PlayerAdvancements.java:171`) as a throw if the owner is foreign to this thread.
- **Minimal fix:** At `retrieve` entry, if `!isTickThreadFor(this) || (hookedIn != null && !isTickThreadFor(hookedIn))`,
  defer to the hook owner's scheduler (`owner.getBukkitEntity().taskScheduler.scheduleOrExecute`) or
  return `0` (the existing "cancelled pull" semantics, cf. `:511-513`).

#### E-4 — LOW-MEDIUM — `Projectile.onHit` AIM-deflect mutates the hit projectile with no ownership check on it

- **Where:** `Projectile.java:452-455` — `projectile.deflect(ProjectileDeflection.AIM_DEFLECT, owner, this.owner, true)`
  where `projectile` is the `entityHit` (foreign if the collision happened across a border);
  `deflect` (`:426-439`) mutates that projectile's owner/delta. The Canvas config
  `crossRegionRedirectableProjectileDeflection` (default off) only explains the `getOwnerRaw()` bypass
  at `:454` (which itself re-ensures *this* projectile's thread at `:114`); it does not justify
  mutating the *other* projectile.
- **Minimal fix:** Before `deflect`, `if (!isTickThreadFor(projectile)) skip/schedule` — or schedule
  the deflection on the target projectile's entity scheduler when the config is enabled.

#### E-5 — LOW — Canvas `canvas$getIntersectingPlayers` has no per-player ownership filter before the push mutation

- **Where:** `Level.java:2049-2074` (reads `player.getBoundingBox()`, runs caller predicate) →
  `LivingEntity.java:3962-3963` (only-players-push mode) → `:3991-3994`
  (`entity.numCollisions++; this.doPush(entity)`).
- **Caveat:** the underlying `NearbyPlayers` map is per-`RegionizedWorldData`
  (`ServerLevel.java:496-498`), which *mostly* limits results to the current region — hence LOW, not
  MEDIUM. A player tracked in this region's nearby map but owned by the neighbouring region at a
  border would still be pushed from the wrong thread.
- **Minimal fix:** add `&& TickThread.isTickThreadFor(player)` to the `:2064-2068` filter (the
  `PaperHooks.java:111` pattern). Same consideration for the read-only spawner helpers in
  `EntityGetter.java:194-274` (`canvas$hasNearbyAlivePlayerThatAffectsSpawning*` read foreign
  players' position/`isSpectator`/`affectsSpawning` — reads only, LOW).

---

## 8. Small-radius block scans from tick contexts (±1 … ±4)

All of these run on the owning region's thread for the *centre* position, then read blocks that can be
in a foreign chunk when the centre is in a border chunk. Loaded-foreign = silent race; unloaded-foreign
= sync-load throw (§3). The Folia idiom everywhere else is
`!isTickThreadFor(level, pos, 25) ? null : level.getBlockStateIfLoaded(pos)` (see e.g.
`CollectingNeighborUpdater.java:150`).

| ID | Sev | Site | Notes / minimal fix |
|----|-----|------|---------------------|
| B-1 | MEDIUM | `EyeblossomBlock.java:89-96` — `betweenClosed(±3,±2,±3)` reads, then `level.scheduleTick(nearby, …)` at `:94` | `LevelTicks.schedule` ensures the *tick* pos (`LevelTicks.java:137`), so a foreign `nearby` **throws**, not just races. Fix: skip `nearby` when `!isTickThreadFor(level, nearby, 25)` before both the read and `scheduleTick`. |
| B-2 | MEDIUM-LOW | `SecondaryPoiSensor.java:37-45` — (±4,±2,±4) `getBlockState(testPos)` every 40-tick sensor tick | Frequent border reads for villagers near section edges. Fix: per-`testPos` radius guard / `getBlockStateIfLoaded`, as already done in the guarded sibling behaviours (`YieldJobSite.java:41`, `PoiCompetitorScan.java:23`). |
| B-3 | LOW-MEDIUM | Random-tick spreads: `MushroomBlock.java:53-54` (±4), `SculkBlock.java:87-88` `canPlaceGrowth` (±4), `VineBlock.java:269-275` `canSpread` (±4) | Read-only counts; throw only if the foreign chunk is absent. Fix: count only owned/loaded positions (guarded ternary). |
| B-4 | LOW | `TreeGrower.java:194-202` `hasFlowers` (±2, during sapling-grow tick), `SculkSpreader.java:291,325` spread transfers (±1), `SculkSensorBlock.java:258-268` `tryResonateVibration` (±1, also fires `gameEvent` at the relative pos — dispatcher itself is now guarded per chunk, `GameEventDispatcher.java:53`) | Small radii, read-mostly. Fix: same guarded-ternary pattern if touched. |
| B-5 | LOW | Entity goals: `BreathAirGoal.java:44-59` (±1 XZ, +8 Y `getBlockState`/`getFluidState`, then `navigation.moveTo`), `TryFindWaterGoal.java:24-36` (±2 `getFluidState`) | Reads only; the resulting navigation target is now ownership-checked downstream (`PathNavigation.java:300`). Fix (optional): skip positions failing `isTickThreadFor(level, pos, 25)` in `givesAir`. |

`VineBlock.canSpread` takes a `BlockGetter` (not just `ServerLevel`), so an ownership check there must
be `instanceof ServerLevel`-conditional, mirroring `RedStoneWireBlock.java:220`.

---

## 9. Bukkit chunk API misuse (sync-loading overload for arbitrary chunks)

#### K-1 — MEDIUM — `FeatureHooks.getPluginChunkTickets(ServerLevel)` sync-loads every ticketed chunk

- **Where:** `io/papermc/paper/FeatureHooks.java:118-141`, specifically `:133`
  `level.getWorld().getChunkAt(ChunkPos.getX(chunkKey), ChunkPos.getZ(chunkKey))` inside a loop over
  **all** plugin tickets in the level.
- **Why:** Bukkit `World.getChunkAt(x, z)` ensures the caller's thread owns that chunk
  (`CraftWorld.java:381` in paper-server) and sync-loads it. This method is callable from any region
  (and from the crash-report path, `CraftCrashReport.java:42`), so the first foreign ticket chunk
  throws `IllegalStateException` — during crash reporting, while already crashing. Contrast
  `FeatureHooks.java:85` (`getSentChunks`), which correctly uses the lazy `getChunkAt(key, false)`
  wrapper.
- **Minimal fix:** `getChunkAt(x, z, false)` (lazy `CraftChunk`), exactly as `:85` does.

#### K-2 — MEDIUM — `PlayerChunkUnloadEvent` construction sync-loads the unloading chunk

- **Where:** `ca/spottedleaf/moonrise/patches/chunk_system/player/RegionizedPlayerChunkLoader.java:464`
  — `player.getBukkitEntity().getWorld().getChunkAt(new ChunkPos(chunkX, chunkZ).longKey())` in
  `sendUnloadChunkRaw` (runs on the *player's* region thread, see `ensureTickThread(player, …)` at
  `:663,873,922`).
- **Why:** The chunk being unloaded is at view-distance edge and is routinely owned by a neighbouring
  region. The single-arg `getChunkAt` ensures+loads (`CraftWorld.java:380-385`), throwing after the
  forget-packet was already sent (`:461`), aborting the remaining unload batch for that tick
  (only when a `PlayerChunkUnloadEvent` listener is registered, `:463`).
- **Minimal fix:** Same lazy wrapper: `getChunkAt(chunkLongKey, false)`, or guard the event dispatch
  with `isTickThreadFor(world, chunkX, chunkZ)` and fall back to the lazy chunk.

---

## 10. `canvas-server/src/main/java` (Canvas-owned code)

#### M-1 — LOW — Spark world-info polling reads world/chunk snapshots off-thread

- **Where:** `io/canvasmc/canvas/spark/plugin/FoliaWorldInfoProvider.java:93-103`
  (`server.getOnlinePlayers().size()`, per-world `getEntityCount()`/`getChunkCount()` on the spark
  poller thread) and `:141-153` (`world.getLoadedChunks()` iteration + `FoliaChunkInfo` construction
  off-thread; the per-chunk `calculate()` at `:250-258` *is* correctly re-dispatched onto the chunk's
  region via `queueTickTaskQueue` at `:227-228`, and the profiling branch `:61-78` is correctly
  region-scheduled).
- **Why:** `CraftWorld.getLoadedChunks` (paper-server) iterates the live `fullChunks` map; counts and
  the chunk list are torn snapshots (chunk may unload/migrate between listing and the scheduled
  `calculate`). Diagnostic-only impact: wrong counts or an exception in a `/spark` poll, never world
  mutation.
- **Minimal fix (optional):** route the non-profiling branch through the same per-region
  `queueTickTaskQueue` snapshot the profiling branch already uses, or document it as best-effort.

#### Checked and OK in `src/main/java`

- `io/canvasmc/canvas/world/level/block/OptimizedPoweredRails.java` — **positive control.** Lane walks
  read via `getBlockStateIfTickThread` (`:52-54`, radius-25 + `IfLoaded`), neighbour dispatches via the
  guarded helper (`:56-60`), lane termination on foreign/unloaded positions (`:258,287`), same
  treatment as vanilla `PoweredRailBlock.java:106`. Residual nit only: entry `updateState` (`:81`)
  calls `hasNeighborSignal(pos)` for the originating (owned) rail — ±1 reads, accepted upstream pattern.
- `io/canvasmc/canvas/world/waypoints/RegionThreadingWaypointManager.java` — ensures player ownership
  (`:59,114,140,226,242`) and re-dispatches with `taskScheduler.scheduleOrExecute` (`:83,106,130,165,203,212`). OK.
- `io/canvasmc/canvas/world/entity/EnderPearls.java:214` — loads via `canvas$loadOrRunAtChunksAsync`
  (which itself branches on `isTickThreadFor`, `Level.java:1362-1387`). OK.
- `io/canvasmc/canvas/util/PortalSearchChunkLoadCoordinator.java` + caller
  `Entity.java:4994-5001` — callbacks read via `getBlockStateFromEmptyChunk`
  (`NetherPortalBlock.java:204-208`), i.e. designed for EMPTY-status chunks on chunk-system threads;
  the coordinator only coalesces identical loads. No tick-thread ownership is claimed or needed for
  those reads. OK (ticket add/remove at `Entity.java:5010-5014,5026-5030` goes through the
  thread-safe chunk-holder manager).
- Scheduler plumbing (`tick/AffinitySchedulerThreadPool.java`, `StealingQueueSchedulerThreadPool.java`,
  `ServerRegionTickManager.java`, `ServerLocation.java`): region identity is established by
  `TickRegionScheduler.TickThreadRunner.currentTickingRegion`, which is what every check in §2–§9
  ultimately consults. No direct world/chunk/entity access found.
- `me/lucko/spark/.../SamplerModule.java:345-391` and `FoliaSparkPlugin.java:124-126`: command-thread
  reads of player location / scheduler delegates; diagnostic only (see M-1).

---

## 11. Positive controls — already correctly guarded (do not "fix" these)

| Site | Pattern |
|------|---------|
| `CollectingNeighborUpdater.java:69,150,194,209` | Enqueue ensure + per-target radius-25 skip + `IfLoaded` |
| `RedstoneWireTurbo.java:626` | BFS node skip, radius 24 (the comparison baseline) |
| `GameEventDispatcher.java:53` | Per-chunk radius-1 skip (same backport series) |
| `PoweredRailBlock.java:106`, `OptimizedPoweredRails.java:52-54` | Guarded ternary `isTickThreadFor(pos,25) ? … : getBlockStateIfLoaded` |
| `TripWireHookBlock.java:131` | Per-position radius-4 return in the wire-scan loop |
| `CollisionUtil.java:1944-1951` (block collisions) | Per-chunk skip, foreign chunk treated as blocking |
| `ActivationRange.java:163-170` | Deliberate lookup bypass + per-entity `isTickThreadFor(entity)` before mutation — the template for F-1 |
| `PaperHooks.java:111,133` | Per-part `isTickThreadFor(part)` filter on collision hits |
| `Mob.java:257,271,293` | `getTarget`/`asValidTarget`/`setTarget` all ownership-prune (makes e.g. `Vex.java:284-291` safe downstream) |
| `ServerLevel.java:1684-1702` `getLocalPlayers` | Region-local player list (the F-3 fix vehicle) |
| `Level.java:2238` `updateNeighbourForOutputSignal` | Radius-25 + `hasChunkAt` guard before comparator probes |
| `ServerPlayerGameMode.java:131,143` | Delayed-destroy reads behind `isTickThreadFor`, via `IfLoaded` |
| `MapItemSavedData.java:449` | Banner read behind `IfLoaded` + ownership ternary |
| `PathNavigation.java:180,300` (+ subclasses) | Path target/next-pos ownership checks (backport `9874c421`) |
| `Level.java:1079` `setBlock`, `:1907/:1936` `getEntities` | Ensuring APIs (loud failure — callers must pre-check, §6 F-2) |

Deliberately **excluded** after inspection: chunk-generation / `LevelReader` generation paths
(`levelgen/**`, structure features, `BelowZeroRetrogen`, tree features during generation) — gen threads
are not tick threads and `ServerChunkCache.java:99` intentionally skips the ensure for them;
Moonrise data converters (`ca/spottedleaf/dataconverter/**`, offline NBT work); client-only code;
`Level.getBlockState` sites whose only reachable callers are the owning region's tick (the bulk of
vanilla — the downstream sync-load throw is the intended backstop there).

---

## 12. Suggested fix order (minimal, lowest-risk first)

1. **AC-1 + AC-4 + AC-5** (Alternate Current application guards): Turbo-style `continue` in
   `powerNetwork` (radius 24), Collecting-style per-target skip in `updateBlock`/`updateShape`
   (radius 25), and `getChunkIfLoaded` in `LevelHelper.setWireState`. Small, self-contained, no
   behaviour change for non-border networks.
2. **AC-2 + AC-7** (Alternate Current read guards): guarded-ternary node creation; skip foreign
   signal queries. Needed so border networks degrade to "owned side only" instead of throwing while
   *discovering* the network.
3. **AC-3 + AC-6** (entry ensure + `WireNode.setPower` early return): defence in depth, loud failure
   for programming errors instead of silent cross-region processing.
4. **T-1** (Turbo entry/`identifyNode` guards): same skip idiom at `updateSurroundingRedstone` /
   `scheduleReentrantNeighborChanged`.
5. **F-3** (`MobEffectUtil`, `PlayerDetector` → `getLocalPlayers`): one-line swaps to an existing API.
6. **K-1 + K-2** (lazy `getChunkAt(..., false)`): one-line swaps, removes crash-path throws.
7. **F-1 systemic predicate wrap** in `Level.getEntitiesOfClass` (then F-2 pre-checks in
   `ExperienceOrb`/`BaseSpawner`/`CollisionUtil`): broader behavioural surface — audit callers that
   legitimately want foreign results (collision hard-colliding path) before flipping the wrapper on.
8. **R-1, E-1…E-5, B-1…B-5, M-1**: per-site skips as described; B-1 (Eyeblossom `scheduleTick` throw)
   is the most urgent of this group.

**Suggested manual verification (not run per task constraints):** a wire run crossing a forced region
border (small `threaded-regions.threads`/section config) under each of `VANILLA`, `EIGENCRAFT`,
`ALTERNATE_CURRENT`, toggling a lever at the far end and removing a mid-border wire; an elder guardian
curse and a trial spawner with a player just across the border; `/spark tps` polling during heavy
chunk churn. Expected after fixes: no `IllegalStateException` from `TickThread.ensureTickThread`,
no `Thread failed main thread check` log lines, and border-side wires simply not updating until the
regions merge.

---

## Appendix — scan method

- Enumerated all `.java` under the three scope roots; grepped for `TickThread.(isTickThreadFor|ensureTickThread)`,
  `getBlockState(/IfLoaded`, `getChunk(/IfLoaded`, `setBlock`, `getEntities(OfClass|)`, `getPlayers(/getLocalPlayers`,
  `neighborChanged/shapeUpdate/handleNeighborChanged`, `scheduleOrExecute`, `supplyAsync/runAsync`,
  `betweenClosed`, and cross-entity accessors (`getTarget/getOwner/getLeashHolder/getVehicle/getPassengers`).
- For each hit, checked ±12 lines for a guard and traced the callee's own guarantees (§3) before
  classifying; files already containing a guard were re-checked for *partial* coverage (E-1…E-5, R-1).
- `alternate/current/` was read in full (9 files). Line numbers refer to the working tree at audit
  time (HEAD `3538d565` plus the uncommitted `AGENTS.md`/`fresh-starter/` noise, which was ignored).
- No files were modified except this report. No Gradle/git-mutating commands were run.
