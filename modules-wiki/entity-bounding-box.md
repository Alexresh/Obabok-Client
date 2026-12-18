# Entity Bounding Box

A module that draws collision boxes of entities in the world: every rendered entity (except the player) gets its bounding box visualized via `LevelRender`. This helps debug hitboxes, sizes and positions of mobs and items. The visualization is toggled via config.

## Classes

- [EntityBoundingBoxConfig.java](../modules/entity-bounding-box/src/main/java/ru/obabok/entityboundingbox/EntityBoundingBoxConfig.java) — module config class with an `enabled` flag for drawing entity bounding boxes.
- [EntityBoundingBoxModuleInit.java](../modules/entity-bounding-box/src/main/java/ru/obabok/entityboundingbox/EntityBoundingBoxModuleInit.java) — client-side entry point of the module: registers the `EntityBoundingBox` config and hooks its render listener into `LevelRender`.
- [EntityLevelRenderListener.java](../modules/entity-bounding-box/src/main/java/ru/obabok/entityboundingbox/EntityLevelRenderListener.java) — level render listener that, when enabled, adds the bounding box of every rendered entity (except the player) to `LevelRender` for visualization.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `enabled` | boolean | `false` | Draw bounding boxes of entities in the world |
