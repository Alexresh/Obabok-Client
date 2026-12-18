# Block Updates

A module that highlights blocks affected by block updates in the world: neighbor updates, shape updates and packet updates. Each such block gets a colored timed highlight for a configurable duration, which helps visually track how the world reacts to block changes. Every update type is toggled separately and has its own color.

## Classes

- [BlockUpdatesConfig.java](../modules/block-updates/src/main/java/ru/obabok/blockupdates/BlockUpdatesConfig.java) — module config class: flags for enabling neighbor/shape/packet highlights, their colors and display duration.
- [BlockUpdatesModuleInit.java](../modules/block-updates/src/main/java/ru/obabok/blockupdates/BlockUpdatesModuleInit.java) — entry point of the module: registers the `BlockUpdates` config in the configuration system.
- [ClientLevelMixin.java](../modules/block-updates/src/main/java/ru/obabok/blockupdates/mixin/ClientLevelMixin.java) — mixin for `ClientLevel`: when a block is updated by packet, adds a colored highlight of that block for a given duration.
- [NeighborUpdaterMixin.java](../modules/block-updates/src/main/java/ru/obabok/blockupdates/mixin/NeighborUpdaterMixin.java) — mixin for `NeighborUpdater`: highlights blocks affected by neighbor and shape updates.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `neighborUpdate` | boolean | `false` | Highlight blocks on neighbor update |
| `neighborUpdateColor` | OColor | `1C00FFFF` | Highlight color for neighbor updates (ARGB) |
| `shapeUpdate` | boolean | `false` | Highlight blocks on shape update |
| `shapeUpdateColor` | OColor | `1CF660FF` | Highlight color for shape updates (ARGB) |
| `packetUpdate` | boolean | `false` | Highlight blocks updated by packet |
| `packetUpdateColor` | OColor | `88FFFFFF` | Highlight color for packet updates (ARGB) |
| `showTime` | int | `5` | How many seconds to show the highlight |
