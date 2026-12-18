# GTNH Chest Item Render

A module that previews chest contents in 3D: when the player looks at a chest (including connected double chests), its items are requested from the server via block NBT queries and rendered as floating item models in front of the chest, laid out like the inventory grid. Distance, spacing and scale are configurable.

## Classes

- [GtnhChestItemRenderConfig.java](../modules/gtnh-chest-item-render/src/main/java/ru/obabok/gtnhchestitemrender/GtnhChestItemRenderConfig.java) — module config class: enables the preview and sets its distance from the chest, spacing between items and item scale.
- [GtnhChestItemRenderModuleInit.java](../modules/gtnh-chest-item-render/src/main/java/ru/obabok/gtnhchestitemrender/GtnhChestItemRenderModuleInit.java) — client-side entry point of the module: registers the `GtnhChestItemRender` config and hooks its listener into `SubmitsRender`.
- [ChestItemSubmitsListener.java](../modules/gtnh-chest-item-render/src/main/java/ru/obabok/gtnhchestitemrender/ChestItemSubmitsListener.java) — submits listener that raycasts the chest under the cursor, requests its contents (with caching and throttling), parses container NBT and renders items as 3D models facing the camera.
- [ClientPacketListenerMixin.java](../modules/gtnh-chest-item-render/src/main/java/ru/obabok/gtnhchestitemrender/mixin/ClientPacketListenerMixin.java) — mixin for `ClientPacketListener`: intercepts tag query responses to route block NBT data back to the preview's data query handler.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `enabled` | boolean | `false` | Render chest contents as 3D item previews |
| `distance` | float | `0.75` | Distance of the preview in front of the chest |
| `spacing` | float | `0.2` | Spacing between rendered items |
| `scale` | float | `0.2` | Scale of each rendered item |
