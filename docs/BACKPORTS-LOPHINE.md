# Backports from Lophine (`LophineLabs/Lophine`)

[Docs home](README.md) · [Backports](BACKPORTS.md) · [Quick feature](QUICK_FEATURE.md) · [Leaf](BACKPORTS-LEAF.md) · [DivineMC](BACKPORTS-DIVINEMC.md) · [Lophine](BACKPORTS-LOPHINE.md) · [26.2](BACKPORTS-26.2.md) · [26.2 commands](BACKPORTS-26.2-COMMANDS.md) · [26.2 regionized data](BACKPORTS-26.2-REGIONIZED-DATA.md) · [26.3](BACKPORTS-26.3.md) · [26.4](BACKPORTS-26.4.md) · [Magnolia](BACKPORTS-MAGNOLIA.md) · [Redstone audit](REDSTONE-THREAD-AUDIT.md)

> **Hub:** [BACKPORTS.md](BACKPORTS.md)  
> **Source:** [`LophineLabs/Lophine`](https://github.com/LophineLabs/Lophine) (`ver/26.3` @ `3c738f5a`, GPL-3.0) · **Status:** COMPLETE (7/7 selective Folia items triaged: 7 ported (0016 partial, see notes))

| Outcome | Count |
|---|---:|
| Ported fixes & optimizations | 7 |

---

## Ported (7)

| Lophine Patch | Commit | Status | Summary |
|---|---|---|---|
| `0008` | `513a1aae` | `DONE` | Fix ticket lock upper-bound calculation & iterate all spanned ticket sections in `ChunkHolderManager` |
| `0007` | `3e591c2c` | `DONE` | Track `FoundRectangle.foundOrigin` and place nether portal ticket on `foundOrigin` / `targetPos` |
| `0161` | `4c1d33cf` | `DONE` (partial) | Guard 7 open off-region packet handlers in `ServerGamePacketListenerImpl` (pick item, structure/test/jigsaw blocks, spectate) |
| `0163` | `7db19b01` | `DONE` | Add non-blocking `blockForUnacquirable` overload for periodic/drain ticket updates in `RegionizedServer`, `RegionizedTaskQueue`, and `TickRegions` |
| `0027` | `a7b212a6` | `DONE` (adapted) | Coalesce in-flight nether portal search chunk loads via `PortalSearchChunkLoadCoordinator` |
| `0111` | `55ac4b3c` | `DONE` (adapted) | Expire stale RegionizedTaskQueue references by TTL (`referenceTTL`, 5 ticks); resurrection TTL reset included |
| `0016` | `96987300` | `DONE` (adapted, partial) | Guard entity AI helpers to the owning region: tracker `checkThread`, behavior and navigation tick guards, Creaking home clear, AllayAi null check |

> Full per-commit rationale and adaptation notes are in the git commit messages (`git show <commit>`).

Only the safe guard subset of `0016` was ported; the Mob, SleepInBed, Sniffer, and PathNavigation hunks were already present or superseded by existing guards. The Brain, MemorySlot, and NearestVisibleLivingEntities cleanup hunks were intentionally not ported, as unconditional memory erasure risks visible AI data loss when regions split.

---

## License & Attribution

All items in this log are ported under **GNU General Public License v3.0 (GPL-3.0)** from [`LophineLabs/Lophine`](https://github.com/LophineLabs/Lophine) (`ver/26.3`). Patches `0007`, `0008`, `0161`, and `0163` additionally originate from the GPL-3.0 **Anonymous Object** patch series distributed in Lophine.
