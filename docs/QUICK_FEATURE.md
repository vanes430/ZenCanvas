# Why Choose ZenCanvas Over Stock Canvas 26.1.2 / Folia?

[Docs home](README.md) · [Backports](BACKPORTS.md) · [Quick feature](QUICK_FEATURE.md) · [Leaf](BACKPORTS-LEAF.md) · [DivineMC](BACKPORTS-DIVINEMC.md) · [Lophine](BACKPORTS-LOPHINE.md) · [26.2](BACKPORTS-26.2.md) · [26.2 commands](BACKPORTS-26.2-COMMANDS.md) · [26.2 regionized data](BACKPORTS-26.2-REGIONIZED-DATA.md) · [26.3](BACKPORTS-26.3.md) · [26.4](BACKPORTS-26.4.md) · [Magnolia](BACKPORTS-MAGNOLIA.md) · [Redstone audit](REDSTONE-THREAD-AUDIT.md)

> **Target:** Minecraft **26.1.2** · **Baseline:** Canvas `ver/26.1.2` (`abd7a65b`) · **Curated third-party patches:** 22 (Leaf 9 + DivineMC 6 + Lophine 7)  
> **Drop-in compatible** with your existing 26.1.2 worlds, configs, and Folia plugins — no Minecraft version upgrade required.

**ZenCanvas** builds on top of **Canvas 26.1.2** (Folia) and selectively ports verified gameplay fixes, crash/dupe fixes, and performance optimizations from **Winds-Studio/Leaf**, **Paper**, **BX-Team/DivineMC**, and **LophineLabs/Lophine**, plus backports from upstream Canvas branches (`ver/26.2`, `ver/26.3`, `dev/26.4`) and the **MagnoliaLLC/Canvas** fork — keeping every change atomic, region-thread-safe, and cleanly documented.

---

## Side-by-Side Comparison

| Feature / Area | Stock Canvas 26.1.2 | ZenCanvas (`master`) |
|---|---|---|
| **Container & Block Dupes** | Vulnerable to Paper #13586 (cancelled block destruction container dupe) and Paper #13536 (cancelled rooted dirt hoe drop dupe) | **Fixed** — cancelled destruction propagates cleanly and rooted dirt drops are captured via `RegionizedWorldData` |
| **Combat & Projectiles** | Cancelled `EntityShootBowEvent` still consumes arrows/ammo (Paper #12123); stale wind charge impact can cancel later fall damage (MC-270656) | **Fixed** — arrows are only consumed on non-cancelled shots, and stale wind charge impacts reset cleanly |
| **Entities & World Gen** | Skeleton horse trap can throw NPE/CME during goal iteration; `NoAI` Ender Dragons desync on clients (MC-73719); End City ships can generate outside structure bounds (MC-152094) | **Fixed** — flag-toggled trap goal, `NoAI` dragon part positioning + snap packets, and bounds-checked End City ship placement |
| **Villager AI & Sensors** | Nitwits/jobless villagers run full POI scans every retry; `AdultSensor` & `VillagerBabiesSensor` scan for adult entities that never use them | **Optimized** — skips `PoiType.NONE` job searches and short-circuits baby-only sensors on non-babies (Lithium) |
| **Chunks & Memory** | Updates all four heightmaps in separate passes; keeps multi-bit storage for all-zero `PalettedContainer` reads | **Optimized** — single-pass combined heightmap updates (Lithium) and single-value bit-storage compaction on read (ModernFix) |
| **Chunk Write Backlog** | Pending Moonrise chunk writes can accumulate without bound when saves outpace compression/IO, growing memory pressure | **Throttled** — `chunkSystem.chunkDataCacheSoftLimit` (8192) / `chunkDataCacheLimit` (32678) briefly pause chunk saves when the backlog exceeds the limits |
| **Rails, Cactus & Custom Maps** | Recursive per-rail powered/activator signal updates; places then breaks invalid cactus growth; samples terrain every tick for custom image maps | **Optimized** — single-pass straight-lane powered rail propagation (`OptimizedPoweredRails`), cactus survival pre-check before placement, and `MapItem#update()` skip without `CraftMapRenderer` |
| **Nether Portals & Region Tickets** | Duplicate chunk-load storms on portal farms; portal tickets can miss the found origin; periodic ticket drains block on contended locks; 7 unguarded off-region packet handlers | **Hardened & Coalesced** — shared in-flight portal search loads (`PortalSearchChunkLoadCoordinator`), exact `foundOrigin` portal tickets, non-blocking periodic ticket drains, corrected ticket lock bounds, and off-region packet guards (Lophine) |

---

## Drop-In Install & Requirements

- **Java:** **Java 25** required (JDK 25 / GraalVM 25 recommended).
- **Download:** Grab `canvas-paperclip-26.1.2.build.<N>-stable.jar` from **GitHub Releases** (numbered `build-<N>` releases; the newest build carries the **Latest** badge).
- **Upgrade:** Stop your server, back up your worlds and configs, swap the server JAR, and start normally.
- **Plugin compatibility:** Requires **Folia-compatible** plugins (`folia-supported: true`).
- **Full technical changelog:** See [BACKPORTS.md](BACKPORTS.md) for every ported commit, adaptation note, and license attribution.
