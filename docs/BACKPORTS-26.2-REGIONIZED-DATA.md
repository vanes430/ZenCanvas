# Canvas 26.2 Completed Backport: CanvasRegionizedWorldData Refactor

[Docs home](README.md) · [Backports](BACKPORTS.md) · [Quick feature](QUICK_FEATURE.md) · [Leaf](BACKPORTS-LEAF.md) · [DivineMC](BACKPORTS-DIVINEMC.md) · [Lophine](BACKPORTS-LOPHINE.md) · [26.2](BACKPORTS-26.2.md) · [26.2 commands](BACKPORTS-26.2-COMMANDS.md) · [26.2 regionized data](BACKPORTS-26.2-REGIONIZED-DATA.md) · [26.3](BACKPORTS-26.3.md) · [26.4](BACKPORTS-26.4.md) · [Magnolia](BACKPORTS-MAGNOLIA.md) · [Redstone audit](REDSTONE-THREAD-AUDIT.md)

Tracks the completed optional structural refactor from Canvas `ver/26.2` moving Canvas regionized fields into a dedicated `CanvasRegionizedWorldData` type and renaming base patches `0005`–`0009`.

- **Parent backport log:** [`BACKPORTS-26.2.md`](./BACKPORTS-26.2.md#adopted-via-follow-up-prs-11) (completed; originally deferred from the 26.2 stream as a structural refactor)
- **Upstream source:** `CraftCanvasMC/Canvas` `ver/26.2`
- **Branch:** `canvas-26.2/regionized-world-data-refactor`
- **Status:** COMPLETE (1/1 commit)

---

## Summary

| Category | Count |
|---|---:|
| Total commits tracked | 1 |
| Completed | 1 |
| Pending | 0 |

---

## Commits

| Upstream | Status | Summary |
|---|---|---|
| [`ba7618ec`](https://github.com/CraftCanvasMC/Canvas/commit/ba7618ec) | `DONE (adapted)` | Move Canvas regionized data to `CanvasRegionizedWorldData` type (adapted for 26.1.2 no-arg bars & preserved `endCreditsPlayers` / `attributeSamplers`) |
